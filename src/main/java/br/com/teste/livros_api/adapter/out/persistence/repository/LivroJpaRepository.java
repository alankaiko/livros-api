package br.com.teste.livros_api.adapter.out.persistence.repository;

import br.com.teste.livros_api.adapter.out.persistence.entity.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroJpaRepository extends JpaRepository<Livro, Integer> {
}
