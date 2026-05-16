package com.excelapi.ExcelApi.service;

import com.excelapi.ExcelApi.dao.DataRepository;
import com.excelapi.ExcelApi.entity.Product;
import com.excelapi.ExcelApi.helper.ExcelHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.util.List;

@Service
public class ExcelService {

    @Autowired
    private DataRepository dataRepository;

    public ByteArrayInputStream getActualData() {
        try {
            List<Product> products = dataRepository.findAll();
            return ExcelHelper.dataToExcel(products);
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate Excel file", e);
        }
    }
}
