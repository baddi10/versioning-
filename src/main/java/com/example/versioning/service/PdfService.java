package com.example.versioning.service;

import com.example.versioning.model.StudentV1;
import com.example.versioning.model.StudentV2;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
public class PdfService {
    public ByteArrayInputStream generateStudentV1Pdf(StudentV1 student) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            document.add(new Paragraph("Student V1 Details", titleFont));
            document.add(Chunk.NEWLINE);
            document.add(new Paragraph("Name: " + student.getName()));
            document.add(Chunk.NEWLINE);
            document.add(new Paragraph("Age: " + student.getAge()));
            document.close();
        } catch (DocumentException e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }

    public ByteArrayInputStream generateStudentV2Pdf(StudentV2 student) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            document.add(new Paragraph("Student V2 Details", titleFont));
            document.add(Chunk.NEWLINE);
            document.add(new Paragraph("First Name: " + student.getFirstName()));
            document.add(new Paragraph("Last Name: " + student.getLastName()));
            document.add(new Paragraph("Course: " + student.getAadhar()));
            document.close();
        } catch (DocumentException e) {
            e.printStackTrace();
        }

        return new ByteArrayInputStream(out.toByteArray());
    }
}
