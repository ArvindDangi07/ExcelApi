package com.excelapi.ExcelApi.helper;

import com.excelapi.ExcelApi.entity.Product;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Helper {

    //to check content type of file
    public static boolean CheckFileType(MultipartFile file)
    {
        String contentType = file.getContentType();
        if(contentType.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")){
            return true;
        } else {
            return false;
        }
    }


    //convert excel to list of product

    public static List<Product> ConvertExcelToListOfProduct(InputStream inputStream)
    {
        List<Product> productList = new ArrayList<>();

        try{

         XSSFWorkbook workbook =   new XSSFWorkbook(inputStream);

            XSSFSheet sheet = workbook.getSheetAt(0);


            int rowNumber = 0;
            for (Row row : sheet) {
                if (rowNumber == 0) {
                    rowNumber++;
                    continue;
                }

                Iterator<Cell> cellIterator = row.cellIterator();
                int cid = 0;
                Product p = new Product();
                while (cellIterator.hasNext()) {
                    Cell cell = cellIterator.next();

                    switch (cid){
                        case 0:
                            p.setProductId((int)cell.getNumericCellValue());
                            break;
                        case 1:
                            p.setProductName(cell.getStringCellValue());
                            break;
                        case 2:
                            p.setProductDes(cell.getStringCellValue());
                            break;
                        case 3:
                            p.setProductPrice(cell.getNumericCellValue());
                            break;
                        default:
                            System.out.println("Unable To Upload");
                            break;

                    }
                    cid++;
                }
                productList.add(p);


            }

        }catch(Exception e)
        {
            e.printStackTrace();
        }
        return productList;
    }



}
