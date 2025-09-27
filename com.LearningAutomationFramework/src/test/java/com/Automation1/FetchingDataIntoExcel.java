package com.Automation1;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FetchingDataIntoExcel {
	static String path = "./src/main/resources/Data.xlsx";
	public static void main(String[] args) throws EncryptedDocumentException,IOException{
		FileInputStream f = new FileInputStream(path);
		Workbook book = WorkbookFactory.create(f);
		Sheet sheet = book.createSheet("RegisterData1");
		Row row = sheet.createRow(1);
		Cell cell = row.createCell(0);
		cell.setCellValue("aman@123");
		FileOutputStream f1 = new FileOutputStream(path);
		book.write(f1);
		book.close();
		System.out.println("data entered successfully");
	}

}
