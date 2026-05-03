package day40;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WritingRandomDataInExcel {

	public static void main(String[] args) throws IOException 
	
	{
				//Locate Excel File
		
				FileOutputStream file=new FileOutputStream(System.getProperty("user.dir")+"\\testdata\\myfile_random.xlsx");
				
				//create workbook
				XSSFWorkbook workbook=new XSSFWorkbook();
				
				//Create Sheet
				XSSFSheet sheet=workbook.createSheet("Random");
				
				XSSFRow row=sheet.createRow(3);
				XSSFCell cell=row.createCell(4);
				
				cell.setCellValue("Welcome");
				
				workbook.write(file);
				workbook.close();
				file.close();
				
				System.out.println("Value entered");

	}

}
