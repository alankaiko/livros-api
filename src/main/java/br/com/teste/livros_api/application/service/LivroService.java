package br.com.teste.livros_api.application.service;

import br.com.teste.livros_api.application.port.in.LivroServicePort;
import br.com.teste.livros_api.application.port.out.repository.LivroRepositoryPort;
import br.com.teste.livros_api.domain.exception.ResourceNotFoundException;
import br.com.teste.livros_api.domain.model.LivroFiltroRequestModel;
import br.com.teste.livros_api.domain.model.LivroModel;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LivroService implements LivroServicePort {

    private final LivroRepositoryPort livroRepositoryPort;

    @Override
    public LivroModel salvar(LivroModel livro) {
        return this.livroRepositoryPort.salvar(livro);
    }

    @Override
    public List<LivroModel> buscarTodos() {
        return this.livroRepositoryPort.buscarTodos();
    }

    @Override
    public Page<LivroModel> buscarComPaginacao(LivroFiltroRequestModel dto) {
        return this.livroRepositoryPort.buscarPaginados(dto);
    }

    @Override
    public LivroModel buscarPorId(Integer idLivro) {
        return this.livroRepositoryPort.buscarPorId(idLivro)
                .orElseThrow(() -> new ResourceNotFoundException("Livro não encontrado com ID: " + idLivro));
    }

    @Override
    public void excluir(Integer idLivro) {
        LivroModel livro = this.buscarPorId(idLivro);
        this.livroRepositoryPort.deletar(idLivro);
    }

    @Override
    public LivroModel atualizar(Integer codigo, LivroModel domain) {
        LivroModel livroExistente = this.buscarPorId(codigo);
        return this.livroRepositoryPort.atualizar(domain, livroExistente);
    }
}
