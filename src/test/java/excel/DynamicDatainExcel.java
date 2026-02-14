package excel;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DynamicDatainExcel {

	public static void main(String[] args) throws IOException {
		
		FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\ExcelData\\DynamicData.xlsx");

		XSSFWorkbook workBook=new XSSFWorkbook();
		
		XSSFSheet sheet=workBook.createSheet("DynamicSheet");
		
		//system.out.println(sheet);
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter no of rows");//count will start from 0
		
	int noOfRows=sc.nextInt();
	
	System.out.println("enter no of cells");
	
	int noOfCells=sc.nextInt(); // shd be integer value
	
	for(int r=0;r<=noOfRows;r++) {
		
		 XSSFRow row =	sheet.createRow(r);
		
		for(int c=0;c<=noOfCells;c++) {
			
			XSSFCell  cell=	row.createCell(c);
			
			cell.setCellValue(sc.next());  // using common method next() can store any data 
			
		}
	} 
	
	workBook.write(file); //attaching workbook to file
	
workBook.close();

		file.close();
		
		System.out.println("dynamicDataFile");
		
		
		
	}

}
