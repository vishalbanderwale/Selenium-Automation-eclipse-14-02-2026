package datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utility {
	
	//excel-workbook-sheet-row-cell
	
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet s;
	public static XSSFRow r;
	public static XSSFCell c;
	public static CellStyle style;
	
	


	public static int  getRowCount(String xfile,String xsheet) throws IOException  {
		
		
		
		fi=new FileInputStream(xfile);
		wb=new XSSFWorkbook(fi);
	    s =wb.getSheet(xsheet);
      int noOfRowCount=s.getLastRowNum();

      wb.close();
       fi.close();

     return noOfRowCount;
	
	}
	
	public static int getCellCount(String xfile,String sheet,int rowno) throws IOException {
		
		fi=new FileInputStream(xfile);
		wb=new XSSFWorkbook(fi);
		s=wb.getSheet(sheet);
		r=s.getRow(rowno);
		int noOfCellCount=r.getLastCellNum();
		
		wb.close();
		fi.close();
		
		return noOfCellCount;
			
	}
	
	public static String getCellData(String xfile,String sheet,int rowno,int cellno) throws IOException {
		fi=new FileInputStream(xfile);
		wb=new XSSFWorkbook(fi);
		s=wb.getSheet(sheet);
		r=s.getRow(rowno);
		c=r.getCell(cellno);
		
		String data;
		
		try {
			
		//	data=c.toString(); - option-1
			
			//option-2 
			
			DataFormatter d=new DataFormatter();
			data = d.formatCellValue(c);
			
		}catch(Exception e) {
			
			data="";
			
		}
		
		wb.close();
		fi.close();
		
		return data;
	
		
	}
	
	public static String setCellData(String xfile,String sheet,int rowno,int cellno,String data) throws IOException {
		
		// In same excel sheet we are reading and writing (updating the data result-pass,fail)
		
		fi=new FileInputStream(xfile);
		wb=new XSSFWorkbook(fi);
		s=wb.getSheet(sheet);
	r=s.getRow(rowno);
	
	c=r.createCell(cellno);
	c.setCellValue(data);
	fo=new FileOutputStream(xfile);
	
	wb.write(fo);
	wb.close();
	fo.close();
	fi.close();
	return sheet;
	
		
	}
	
	public static void fillGreenColor(String xfile,String sheet,int rowno,int cellno) throws IOException {
		
		fi=new FileInputStream(xfile);
		wb=new XSSFWorkbook(fi);
		s=wb.getSheet(sheet);
		r=s.getRow(rowno);
		c=r.getCell(cellno);
		
		style=wb.createCellStyle();
		style.setFillForegroundColor(IndexedColors.BLUE.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		c.setCellStyle(style);
		fo=new FileOutputStream(xfile);
		
		wb.write(fo);
		
		wb.close();
		fo.close();
		fi.close();
		
	}
	
	public static void fillRedColor(String xfile,String sheet,int rowno,int cellno) throws IOException {
		fi=new FileInputStream(xfile);
		wb=new XSSFWorkbook(fi);
		s=wb.getSheet(sheet);
		r=s.getRow(rowno);
		c=r.getCell(cellno);
		
	style=wb.createCellStyle();
	
	style.setFillForegroundColor(IndexedColors.RED.getIndex());
	style.setFillPattern(FillPatternType.THIN_HORZ_BANDS);
	
	c.setCellStyle(style);
	fo=new FileOutputStream(xfile);
	
	wb.write(fo);
	
	wb.close();
	fo.close();
	fi.close();
		
	}
	
	
}
