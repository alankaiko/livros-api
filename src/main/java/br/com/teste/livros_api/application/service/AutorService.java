package br.com.teste.livros_api.application.service;

import br.com.teste.livros_api.application.port.in.AutorServicePort;
import br.com.teste.livros_api.application.port.out.repository.AutorRepositoryPort;
import br.com.teste.livros_api.domain.model.AutorFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AutorModel;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService implements AutorServicePort {

    private final AutorRepositoryPort autorRepositoryPort;

    @Override
    public AutorModel salvar(AutorModel model) {
        return this.autorRepositoryPort.salvar(model);
    }

    @Override
    public List<AutorModel> buscarTodos() {
        return this.autorRepositoryPort.buscarTodos();
    }

    @Override
    public Page<AutorModel> buscarComPaginacao(AutorFiltroRequestModel dto) {
        return this.autorRepositoryPort.buscarPaginados(dto);
    }


    @Override
    public AutorModel buscarPorId(Integer idLivro) {
        return this.autorRepositoryPort.buscarPorId(idLivro).orElse(null);
    }

    @Override
    public void excluir(Integer idLivro) {
        this.autorRepositoryPort.deletar(idLivro);
    }

    @Override
    public AutorModel atualizar(Integer codigo, AutorModel novosDados) {
        AutorModel autorSalvo = this.buscarPorId(codigo);

        return this.autorRepositoryPort.atualizar(novosDados, autorSalvo);
    }
}
