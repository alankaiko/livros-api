package br.com.teste.livros_api.application.port.in;

import br.com.teste.livros_api.domain.model.LivroFiltroRequestModel;
import br.com.teste.livros_api.domain.model.LivroModel;
import org.springframework.data.domain.Page;

import java.util.List;

public interface LivroServicePort {

    LivroModel salvar(LivroModel livro);

    List<LivroModel> buscarTodos();

    Page<LivroModel> buscarComPaginacao(LivroFiltroRequestModel dto);

    LivroModel buscarPorId(Integer codigo);

    void excluir(Integer codigo);

    LivroModel atualizar(Integer codigo, LivroModel domain);
}
