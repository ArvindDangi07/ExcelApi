package com.excelapi.ExcelApi.controller;

import com.excelapi.ExcelApi.helper.Helper;
import com.excelapi.ExcelApi.helper.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class ProductController {


    @Autowired
    private ProductService productService;

    @PostMapping("/upload")
    public ResponseEntity<?> UploadExcelFile(@RequestParam("file") MultipartFile file)
    {
        if(Helper.CheckFileType(file))
        {
            //true
            this.productService.save(file);
            return ResponseEntity.ok(
                    Map.of("message", "file is uploaded and data is saved to database")
            );

        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Please Upload excel File");
    }

    @GetMapping("/GetProducts")
    public String getAllProducts()
    {

        return this.productService.getAllProduct().toString();
    }

}
