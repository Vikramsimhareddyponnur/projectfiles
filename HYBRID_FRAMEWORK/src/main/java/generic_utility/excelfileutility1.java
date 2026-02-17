package generic_utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.hssf.usermodel.HSSFWorkbookFactory;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excelfileutility1 {
	public double treadnumeric(String sheet,int rownum,int cellnum) throws Throwable {
		FileInputStream f=new FileInputStream(iconstantutility.excelx);
		Workbook w= HSSFWorkbookFactory.create(f);
		double date = w.getSheet(sheet).getRow(rownum).getCell(cellnum).getNumericCellValue();
		return date;
		
	}

}
