package com.example.versioning.controller;

import com.example.versioning.model.StudentV1;
import com.example.versioning.model.StudentV2;
import com.example.versioning.service.PdfService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
/*import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController*/
import java.io.ByteArrayInputStream;
import org.springframework.http.*;



@RestController
@RequestMapping(produces = {"application/json", "application/xml"})
public class StudentController {

    @Autowired
    private PdfService pdfService;

    @GetMapping("/v1/student")
    public StudentV1 getStudentV1() {
        //  returning object with real data
        return new StudentV1("baddi", 21);
    }

    @GetMapping("/v2/student")
    public StudentV2 getStudentV2() {
        return new StudentV2("baddi", "baddi", "1234-5678-9012");
    }

    // Header-based versioning
    @GetMapping("/student")
    public Object getStudentByHeader(
            @RequestHeader(value = "X-API-VERSION", defaultValue = "false") String version) {

        if ("2".equals(version)) {
            return new StudentV2("baddi", "baddi", "9876-5432-1098");
        }
        return new StudentV1("maddy", 21);
    }

    @PostMapping(value = "/pdf", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public ResponseEntity<byte[]> generatePdf(
            @RequestParam(name = "version", defaultValue = "1") String version,
            @RequestBody(required = false) Object studentRequest) {

        ByteArrayInputStream bis;

        if ("2".equals(version) && studentRequest instanceof StudentV2 studentV2) {
            bis = pdfService.generateStudentV2Pdf(studentV2);
        } else if (studentRequest instanceof StudentV1 studentV1) {
            bis = pdfService.generateStudentV1Pdf(studentV1);
        } else {
            // Default fallback PDF (empty)
            bis = pdfService.generateStudentV1Pdf(new StudentV1("baddi", 21));
        }
        bis = pdfService.generateStudentV2Pdf(new StudentV2("baddi", "baddi", "1234-5678-9012"));

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=student.pdf");

        return ResponseEntity
                .ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(bis.readAllBytes());
    }
}
