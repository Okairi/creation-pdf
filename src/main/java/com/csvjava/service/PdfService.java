package com.csvjava.service;
import com.csvjava.model.Registro;
import com.lowagie.text.Document;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class PdfService {

    public byte[] generar(List<Registro> registros, long total) throws Exception {
        Document doc = new Document();
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        PdfWriter.getInstance(doc, baos);
        doc.open();

        doc.add(new Paragraph("Reporte de horas trabajadas"));
        doc.add(new Paragraph("\n"));

        PdfPTable table = new PdfPTable(4);
        table.addCell("Nombre");
        table.addCell("Inicio");
        table.addCell("Fin");
        table.addCell("Horas");

        for (Registro r : registros) {
            table.addCell(r.getNombre());
            table.addCell(r.getInicio().toString());
            table.addCell(r.getFin().toString());
            table.addCell(String.valueOf(r.getHoras()));
        }

        doc.add(table);
        doc.add(new Paragraph("\nTotal Horas: " + total));
        doc.close();

        return baos.toByteArray();
    }
}
