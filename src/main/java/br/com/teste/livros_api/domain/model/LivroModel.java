package br.com.teste.livros_api.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LivroModel {

    private Integer idLivro;

    private String titulo;

    private Integer edicao;

    private String anoPublicacao;

    private List<AutorModel> autores;

    private List<AssuntoModel> assuntos;

}
