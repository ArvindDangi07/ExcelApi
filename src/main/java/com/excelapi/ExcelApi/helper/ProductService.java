package com.excelapi.ExcelApi.helper;


import com.excelapi.ExcelApi.dao.DataRepository;
import com.excelapi.ExcelApi.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {

    @Autowired
    private DataRepository dataRepository;


    public void save(MultipartFile file)
    {
        try{
            List<Product> products = Helper.ConvertExcelToListOfProduct(file.getInputStream());
            this.dataRepository.saveAll(products);


        }catch(IOException e)
        {
            e.printStackTrace();
        }
    }

    public List<Product> getAllProduct()
    {
        return this.dataRepository.findAll();
    }





}
