package com.NSE.commons;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelGenerator {

	private ExcelGenerator() {
	}

	public static void main(String[] args) {
		String filePath = "src/test/resources/Excel/LiverpoolTestData.xlsx";
		generateExcel(filePath);
		System.out.println("Excel file created at: " + filePath);
	}

	public static void generateExcel(String filePath) {
		XSSFWorkbook workbook = new XSSFWorkbook();

		CellStyle headerStyle = createHeaderStyle(workbook);

		createTestDataSheet(workbook, headerStyle);
		createMasterDataSheet(workbook, headerStyle);

		try (FileOutputStream fos = new FileOutputStream(filePath)) {
			workbook.write(fos);
		} catch (IOException e) {
			throw new RuntimeException("Failed to create Excel file at: " + filePath, e);
		} finally {
			try {
				workbook.close();
			} catch (IOException e) {
				// ignore
			}
		}
	}

	private static void createTestDataSheet(XSSFWorkbook workbook, CellStyle headerStyle) {
		XSSFSheet sheet = workbook.createSheet("TestData");

		String[] headers = { "TestCaseName", "SearchWord", "UrlFragment", "CreditCard", "PromoCode",
				"ProductQuantity", "Language", "Existing_UserName", "Existing_Password", "Execute" };

		Row headerRow = sheet.createRow(0);
		for (int i = 0; i < headers.length; i++) {
			org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(i);
			cell.setCellValue(headers[i]);
			cell.setCellStyle(headerStyle);
		}

		Object[][] testData = {
				{ "TC_01_Search_Product", "iPhone", "iphone", "", "", "", "es", "", "", "Yes" },
				{ "TC_02_Search_Laptop", "laptop", "laptop", "", "", "", "es", "", "", "Yes" },
				{ "TC_03_Search_Invalid", "xyznotfoundproduct", "s=", "", "", "", "es", "", "", "Yes" },
				{ "TC_04_Navigation_Menu", "", "", "", "", "", "es", "", "", "Yes" },
				{ "TC_05_Logo_Visible", "", "", "", "", "", "es", "", "", "Yes" },
		};

		for (int i = 0; i < testData.length; i++) {
			Row row = sheet.createRow(i + 1);
			for (int j = 0; j < testData[i].length; j++) {
				row.createCell(j).setCellValue((String) testData[i][j]);
			}
		}

		for (int i = 0; i < headers.length; i++) {
			sheet.autoSizeColumn(i);
		}
	}

	private static void createMasterDataSheet(XSSFWorkbook workbook, CellStyle headerStyle) {
		XSSFSheet sheet = workbook.createSheet("MasterData");

		String[] headers = { "Environment", "URL", "Browser", "Timeout", "Headless" };

		Row headerRow = sheet.createRow(0);
		for (int i = 0; i < headers.length; i++) {
			org.apache.poi.ss.usermodel.Cell cell = headerRow.createCell(i);
			cell.setCellValue(headers[i]);
			cell.setCellStyle(headerStyle);
		}

		Object[][] masterData = {
				{ "QA", "https://www.liverpool.com.mx/tienda/home", "chrome", "30000", "false" },
				{ "PROD", "https://www.liverpool.com.mx/tienda/home", "chrome", "30000", "true" },
		};

		for (int i = 0; i < masterData.length; i++) {
			Row row = sheet.createRow(i + 1);
			for (int j = 0; j < masterData[i].length; j++) {
				row.createCell(j).setCellValue((String) masterData[i][j]);
			}
		}

		for (int i = 0; i < headers.length; i++) {
			sheet.autoSizeColumn(i);
		}
	}

	private static CellStyle createHeaderStyle(XSSFWorkbook workbook) {
		CellStyle style = workbook.createCellStyle();
		Font font = workbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.WHITE.getIndex());
		style.setFont(font);
		style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		return style;
	}
}
