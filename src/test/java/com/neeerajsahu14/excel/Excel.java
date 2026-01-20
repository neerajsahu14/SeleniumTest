package com.neeerajsahu14.excel;


import java.io.File;

import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel {

    public static void main(String[] args) throws Exception {

    	String excelPath = "/home/neerajsahu14/Downloads/booklist.xlsx";

        OPCPackage pkg = OPCPackage.open(new File(excelPath));
        Workbook wb = new XSSFWorkbook(pkg);

        Sheet sheet = wb.getSheetAt(0);
        int rows = sheet.getPhysicalNumberOfRows();

        System.out.println("First 3 Books:\n");

        int count = 0;

        for (int i = 0; i < rows && count < 3; i++) {

            Row row = sheet.getRow(i);
            if (row == null) continue;

            Cell bookCell = row.getCell(3);   // Column D
            Cell authorCell = row.getCell(5); // Column F
            Cell genreCell = row.getCell(6);  // Column G

            if (bookCell == null || authorCell == null) continue;

            String bookName = bookCell.toString().trim();
            String author   = authorCell.toString().trim();
            String genre    = (genreCell != null) ? genreCell.toString().trim() : "N/A";

            if (bookName.isEmpty()) continue;

            System.out.println("Book: " + bookName);
            System.out.println("Author: " + author);
            System.out.println("Genre: " + genre);
            System.out.println("-------------------");

            count++;
        }

        wb.close();
        pkg.close();
    }
}