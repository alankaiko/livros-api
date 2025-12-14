package br.com.teste.livros_api.adapter.in.api.controller;

import br.com.teste.livros_api.application.service.RelatorioService;
import lombok.RequiredArgsConstructor;
import net.sf.dynamicreports.report.exception.DRException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "${api.path}/relatorios")
public class RelatorioController {

    private final RelatorioService relatorioService;

    @GetMapping("/livros-por-autor")
    public ResponseEntity<byte[]> gerarRelatorioLivrosPorAutor() throws DRException {
        byte[] pdf = relatorioService.gerarRelatorioLivrosPorAutor();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "relatorio-livros-por-autor.pdf");
        headers.setContentLength(pdf.length);

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }

}
