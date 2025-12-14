package br.com.teste.livros_api.adapter.in.api.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

@Getter
@Setter
public class AbstractDTO implements Pageable {
    private int pagina;

    private int itensPorPagina;

    private String campoOrdenacao;

    private String direcaoOrdenacao = "ASC";

    @Override
    public int getPageNumber() {
        return this.getPagina();
    }

    @Override
    public int getPageSize() {
        return this.getItensPorPagina();
    }

    @Override
    public long getOffset() {
        return this.itensPorPagina * this.getPagina();
    }

    @Override
    public Sort getSort() {
        if (campoOrdenacao == null || campoOrdenacao.isEmpty()) {
            return Sort.unsorted();
        }
        return "DESC".equalsIgnoreCase(direcaoOrdenacao)
                ? Sort.by(campoOrdenacao).descending()
                : Sort.by(campoOrdenacao).ascending();
    }

    @Override
    public Pageable next() {
        return null;
    }

    @Override
    public Pageable previousOrFirst() {
        return null;
    }

    @Override
    public Pageable first() {
        return null;
    }

    @Override
    public Pageable withPage(int pageNumber) {
        return null;
    }

    @Override
    public boolean hasPrevious() {
        return false;
    }
}
