package pages;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

		public static Object[][] getData(String filePath, String sheetName) {

	        Object[][] data = null;

	        try {
	            FileInputStream fis = new FileInputStream(filePath);
	          
	            Workbook workbook = new XSSFWorkbook(fis);
	            Sheet sheet = workbook.getSheet(sheetName);
	            DataFormatter formatter = new DataFormatter();
	            
	            int colCount = sheet.getRow(0).getPhysicalNumberOfCells();

	           int rowCount = sheet.getPhysicalNumberOfRows();
	           System.out.println(rowCount);
	           data = new Object[rowCount - 1][colCount];

	           for (int i = 1; i < rowCount; i++) {
	               for (int j = 0; j < colCount; j++) {
	            	   data[i - 1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));          
	               }
	             }
	           
	            workbook.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        return data;
	    }
	}
	 
