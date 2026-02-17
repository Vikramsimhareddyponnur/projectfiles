package practice;

import generic_utility.propertyfile_datafetching;

public class fetching_propertiesdata {

	public static void main(String[] args) throws Throwable {
		// TODO Auto-generated method stub
		propertyfile_datafetching p=new propertyfile_datafetching();
		String s = p.readdatafromproperty("un");
		System.out.println(s);

	}

}
