package br.com.teste.livros_api.adapter.in.api.controller;

import br.com.teste.livros_api.adapter.in.api.dto.AutorFiltroRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.AutorRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.AutorResponseDTO;
import br.com.teste.livros_api.adapter.in.api.dto.PageResponseDTO;
import br.com.teste.livros_api.adapter.in.api.mapper.AutorApiMapper;
import br.com.teste.livros_api.application.port.in.AutorServicePort;
import br.com.teste.livros_api.domain.model.AutorModel;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "${api.path}/autores")
public class AutorController {

    private final AutorApiMapper mapper;
    private final AutorServicePort autorServicePort;


    @GetMapping
    public ResponseEntity<List<AutorResponseDTO>> listar() {
        List<AutorModel> response = this.autorServicePort.buscarTodos();

        return ResponseEntity.ok(response
                .stream()
                .map(this.mapper::toResponseDTO)
                .toList()
        );
    }

    @PostMapping("/paginado")
    public ResponseEntity<PageResponseDTO<AutorResponseDTO>> listarComPaginacao(@RequestBody AutorFiltroRequestDTO dto) {
        Page<AutorModel> response = this.autorServicePort.buscarComPaginacao(this.mapper.toFiltroDomain(dto));
        Page<AutorResponseDTO> pageResponse = response.map(this.mapper::toResponseDTO);

        return ResponseEntity.ok(new PageResponseDTO<>(pageResponse));
    }

    @PostMapping
    public ResponseEntity<AutorResponseDTO> cadastrar(@Valid @RequestBody AutorRequestDTO dto) {
        var autor = this.autorServicePort.salvar(this.mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDTO(autor));
    }

    @GetMapping({"{codigo}"})
    public ResponseEntity<AutorResponseDTO> buscarPorId(@PathVariable Integer codigo) {
        var autor = this.autorServicePort.buscarPorId(codigo);

        return ResponseEntity.ok(this.mapper.toResponseDTO(autor));
    }

    @DeleteMapping({"{codigo}"})
    public void excluir(@PathVariable Integer codigo) {
        this.autorServicePort.excluir(codigo);
    }

    @PutMapping({"/atualizar/{codigo}"})
    public ResponseEntity<AutorResponseDTO> atualizar(
            @PathVariable Integer codigo,
            @Valid @RequestBody AutorRequestDTO dto) {
        var autor = this.autorServicePort.atualizar(codigo, this.mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDTO(autor));
    }

}
