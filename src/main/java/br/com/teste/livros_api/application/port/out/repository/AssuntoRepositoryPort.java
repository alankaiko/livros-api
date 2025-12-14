package br.com.teste.livros_api.application.port.out.repository;

import br.com.teste.livros_api.domain.model.AssuntoFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface AssuntoRepositoryPort {

    AssuntoModel salvar(AssuntoModel model);

    Optional<AssuntoModel> buscarPorId(Integer codigo);

    void deletar(Integer codigo);

    List<AssuntoModel> buscarTodos();

    Page<AssuntoModel> buscarPaginados(AssuntoFiltroRequestModel dto);

    AssuntoModel atualizar(AssuntoModel domain, AssuntoModel model);
}
