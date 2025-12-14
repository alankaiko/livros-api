package br.com.teste.livros_api.adapter.out.persistence.repository;

import br.com.teste.livros_api.adapter.out.persistence.entity.Assunto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AssuntoJpaRepository extends JpaRepository<Assunto, Integer> {
}
