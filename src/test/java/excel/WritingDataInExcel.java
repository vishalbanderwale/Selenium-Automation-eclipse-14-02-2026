package excel;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingDataInExcel {

	public static void main(String[] args) throws IOException {
		
		// writing Static (fixed) data into excel
		
		//creates a new file if file doesnot exist - create a excel file
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelData\\WriteData.xlsx");

		//creating new worbook
		//first in workbook we write data than link workbook with file at last
		XSSFWorkbook workBook=new XSSFWorkbook();
		
		XSSFSheet sheet=workBook.createSheet("Sheet2");
		
		XSSFRow row1=	sheet.createRow(0);
		row1.createCell(0).setCellValue("java");
		row1.createCell(1).setCellValue(100);
		row1.createCell(2).setCellValue("hi");
		
		XSSFRow row2=	sheet.createRow(1);
		row2.createCell(0).setCellValue("sql");
		row2.createCell(1).setCellValue(100);
		row2.createCell(2).setCellValue("hi");
		
		XSSFRow row3=	sheet.createRow(2);
		row3.createCell(0).setCellValue("pyton");
		row3.createCell(1).setCellValue(100);
		row3.createCell(2).setCellValue("hi");
		
	workBook.write(file);
	workBook.close();
	
		file.close();
		
		System.out.print("file is created");
		
	}

}
