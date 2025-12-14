package br.com.teste.livros_api.application.port.out.repository;

import br.com.teste.livros_api.domain.model.AutorFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AutorModel;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.Optional;

public interface AutorRepositoryPort {

    AutorModel salvar(AutorModel model);

    Optional<AutorModel> buscarPorId(Integer codigo);

    void deletar(Integer codigo);

    List<AutorModel> buscarTodos();

    Page<AutorModel> buscarPaginados(AutorFiltroRequestModel dto);

    AutorModel atualizar(AutorModel novosDados, AutorModel autorSalvo);
}
