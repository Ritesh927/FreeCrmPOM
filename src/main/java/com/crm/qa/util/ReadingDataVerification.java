package com.crm.qa.util;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadingDataVerification {

	public static String TESTDATA_SHEET_PATH = "./src/test/resources/testdata/FreeCRMTestData.xlsx";
	static Workbook book;
	static Sheet sheet;

	public static void main(String[] args) {

		Object[][] data = getTestData("contacts");
		for (Object[] dt : data) {
			for (Object s : dt) {
				System.out.println(s);
			}
		}
	}

	// Reading excel files
	public static Object[][] getTestData(String sheetName) {
		FileInputStream file = null;
		try {
			file = new FileInputStream(TESTDATA_SHEET_PATH);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		try {
			book = WorkbookFactory.create(file);
		} catch (EncryptedDocumentException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

		sheet = book.getSheet(sheetName);

		int totalRows = sheet.getLastRowNum();
		int totalCols = sheet.getRow(0).getLastCellNum();

		Object[][] data = new Object[totalRows][totalCols];

		for (int i = 0; i < totalRows; i++) {
			for (int j = 0; j < totalCols; j++) {
				data[i][j] = sheet.getRow(i + 1).getCell(j).toString();
			}
		}

		return data;
	}
}
