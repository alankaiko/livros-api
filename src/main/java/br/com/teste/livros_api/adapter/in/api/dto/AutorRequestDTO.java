package br.com.teste.livros_api.adapter.in.api.dto;

import jakarta.validation.constraints.NotBlank;

public record AutorRequestDTO(
        @NotBlank(message = "Nome é obrigatório")
        String nome

) {
}
