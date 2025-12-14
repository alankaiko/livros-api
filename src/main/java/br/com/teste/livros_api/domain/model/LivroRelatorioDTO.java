package br.com.teste.livros_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LivroRelatorioDTO {

    private String nomeAutor;
    private String tituloLivro;
    private Integer edicao;
    private String anoPublicacao;
    private String assuntos;

}
