package br.com.teste.livros_api.adapter.in.api.controller;

import br.com.teste.livros_api.adapter.in.api.dto.LivroFiltroRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.LivroRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.LivroResponseDTO;
import br.com.teste.livros_api.adapter.in.api.dto.PageResponseDTO;
import br.com.teste.livros_api.adapter.in.api.mapper.LivroApiMapper;
import br.com.teste.livros_api.application.port.in.LivroServicePort;
import br.com.teste.livros_api.domain.model.LivroModel;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "${api.path}/livros")
public class LivroController {

    private final LivroApiMapper mapper;
    private final LivroServicePort livroServicePort;


    @GetMapping
    public ResponseEntity<List<LivroResponseDTO>> listar() {
        List<LivroModel> response = this.livroServicePort.buscarTodos();

        return ResponseEntity.ok(response
                .stream()
                .map(this.mapper::toResponseDTO)
                .toList()
        );
    }

    @PostMapping("/paginado")
    public ResponseEntity<PageResponseDTO<LivroResponseDTO>> listarcomPaginacao(@RequestBody LivroFiltroRequestDTO dto) {
        Page<LivroModel> response = this.livroServicePort.buscarComPaginacao(this.mapper.toFiltroDomain(dto));
        Page<LivroResponseDTO> pageResponse = response.map(this.mapper::toResponseDTO);

        return ResponseEntity.ok(new PageResponseDTO<>(pageResponse));
    }

    @PostMapping
    public ResponseEntity<LivroResponseDTO> cadastrarLivro(@Valid @RequestBody LivroRequestDTO dto) {
        var livro = this.livroServicePort.salvar(this.mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDTO(livro));
    }

    @GetMapping({"{codigo}"})
    public ResponseEntity<LivroResponseDTO> buscarPorId(@PathVariable Integer codigo) {
        var livro = this.livroServicePort.buscarPorId(codigo);

        return ResponseEntity.ok(this.mapper.toResponseDTO(livro));
    }

    @DeleteMapping({"{codigo}"})
    public void excluir(@PathVariable Integer codigo) {
        this.livroServicePort.excluir(codigo);
    }

    @PutMapping({"/atualizar/{codigo}"})
    public ResponseEntity<LivroResponseDTO> atualizar(
            @PathVariable Integer codigo,
            @Valid @RequestBody LivroRequestDTO dto) {
        var livro = this.livroServicePort.atualizar(codigo, this.mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDTO(livro));
    }

}
