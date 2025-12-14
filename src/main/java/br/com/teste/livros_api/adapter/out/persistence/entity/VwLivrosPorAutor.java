package br.com.teste.livros_api.adapter.out.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

import java.io.Serializable;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Immutable
@Table(name = "vw_livros_por_autor")
@IdClass(VwLivrosPorAutorId.class)
public class VwLivrosPorAutor implements Serializable {

    @Id
    @Column(name = "id_livro")
    private Integer idLivro;

    @Id
    @Column(name = "id_autor")
    private Integer idAutor;

    @Column(name = "nome_autor")
    private String nomeAutor;

    @Column(name = "titulo")
    private String titulo;

    @Column(name = "edicao")
    private Integer edicao;

    @Column(name = "ano_publicacao")
    private String anoPublicacao;

    @Column(name = "assuntos")
    private String assuntos;

}
