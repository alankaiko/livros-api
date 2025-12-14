package br.com.teste.livros_api.adapter.in.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record LivroRequestDTO(
        @NotBlank(message = "Título é obrigatório")
        String titulo,

        @NotNull(message = "Edição é obrigatória")
        Integer edicao,

        @NotBlank(message = "Ano de publicação é obrigatório")
        String anoPublicacao,

        List<Integer> autoresIds,

        List<Integer> assuntosIds
) {
}
