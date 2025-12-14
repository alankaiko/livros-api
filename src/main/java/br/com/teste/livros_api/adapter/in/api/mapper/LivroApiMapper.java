package br.com.teste.livros_api.adapter.in.api.mapper;

import br.com.teste.livros_api.adapter.in.api.dto.LivroFiltroRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.LivroRequestDTO;
import br.com.teste.livros_api.adapter.in.api.dto.LivroResponseDTO;
import br.com.teste.livros_api.domain.model.AssuntoModel;
import br.com.teste.livros_api.domain.model.AutorModel;
import br.com.teste.livros_api.domain.model.LivroFiltroRequestModel;
import br.com.teste.livros_api.domain.model.LivroModel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring", uses = {AutorApiMapper.class, AssuntoApiMapper.class})
public interface LivroApiMapper {

    LivroResponseDTO toResponseDTO(LivroModel livro);

    @Mapping(target = "idLivro", ignore = true)
    @Mapping(target = "autores", expression = "java(mapAutoresIds(dto.autoresIds()))")
    @Mapping(target = "assuntos", expression = "java(mapAssuntosIds(dto.assuntosIds()))")
    LivroModel toDomain(LivroRequestDTO dto);

    LivroFiltroRequestModel toFiltroDomain(LivroFiltroRequestDTO dto);

    default List<AutorModel> mapAutoresIds(List<Integer> ids) {
        if (ids == null) return null;
        return ids.stream()
                .map(id -> {
                    AutorModel autor = new AutorModel();
                    autor.setIdAutor(id);
                    return autor;
                })
                .collect(Collectors.toList());
    }

    default List<AssuntoModel> mapAssuntosIds(List<Integer> ids) {
        if (ids == null) return null;
        return ids.stream()
                .map(id -> {
                    AssuntoModel assunto = new AssuntoModel();
                    assunto.setIdAssunto(id);
                    return assunto;
                })
                .collect(Collectors.toList());
    }

}
