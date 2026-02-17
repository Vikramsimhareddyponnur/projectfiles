package generic_utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class vtigerfetching {
	public String readdataproferty1(String url ) throws Throwable {
		FileInputStream f=new FileInputStream(".\\src\\main\\resources\\generic.properties");
		
		Properties p=new Properties();
		p.load(f);
		String o = p.getProperty(url);
		return o;
	}
	public String readnotepad(String un,String pwd) throws Throwable {
		FileInputStream fr=new FileInputStream(".\\\\src\\\\main\\\\resources\\\\generic.properties");
		Properties r=new Properties();
		r.load(fr);
		String d = r.getProperty(un, pwd);
		return d;
		
	}
		public String readdadaexcel(String sheetname,int rownum,int cellnum) throws Throwable, Throwable {
	FileInputStream fo=new FileInputStream("D:\\TEST CASES\\HYBRID_FRAMEWORK\\src\\main\\resources\\po.xml.xlsx");
		
		Workbook w=WorkbookFactory.create(fo);
		
		String t = w.getSheet(sheetname).getRow(rownum).getCell(cellnum).getStringCellValue();
		
		return t;
		
	
		}
}



