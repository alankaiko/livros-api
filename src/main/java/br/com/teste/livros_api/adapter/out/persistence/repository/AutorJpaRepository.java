package br.com.teste.livros_api.adapter.out.persistence.repository;

import br.com.teste.livros_api.adapter.out.persistence.entity.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorJpaRepository extends JpaRepository<Autor, Integer> {
}
