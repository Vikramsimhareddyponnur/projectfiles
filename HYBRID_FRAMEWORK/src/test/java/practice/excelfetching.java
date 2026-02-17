package practice;

import generic_utility.excelfileutility;

public class excelfetching {

	public static void main(String[] args) throws Throwable {
		excelfileutility eutil=new excelfileutility();
		String data = eutil.readdatafromexcel("Sheet1", 0, 0);
		System.out.println(data);
		
	}

}
