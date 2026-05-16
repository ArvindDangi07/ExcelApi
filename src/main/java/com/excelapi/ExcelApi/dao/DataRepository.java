package com.excelapi.ExcelApi.dao;

import com.excelapi.ExcelApi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DataRepository  extends JpaRepository<Product,Integer> {
}
