package com.excelapi.ExcelApi.controller;

import com.excelapi.ExcelApi.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ByteArrayInputStream;

@RestController
@RequestMapping("/api/products")
public class ProductExcelController {

    @Autowired
    private ExcelService excelService;

    @GetMapping("/export/excel")
    public ResponseEntity<Resource> downloadProductsExcel() {

        String filename = "products.xlsx";

        ByteArrayInputStream excelData = excelService.getActualData();
        InputStreamResource file = new InputStreamResource(excelData);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=" + filename)
                .contentType(
                        MediaType.parseMediaType(
                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(file);
    }
}
