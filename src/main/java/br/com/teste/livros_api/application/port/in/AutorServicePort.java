package br.com.teste.livros_api.application.port.in;

import br.com.teste.livros_api.domain.model.AutorFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AutorModel;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AutorServicePort {

    AutorModel salvar(AutorModel model);

    List<AutorModel> buscarTodos();

    Page<AutorModel> buscarComPaginacao(AutorFiltroRequestModel dto);

    AutorModel buscarPorId(Integer codigo);

    void excluir(Integer codigo);

    AutorModel atualizar(Integer codigo, AutorModel novosDados);
}
