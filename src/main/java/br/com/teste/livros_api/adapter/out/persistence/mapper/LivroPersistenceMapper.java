package br.com.teste.livros_api.adapter.out.persistence.mapper;

import br.com.teste.livros_api.adapter.out.persistence.entity.Autor;
import br.com.teste.livros_api.adapter.out.persistence.entity.Assunto;
import br.com.teste.livros_api.adapter.out.persistence.entity.Livro;
import br.com.teste.livros_api.adapter.out.persistence.entity.LivroAssunto;
import br.com.teste.livros_api.adapter.out.persistence.entity.LivroAutor;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import br.com.teste.livros_api.domain.model.AutorModel;
import br.com.teste.livros_api.domain.model.LivroModel;
import org.mapstruct.*;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {AutorPersistenceMapper.class, AssuntoPersistenceMapper.class})
public interface LivroPersistenceMapper {

    @Mapping(target = "autores", expression = "java(mapAutoresFromEntity(entity))")
    @Mapping(target = "assuntos", expression = "java(mapAssuntosFromEntity(entity))")
    LivroModel toDomain(Livro entity);

    @Mapping(target = "livroAutores", ignore = true)
    @Mapping(target = "livroAssuntos", ignore = true)
    Livro toEntity(LivroModel model);

    @BeanMapping(
            nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    @Mapping(target = "autores", ignore = true)
    @Mapping(target = "assuntos", ignore = true)
    void toUpdateModel(LivroModel fonteDados, @MappingTarget LivroModel alvoDados);

    default List<AutorModel> mapAutoresFromEntity(Livro livro) {
        if (livro.getLivroAutores() == null) return null;
        return livro.getLivroAutores().stream()
                .map(la -> {
                    AutorModel model = new AutorModel();
                    model.setIdAutor(la.getAutor().getIdAutor());
                    model.setNome(la.getAutor().getNome());
                    return model;
                })
                .collect(Collectors.toList());
    }

    default List<AssuntoModel> mapAssuntosFromEntity(Livro livro) {
        if (livro.getLivroAssuntos() == null) return null;
        return livro.getLivroAssuntos().stream()
                .map(la -> {
                    AssuntoModel model = new AssuntoModel();
                    model.setIdAssunto(la.getAssunto().getIdAssunto());
                    model.setDescricao(la.getAssunto().getDescricao());
                    return model;
                })
                .collect(Collectors.toList());
    }
}
