package com.chemia.analytical.utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;

public class ExcelUtils {

	
	public void writeToExcel(String filePath, String sheetName, int rowNumber, int columnNumber, String Data) throws IOException
	 {
		
		FileInputStream fileInput = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
		XSSFSheet sheet = workbook.getSheet(sheetName);
		
		if(sheet==null) {
			System.out.println("Sheet" + sheetName + " does not exist. Creating new Sheet.");
			sheet = workbook.createSheet(sheetName);	
		}

		Row row = sheet.getRow(rowNumber);
		if (row == null) {
			System.out.println("Row " + rowNumber + " does not exist. Creating new row.");
			row = sheet.createRow(rowNumber);
		}

		Cell cell = row.getCell(columnNumber);
		if (cell == null) {
			System.out.println("Cell " + columnNumber + " in row " + rowNumber + " does not exist. Creating new cell.");
			cell = row.createCell(columnNumber);
		}

		cell.setCellValue(Data);
		FileOutputStream fileout = new FileOutputStream(filePath);
		workbook.write(fileout);
		fileout.close();
		workbook.close();

	}

	public String getCellDataFromExcel(String filePath, String sheetName, int rowNumber, int columnNumber) {

		String data = null;
		try {
			FileInputStream fileInput = new FileInputStream(filePath);
			XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
			Cell cell = workbook.getSheet(sheetName).getRow(rowNumber).getCell(columnNumber);
			if (cell.getCellType() == CellType.STRING)
				data = cell.getStringCellValue();
			else if (cell.getCellType() == CellType.NUMERIC)
				data = String.valueOf(cell.getNumericCellValue());
			workbook.close();
			return data;

		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Excel file not found");
			return null;
		}
	}

	public String[][] getData(String filePath, String sheetName) throws IOException {

		FileInputStream fileInput = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
		XSSFSheet sheet = workbook.getSheet(sheetName);

		int totalRows = sheet.getLastRowNum();
		int totalCell = sheet.getRow(0).getLastCellNum();

		String[][] tableData = new String[totalRows][totalCell];
		int k=0, l;
		for (int i = 1; i <= totalRows; i++) {
			l=0;
			for (int j = 0; j < totalCell; j++) {
				String data = getCellDataFromExcel(filePath,sheetName,i,j);
				tableData[k][l]=data;
				l++;
			}
			k++;	
		}
		workbook.close();
		return tableData;

	}
	/*
	public  Map<String, Object> prepareRowData(String filePath, String sheetName,int rowIndex) throws IOException{
		
		FileInputStream fileInput = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
		XSSFSheet sheet = workbook.getSheet(sheetName);
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) {
            System.out.println("Header row is missing in the sheet.");
        }

        // Create a map for headers and their respective values
        Map<String, Object> rowDataMap = new HashMap<>();

        // Extract header values
        String[] headers = new String[headerRow.getLastCellNum()];
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            Cell headerCell = headerRow.getCell(i);
            headers[i] = headerCell.getStringCellValue();
        }

        // Retrieve the specified row
        Row dataRow = sheet.getRow(rowIndex);

        // Map the row data to the headers
        for (int i = 0; i < headers.length; i++) {
            Cell cell = dataRow.getCell(i);
            Object value = getCellValue(cell);
            rowDataMap.put(headers[i], value);
        }
        workbook.close();
		return rowDataMap;
	}
	
	
	private Object getCellValue(Cell cell) {
		if (cell == null) {
            return null; // Return null if the cell itself is null
        }
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue().isEmpty() ? null : cell.getStringCellValue();
            case NUMERIC:
        		String data1 = String.valueOf(cell.getNumericCellValue());
        		return data1.subSequence(0, data1.length()-2);
            case BOOLEAN:
                return cell.getBooleanCellValue();
            case FORMULA:
                return cell.getCellFormula(); // or cell.getStringCellValue() if you want the evaluated result
            default:
                return null; // Default case for unknown cell types
        }
    }
	*/
	
	public  Map<String, Object> prepareRowData(String filePath, String sheetName,int rowIndex) throws IOException{
		
		FileInputStream fileInput = new FileInputStream(filePath);
		XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
		XSSFSheet sheet = workbook.getSheet(sheetName);
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) {
            System.out.println("Header row is missing in the sheet.");
        }

        // Create a map for headers and their respective values
        Map<String, Object> rowDataMap = new HashMap<>();

        // Extract header values
        String[] headers = new String[headerRow.getLastCellNum()];
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            Cell headerCell = headerRow.getCell(i);
            headers[i] = headerCell.getStringCellValue();
        }

        // Retrieve the specified row
        Row dataRow = sheet.getRow(rowIndex);

        // Map the row data to the headers
        for (int i = 0; i < headers.length; i++) {
            Cell cell = dataRow.getCell(i);
            FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
            CellValue cellValue = evaluator.evaluate(cell);
            Object value = getCellValue(cellValue);
            rowDataMap.put(headers[i], value);
        }
        workbook.close();
		return rowDataMap;
	}
	
	private Object getCellValue(CellValue cell) {
		if (cell == null) {
            return null; // Return null if the cell itself is null
        }
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringValue().isEmpty() ? null : cell.getStringValue();
            case NUMERIC:
        		String data1 = String.valueOf(cell.getNumberValue());
        		return data1.subSequence(0, data1.length()-2);
            case BOOLEAN:
                return cell.getBooleanValue();
            default:
                return null; // Default case for unknown cell types
        }
    }
	
	public  Map<String, String> prepareRowData2(String filePath, String sheetName,int rowIndex,int cellIndex){
		try {
			FileInputStream fileInput = new FileInputStream(filePath);
			XSSFWorkbook workbook = new XSSFWorkbook(fileInput);
			XSSFSheet sheet = workbook.getSheet(sheetName); 
			Row row = sheet.getRow(rowIndex); 
			Cell cell = row.getCell(cellIndex); 
			String cellContent = cell.getStringCellValue();
			Map<String, String> keyValueMap = parseCellContent(cellContent);
			keyValueMap.forEach((key, value) -> System.out.println(key + " = " + value));
	        workbook.close();
	        return keyValueMap;
		}catch(Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	private static Map<String, String> parseCellContent(String cellContent) {
		Map<String, String> map = new HashMap<>();
		String[] pairs = cellContent.split("[,\n]");
		for (String pair : pairs) {
        String[] keyValue = pair.split("=");
	        if (keyValue.length == 2) {
	            map.put(keyValue[0].trim(), keyValue[1].trim());
	        }
		}
		return map;
	}


}
