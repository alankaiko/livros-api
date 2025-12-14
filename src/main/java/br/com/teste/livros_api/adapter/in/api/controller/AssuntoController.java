package br.com.teste.livros_api.adapter.in.api.controller;

import br.com.teste.livros_api.adapter.in.api.dto.AssuntoFiltroRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.AssuntoRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.AssuntoResponseDTO;
import br.com.teste.livros_api.adapter.in.api.dto.PageResponseDTO;
import br.com.teste.livros_api.adapter.in.api.mapper.AssuntoApiMapper;
import br.com.teste.livros_api.application.port.in.AssuntoServicePort;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "${api.path}/assuntos")
public class AssuntoController {

    private final AssuntoApiMapper mapper;
    private final AssuntoServicePort assuntoServicePort;


    @GetMapping
    public ResponseEntity<List<AssuntoResponseDTO>> listar() {
        List<AssuntoModel> response = this.assuntoServicePort.buscarTodos();

        return ResponseEntity.ok(response
                .stream()
                .map(this.mapper::toResponseDTO)
                .toList()
        );
    }

    @PostMapping("/paginado")
    public ResponseEntity<PageResponseDTO<AssuntoResponseDTO>> listarcomPaginacao(@RequestBody AssuntoFiltroRequestDTO dto) {
        Page<AssuntoModel> response = this.assuntoServicePort.buscarComPaginacao(this.mapper.toFiltroDomain(dto));
        Page<AssuntoResponseDTO> pageResponse = response.map(this.mapper::toResponseDTO);

        return ResponseEntity.ok(new PageResponseDTO<>(pageResponse));
    }

    @PostMapping
    public ResponseEntity<AssuntoResponseDTO> cadastrarLivro(@Valid @RequestBody AssuntoRequestDTO dto) {
        var assunto = this.assuntoServicePort.salvar(this.mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDTO(assunto));
    }

    @GetMapping({"{codigo}"})
    public ResponseEntity<AssuntoResponseDTO> buscarPorId(@PathVariable Integer codigo) {
        var assunto = this.assuntoServicePort.buscarPorId(codigo);

        return ResponseEntity.ok(this.mapper.toResponseDTO(assunto));
    }

    @DeleteMapping({"{codigo}"})
    public void excluir(@PathVariable Integer codigo) {
        this.assuntoServicePort.excluir(codigo);
    }

    @PutMapping({"/atualizar/{codigo}"})
    public ResponseEntity<AssuntoResponseDTO> atualizar(
            @PathVariable Integer codigo,
            @Valid @RequestBody AssuntoRequestDTO dto) {
        var assunto = this.assuntoServicePort.atualizar(codigo, this.mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDTO(assunto));
    }

}
