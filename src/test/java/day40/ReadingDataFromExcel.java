package day40;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

//Excel-->workbook-->sheet--->rows--->cells
public class ReadingDataFromExcel {

	public static void main(String[] args) throws IOException 
	
	{
		//Locate Excel File
		
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\testdata.xlsx");
		
		//open workbook
		XSSFWorkbook workbook=new XSSFWorkbook(file);
		
		//open sheet 1
		
		XSSFSheet sheet=workbook.getSheet("LoginData");  //XSSFSheet sheet=workbook.getSheetAt(0); //alternative method
		
		//get last row in the sheet
		int totalrows=sheet.getLastRowNum();
		 // Get number of cells (columns) in a row
        int totalcells = sheet.getRow(0).getLastCellNum(); // returns actual count
		
		System.out.println("Total number of rows:"+totalrows);
		System.out.println("Total number of cells:"+totalcells);
		
		for(int r=0; r<=totalrows; r++) 
		{
			XSSFRow currentrow=sheet.getRow(r);
			
			for(int c=0; c<totalcells; c++) 
			{
				XSSFCell cell=currentrow.getCell(c);
				System.out.print(cell.toString()+"\t");
			}
			System.out.println();
		}
		
		workbook.close();
		file.close();

	}

}
