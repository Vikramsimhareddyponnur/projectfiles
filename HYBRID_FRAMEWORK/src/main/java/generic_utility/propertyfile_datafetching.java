package generic_utility;



import java.io.FileInputStream;
import java.util.Properties;

public class propertyfile_datafetching {

	//public static void main(String[] args) throws Throwable {
	public String readdatafromproperty(String un) throws Throwable {
		
		FileInputStream f=new FileInputStream(iconstantutility.propertypath);
		Properties p=new Properties();
		p.load(f);
		String v = p.getProperty(un);
		//System.out.println(v);
		return v;

	}

}
