package br.com.teste.livros_api.adapter.in.api.mapper;

import br.com.teste.livros_api.adapter.in.api.dto.AssuntoFiltroRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.AssuntoRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.AssuntoResponseDTO;
import br.com.teste.livros_api.domain.model.AssuntoFiltroRequestModel;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AssuntoApiMapper {

    AssuntoResponseDTO toResponseDTO(AssuntoModel assunto);

    AssuntoModel toDomain(AssuntoRequestDTO dto);

    AssuntoFiltroRequestModel toFiltroDomain(AssuntoFiltroRequestDTO dto);


}
