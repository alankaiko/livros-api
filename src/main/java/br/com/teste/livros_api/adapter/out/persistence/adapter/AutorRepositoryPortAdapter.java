package br.com.teste.livros_api.adapter.out.persistence.adapter;

import br.com.teste.livros_api.adapter.out.persistence.entity.Autor;
import br.com.teste.livros_api.adapter.out.persistence.mapper.AutorPersistenceMapper;
import br.com.teste.livros_api.adapter.out.persistence.repository.AutorJpaRepository;
import br.com.teste.livros_api.application.port.out.repository.AutorRepositoryPort;
import br.com.teste.livros_api.domain.model.AutorFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AutorModel;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AutorRepositoryPortAdapter implements AutorRepositoryPort {

    private final AutorPersistenceMapper mapper;
    private final AutorJpaRepository autorJpaRepository;

    @Override
    public AutorModel salvar(AutorModel model) {
        Autor entity = this.autorJpaRepository.save(this.mapper.toEntity(model));
        return this.mapper.toDomain(entity);
    }

    @Override
    public Optional<AutorModel> buscarPorId(Integer codigo) {
        return this.autorJpaRepository.findById(codigo)
                .map(this.mapper::toDomain);
    }


    @Override
    public void deletar(Integer codigo) {
        this.autorJpaRepository.deleteById(codigo);
    }

    @Override
    public List<AutorModel> buscarTodos() {
        return this.autorJpaRepository.findAll()
                .stream()
                .map(this.mapper::toDomain)
                .toList();
    }

    @Override
    public Page<AutorModel> buscarPaginados(AutorFiltroRequestModel dto) {
        return this.autorJpaRepository.findAll(dto)
                .map(this.mapper::toDomain);
    }

    @Override
    public AutorModel atualizar(AutorModel novosDados, AutorModel autorSalvo) {
        this.mapper.toUpdateModel(novosDados, autorSalvo);

        Autor autor = this.autorJpaRepository.save(this.mapper.toEntity(autorSalvo));
        return this.mapper.toDomain(autor);
    }
}
