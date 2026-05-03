package day40;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadingDataFromAllSheetsInExcelFile {

	public static void main(String[] args) throws IOException
	
	{
				//Locate Excel File
		
				FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\testdata\\testdata.xlsx");
				
				//open workbook
				XSSFWorkbook workbook=new XSSFWorkbook(file);
				
				//loop through all sheets
				for(int i=0; i<workbook.getNumberOfSheets(); i++) 
				{
					XSSFSheet sheet=workbook.getSheetAt(i);
					System.out.println("\nSheet Name:"+sheet.getSheetName());
					System.out.println("-----------------");
				
				
				//Loop through all rows
				for(Row row:sheet) 
				{
					for(Cell cell: row) 
					{
						System.out.print(cell.toString() +"\t");
						
					}
					System.out.println();
				}
				
				 // 5️⃣ Close workbook
		        workbook.close();
		        file.close();

	}

}
	}
