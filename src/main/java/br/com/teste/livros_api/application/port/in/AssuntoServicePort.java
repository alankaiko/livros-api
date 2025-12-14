package br.com.teste.livros_api.application.port.in;

import br.com.teste.livros_api.domain.model.AssuntoFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AssuntoServicePort {

    AssuntoModel salvar(AssuntoModel model);

    List<AssuntoModel> buscarTodos();

    Page<AssuntoModel> buscarComPaginacao(AssuntoFiltroRequestModel dto);

    AssuntoModel buscarPorId(Integer codigo);

    void excluir(Integer codigo);

    AssuntoModel atualizar(Integer codigo, AssuntoModel domain);
}
