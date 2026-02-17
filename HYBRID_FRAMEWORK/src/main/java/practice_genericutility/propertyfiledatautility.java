package practice_genericutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class propertyfiledatautility {
	public String readdatapropertyfiles(String browser) throws Throwable {
	FileInputStream f=new FileInputStream(iconstantutility.notepad);
	Properties p=new  Properties();
	p.load(f);
	String r = p.getProperty(browser);
	return r;

}
}
