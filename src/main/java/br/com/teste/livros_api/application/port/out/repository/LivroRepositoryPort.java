package br.com.teste.livros_api.application.port.out.repository;

import br.com.teste.livros_api.domain.model.LivroFiltroRequestModel;
import br.com.teste.livros_api.domain.model.LivroModel;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface LivroRepositoryPort {

    LivroModel salvar(LivroModel model);

    Optional<LivroModel> buscarPorId(Integer codigo);

    void deletar(Integer codigo);

    List<LivroModel> buscarTodos();

    Page<LivroModel> buscarPaginados(LivroFiltroRequestModel dto);

    LivroModel atualizar(LivroModel domain, LivroModel livroModel);
}
