package br.com.teste.livros_api.application.service;

import br.com.teste.livros_api.adapter.out.persistence.entity.VwLivrosPorAutor;
import br.com.teste.livros_api.adapter.out.persistence.repository.VwLivrosPorAutorRepository;
import br.com.teste.livros_api.domain.model.LivroRelatorioDTO;
import lombok.RequiredArgsConstructor;
import net.sf.dynamicreports.jasper.builder.JasperReportBuilder;
import net.sf.dynamicreports.report.builder.DynamicReports;
import net.sf.dynamicreports.report.builder.column.TextColumnBuilder;
import net.sf.dynamicreports.report.builder.group.ColumnGroupBuilder;
import net.sf.dynamicreports.report.constant.PageType;
import net.sf.dynamicreports.report.exception.DRException;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.stream.Collectors;

import static net.sf.dynamicreports.report.builder.DynamicReports.*;

@Service
@RequiredArgsConstructor
public class RelatorioService {

    private final VwLivrosPorAutorRepository vwLivrosPorAutorRepository;

    public byte[] gerarRelatorioLivrosPorAutor() throws DRException {

        List<VwLivrosPorAutor> viewData = vwLivrosPorAutorRepository.findAll();

        List<LivroRelatorioDTO> dados = viewData.stream()
                .map(view -> {
                    LivroRelatorioDTO dto = new LivroRelatorioDTO();
                    dto.setNomeAutor(view.getNomeAutor());
                    dto.setTituloLivro(view.getTitulo());
                    dto.setEdicao(view.getEdicao());
                    dto.setAnoPublicacao(view.getAnoPublicacao());
                    dto.setAssuntos(view.getAssuntos());
                    return dto;
                })
                .collect(Collectors.toList());

        TextColumnBuilder<String> colAutor = col.column("Autor", "nomeAutor", type.stringType());
        TextColumnBuilder<String> colTitulo = col.column("Título", "tituloLivro", type.stringType());
        TextColumnBuilder<Integer> colEdicao = col.column("Edição", "edicao", type.integerType());
        TextColumnBuilder<String> colAno = col.column("Ano", "anoPublicacao", type.stringType());
        TextColumnBuilder<String> colAssuntos = col.column("Assuntos", "assuntos", type.stringType());

        ColumnGroupBuilder autorGroup = grp.group(colAutor)
                .setHeaderLayout(net.sf.dynamicreports.report.constant.GroupHeaderLayout.VALUE);

        JasperReportBuilder report = DynamicReports.report()
                .setPageFormat(PageType.A4)
                .setColumnTitleStyle(stl.style().bold())
                .columns(colAutor, colTitulo, colEdicao, colAno, colAssuntos)
                .groupBy(autorGroup)
                .title(cmp.text("Relatório de Livros por Autor")
                        .setStyle(stl.style().bold().setFontSize(16)))
                .pageFooter(cmp.pageXofY())
                .setDataSource(dados);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        report.toPdf(baos);

        return baos.toByteArray();
    }

}
