package br.com.teste.livros_api.adapter.in.api.mapper;

import br.com.teste.livros_api.adapter.in.api.dto.*;
import br.com.teste.livros_api.domain.model.AutorFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AutorModel;
import br.com.teste.livros_api.domain.model.LivroFiltroRequestModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AutorApiMapper {

    AutorResponseDTO toResponseDTO(AutorModel model);

    AutorModel toDomain(AutorRequestDTO dto);

    AutorFiltroRequestModel toFiltroDomain(AutorFiltroRequestDTO dto);


}
