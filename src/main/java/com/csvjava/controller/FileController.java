package com.csvjava.controller;

import com.csvjava.model.Registro;
import com.csvjava.service.CsvService;
import com.csvjava.service.PdfService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api")
public class FileController {

    private final CsvService csvService;
    private final PdfService pdfService;

    public FileController(CsvService csvService, PdfService pdfService) {
        this.csvService = csvService;
        this.pdfService = pdfService;
    }

    @PostMapping(value = "/procesar", produces = MediaType.APPLICATION_PDF_VALUE)
    public ResponseEntity<byte[]> procesar(@RequestParam("file") MultipartFile file) throws Exception {

        List<Registro> registros = csvService.leer(file);
        long totalHoras = csvService.totalHoras(registros);
        byte[] pdf = pdfService.generar(registros, totalHoras);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
