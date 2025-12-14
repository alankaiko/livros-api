package br.com.teste.livros_api.adapter.out.persistence.mapper;

import br.com.teste.livros_api.adapter.out.persistence.entity.Assunto;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AssuntoPersistenceMapper {

    AssuntoModel toDomain(Assunto entity);

    Assunto toEntity(AssuntoModel model);

    @BeanMapping(
            nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
            nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE
    )
    void toUpdateModel(AssuntoModel fonteDados, @MappingTarget AssuntoModel alvoDados);
}
