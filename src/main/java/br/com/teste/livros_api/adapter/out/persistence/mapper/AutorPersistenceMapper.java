package br.com.teste.livros_api.adapter.out.persistence.mapper;

import br.com.teste.livros_api.adapter.out.persistence.entity.Autor;
import br.com.teste.livros_api.domain.model.AutorModel;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AutorPersistenceMapper {

    AutorModel toDomain(Autor entity);

    Autor toEntity(AutorModel model);

    @BeanMapping(
            nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    void toUpdateModel(AutorModel fonteDados, @MappingTarget AutorModel alvoDados);
}
