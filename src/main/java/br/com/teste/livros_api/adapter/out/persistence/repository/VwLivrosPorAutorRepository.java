package br.com.teste.livros_api.adapter.out.persistence.repository;

import br.com.teste.livros_api.adapter.out.persistence.entity.VwLivrosPorAutor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VwLivrosPorAutorRepository extends JpaRepository<VwLivrosPorAutor, Integer> {
}
