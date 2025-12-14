package br.com.teste.livros_api.adapter.out.persistence.adapter;

import br.com.teste.livros_api.adapter.out.persistence.entity.Assunto;
import br.com.teste.livros_api.adapter.out.persistence.entity.Autor;
import br.com.teste.livros_api.adapter.out.persistence.entity.Livro;
import br.com.teste.livros_api.adapter.out.persistence.entity.LivroAssunto;
import br.com.teste.livros_api.adapter.out.persistence.entity.LivroAutor;
import br.com.teste.livros_api.adapter.out.persistence.mapper.LivroPersistenceMapper;
import br.com.teste.livros_api.adapter.out.persistence.repository.AssuntoJpaRepository;
import br.com.teste.livros_api.adapter.out.persistence.repository.AutorJpaRepository;
import br.com.teste.livros_api.adapter.out.persistence.repository.LivroJpaRepository;
import br.com.teste.livros_api.application.port.out.repository.LivroRepositoryPort;
import br.com.teste.livros_api.domain.exception.DatabaseException;
import br.com.teste.livros_api.domain.exception.ResourceNotFoundException;
import br.com.teste.livros_api.domain.model.LivroFiltroRequestModel;
import br.com.teste.livros_api.domain.model.LivroModel;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class LivroRepositoryPortAdapter implements LivroRepositoryPort {

    private final LivroPersistenceMapper mapper;
    private final LivroJpaRepository livroJpaRepository;
    private final AutorJpaRepository autorJpaRepository;
    private final AssuntoJpaRepository assuntoJpaRepository;

    @Override
    public LivroModel salvar(LivroModel livro) {
        try {
            Livro entity = this.mapper.toEntity(livro);
            
            entity.setLivroAutores(criarLivroAutores(livro, entity));
            entity.setLivroAssuntos(criarLivroAssuntos(livro, entity));
            
            Livro savedEntity = this.livroJpaRepository.save(entity);
            return this.mapper.toDomain(savedEntity);
        } catch (DataAccessException e) {
            throw new DatabaseException("Erro ao salvar livro no banco de dados", e);
        }
    }
    
    private List<LivroAutor> criarLivroAutores(LivroModel model, Livro livro) {
        if (model.getAutores() == null) return null;
        return model.getAutores().stream()
                .map(autorModel -> {
                    LivroAutor la = new LivroAutor();
                    la.setLivro(livro);
                    Autor autor = autorJpaRepository.findById(autorModel.getIdAutor())
                            .orElseThrow(() -> new ResourceNotFoundException("Autor não encontrado com ID: " + autorModel.getIdAutor()));
                    la.setAutor(autor);
                    return la;
                })
                .collect(Collectors.toList());
    }
    
    private List<LivroAssunto> criarLivroAssuntos(LivroModel model, Livro livro) {
        if (model.getAssuntos() == null) return null;
        return model.getAssuntos().stream()
                .map(assuntoModel -> {
                    LivroAssunto la = new LivroAssunto();
                    la.setLivro(livro);
                    Assunto assunto = assuntoJpaRepository.findById(assuntoModel.getIdAssunto())
                            .orElseThrow(() -> new ResourceNotFoundException("Assunto não encontrado com ID: " + assuntoModel.getIdAssunto()));
                    la.setAssunto(assunto);
                    return la;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Optional<LivroModel> buscarPorId(Integer codigo) {
        return this.livroJpaRepository.findById(codigo)
                .map(this.mapper::toDomain);
    }


    @Override
    public void deletar(Integer codigo) {
        try {
            this.livroJpaRepository.deleteById(codigo);
        } catch (DataAccessException e) {
            throw new DatabaseException("Erro ao excluir livro do banco de dados", e);
        }
    }

    @Override
    public List<LivroModel> buscarTodos() {
        return this.livroJpaRepository.findAll()
                .stream()
                .map(this.mapper::toDomain)
                .toList();
    }

    @Override
    public Page<LivroModel> buscarPaginados(LivroFiltroRequestModel dto) {
        return this.livroJpaRepository.findAll(dto)
                .map(this.mapper::toDomain);
    }

    @Override
    public LivroModel atualizar(LivroModel novosDados, LivroModel livroSalvo) {
        try {
            this.mapper.toUpdateModel(novosDados, livroSalvo);
            
            livroSalvo.setAutores(novosDados.getAutores());
            livroSalvo.setAssuntos(novosDados.getAssuntos());

            Livro entity = this.mapper.toEntity(livroSalvo);
            
            if (entity.getIdLivro() != null) {
                Livro existingLivro = this.livroJpaRepository.findById(entity.getIdLivro()).orElse(null);
                if (existingLivro != null) {
                    if (existingLivro.getLivroAutores() != null) {
                        existingLivro.getLivroAutores().clear();
                    }
                    if (existingLivro.getLivroAssuntos() != null) {
                        existingLivro.getLivroAssuntos().clear();
                    }
                }
            }
            
            entity.setLivroAutores(criarLivroAutores(livroSalvo, entity));
            entity.setLivroAssuntos(criarLivroAssuntos(livroSalvo, entity));
            
            Livro savedEntity = this.livroJpaRepository.save(entity);
            return this.mapper.toDomain(savedEntity);
        } catch (DataAccessException e) {
            throw new DatabaseException("Erro ao atualizar livro no banco de dados", e);
        }
    }
}
