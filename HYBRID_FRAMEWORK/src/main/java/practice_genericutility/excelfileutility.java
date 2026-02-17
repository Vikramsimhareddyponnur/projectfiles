package practice_genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class excelfileutility {
	public String readdataexcelfile(String sheetn,int rownum,int cellnum) throws Throwable {
		FileInputStream f=new FileInputStream(iconstantutility.exccel);
		Workbook w=WorkbookFactory.create(f);
		String i = w.getSheet(sheetn).getRow(rownum).getCell(cellnum).getStringCellValue();
		return i;
	}

}
