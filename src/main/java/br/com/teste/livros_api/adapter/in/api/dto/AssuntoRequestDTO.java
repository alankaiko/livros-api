package br.com.teste.livros_api.adapter.in.api.dto;

import jakarta.validation.constraints.NotBlank;

public record AssuntoRequestDTO(
        @NotBlank(message = "Descrição é obrigatório")
        String descricao

) {
}
