package generic_utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excelfileutility {

	
		public String readdatafromexcel(String sheetname,int rownum,int cellnum) throws Throwable {
			FileInputStream f=new FileInputStream(iconstantutility.excelx);
			Workbook w=WorkbookFactory.create(f);
			String d = w.getSheet("sheet1").getRow(rownum).getCell(cellnum).getStringCellValue();
			return d;
			
	}

}
