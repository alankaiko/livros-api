package br.com.teste.livros_api.application.service;

import br.com.teste.livros_api.application.port.in.AssuntoServicePort;
import br.com.teste.livros_api.application.port.out.repository.AssuntoRepositoryPort;
import br.com.teste.livros_api.domain.model.AssuntoFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssuntoService implements AssuntoServicePort {

    private final AssuntoRepositoryPort assuntoRepositoryPort;

    @Override
    public AssuntoModel salvar(AssuntoModel livro) {
        return this.assuntoRepositoryPort.salvar(livro);
    }

    @Override
    public List<AssuntoModel> buscarTodos() {
        return this.assuntoRepositoryPort.buscarTodos();
    }

    @Override
    public Page<AssuntoModel> buscarComPaginacao(AssuntoFiltroRequestModel dto) {
        return this.assuntoRepositoryPort.buscarPaginados(dto);
    }

    @Override
    public AssuntoModel buscarPorId(Integer idLivro) {
        return this.assuntoRepositoryPort.buscarPorId(idLivro).orElse(null);
    }

    @Override
    public void excluir(Integer idLivro) {
        this.assuntoRepositoryPort.deletar(idLivro);
    }

    @Override
    public AssuntoModel atualizar(Integer codigo, AssuntoModel domain) {
        return this.assuntoRepositoryPort.atualizar(domain, this.buscarPorId(codigo));
    }
}
