package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel_reader {

	public static Object[][] get_excel_data(String filepath,String  sheet_name) throws IOException {
		
		 FileInputStream   file = 	new FileInputStream(filepath);
		 XSSFWorkbook wb = new XSSFWorkbook(file);
		
		 XSSFSheet sheet = wb.getSheet(sheet_name);
		
		 //num of rows
		 int rows = sheet.getPhysicalNumberOfRows();
		 //num of cols
		 int cols = sheet.getRow(0).getPhysicalNumberOfCells();
		
		 Object[][] data = new Object[rows - 1][cols];
		
		 //sheet.getRow(0).getCell(0).getStringCellValue();
		 for(int i = 1 ; i < rows ; i ++) {
			 for(int j = 0 ; j < cols ; j++) {
				CellType cell_type = sheet.getRow(i).getCell(j).getCellType();
				switch (cell_type) {
				case STRING:
				data[i-1][j] = sheet.getRow(i).getCell(j).getStringCellValue();
					System.out.println(sheet.getRow(i).getCell(j).getStringCellValue());
					break;
				case NUMERIC:
					data[i-1][j] =  String.valueOf((int)sheet.getRow(i).getCell(j).getNumericCellValue());
					System.out.println(sheet.getRow(i).getCell(j).getNumericCellValue());
					break;
				case BOOLEAN:
					data[i-1][j] = String.valueOf((boolean)sheet.getRow(i).getCell(j).getBooleanCellValue());
					System.out.println(sheet.getRow(i).getCell(j).getBooleanCellValue());
					break;
				default:
					data[i-1][j] = " ";
					System.out.println(" ");
				}
				
			 }
		 }
		 return data;
	}
	
	
}
