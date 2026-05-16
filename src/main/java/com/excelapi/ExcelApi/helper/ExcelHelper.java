package com.excelapi.ExcelApi.helper;

import com.excelapi.ExcelApi.entity.Product;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class ExcelHelper {

    private static final String[] HEADERS = {
            "Product ID",
            "Product Name",
            "Product Price",
            "Product Description"
    };

    private static final String SHEET_NAME = "Products";

    public static ByteArrayInputStream dataToExcel(List<Product> products)
            throws IOException {

        Workbook workbook = new XSSFWorkbook();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        Sheet sheet = workbook.createSheet(SHEET_NAME);

        // Header Row
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < HEADERS.length; i++) {
            headerRow.createCell(i).setCellValue(HEADERS[i]);
        }

        // Data Rows
        int rowIdx = 1;
        for (Product product : products) {
            Row row = sheet.createRow(rowIdx++);

            row.createCell(0).setCellValue(product.getProductId());
            row.createCell(1).setCellValue(product.getProductName());
            row.createCell(2).setCellValue(product.getProductPrice());
            row.createCell(3).setCellValue(product.getProductDes());
        }

        // Auto-size columns
        for (int i = 0; i < HEADERS.length; i++) {
            sheet.autoSizeColumn(i);
        }

        workbook.write(out);
        workbook.close();

        return new ByteArrayInputStream(out.toByteArray());
    }
}
