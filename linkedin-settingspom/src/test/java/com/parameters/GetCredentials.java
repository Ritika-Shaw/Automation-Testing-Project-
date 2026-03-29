package com.parameters;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class GetCredentials {
	public String[] getCredentialsFromExcel(int sheetNo, int rowNo) throws IOException {

		FileInputStream fis = new FileInputStream("src/test/resources/excelsreaderLinkedIn.xlsx");

		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet = wb.getSheetAt(sheetNo);
		XSSFRow row = sheet.getRow(rowNo);
		XSSFCell cell1 = row.getCell(0);

		String[] data = new String[1];
		data[0] = cell1.getStringCellValue();

		return data;
	}
}
