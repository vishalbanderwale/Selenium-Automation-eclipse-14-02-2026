package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingExcelData {

	public static void main(String[] args) throws IOException {
		
		//system.out.println(sheet);
		
		//system.out.println(sheet);
		
		//Excel->workbook->sheet->rows->cells
		
		//Reading data from Excel
		
		//C:\Users\Vishal Singh\OneDrive\Desktop\Maven Project\seleniumwebdriver\ExcelData
	
//FileInputStream file=new FileInputStream("C:\\Users\\Vishal Singh\\OneDrive\\Desktop\\Maven Project\\seleniumwebdriver\\ExcelData\\Data1.xlsx");		

		
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\ExcelData\\Data1.xlsx");


		
		XSSFWorkbook workBook=new XSSFWorkbook(file);
		
		XSSFSheet  sheet=workBook.getSheet("Sheet1");
		
		int  totalRows=sheet.getLastRowNum();
		
	int noOfCells=	sheet.getRow(0).getLastCellNum(); // no of cells in one row
		
		// total no of cells = no of rows * no of cells in each row

	
	//reading the cells(data)
	
	for(int r=0;r<=totalRows;r++) {
		
		sheet.getRow(r);
		for(int c=0;c<noOfCells;c++) {
			
			XSSFCell x=	sheet.getRow(r).getCell(c);
			System.out.print(x.toString()+"\t");
			
		}
		
		System.out.println();
	}
	
	workBook.close();
	file.close();
	
	

	}

}
