package br.com.teste.livros_api.adapter.in.api.dto;

import java.util.List;

public record LivroResponseDTO(
        Integer idLivro,
        String titulo,
        Integer edicao,
        String anoPublicacao,
        List<AutorResponseDTO> autores,
        List<AssuntoResponseDTO> assuntos
        ) {


}

