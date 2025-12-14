package br.com.teste.livros_api.adapter.out.persistence.adapter;

import br.com.teste.livros_api.adapter.out.persistence.entity.Assunto;
import br.com.teste.livros_api.adapter.out.persistence.mapper.AssuntoPersistenceMapper;
import br.com.teste.livros_api.adapter.out.persistence.repository.AssuntoJpaRepository;
import br.com.teste.livros_api.application.port.out.repository.AssuntoRepositoryPort;
import br.com.teste.livros_api.domain.model.AssuntoFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AssuntoRepositoryPortAdapter implements AssuntoRepositoryPort {

    private final AssuntoPersistenceMapper mapper;
    private final AssuntoJpaRepository assuntoJpaRepository;

    @Override
    public AssuntoModel salvar(AssuntoModel model) {
        Assunto entity = this.assuntoJpaRepository.save(this.mapper.toEntity(model));
        return this.mapper.toDomain(entity);
    }

    @Override
    public Optional<AssuntoModel> buscarPorId(Integer codigo) {
        return this.assuntoJpaRepository.findById(codigo)
                .map(this.mapper::toDomain);
    }


    @Override
    public void deletar(Integer codigo) {
        this.assuntoJpaRepository.deleteById(codigo);
    }

    @Override
    public List<AssuntoModel> buscarTodos() {
        return this.assuntoJpaRepository.findAll()
                .stream()
                .map(this.mapper::toDomain)
                .toList();
    }

    @Override
    public Page<AssuntoModel> buscarPaginados(AssuntoFiltroRequestModel dto) {
        return this.assuntoJpaRepository.findAll(dto)
                .map(this.mapper::toDomain);
    }

    @Override
    public AssuntoModel atualizar(AssuntoModel novosDados, AssuntoModel livroSalvo) {
        this.mapper.toUpdateModel(novosDados, livroSalvo);

        Assunto livro = this.assuntoJpaRepository.save(this.mapper.toEntity(livroSalvo));
        return this.mapper.toDomain(livro);
    }
}
