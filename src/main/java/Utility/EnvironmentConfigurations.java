package Utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class EnvironmentConfigurations {
	// to load the property file
private static Properties prop= new Properties();
		static {
						
			FileInputStream fis=null;
			        try {
			        	File f = new File(System.getProperty("user.dir")+"\\src\\main\\resource\\PropertyFile\\Environment.properties");
			            
			        	//If File is found Load else throw error message
			        	if(f.exists()) {
			        		fis=new FileInputStream(f);
			        		prop.load(fis);
			        	}
			        	else {
			        		System.out.println("File Not Found");
			        	}
			            
			        } catch (IOException e) {
			            e.getMessage();
			
			        }

		}
		
		//to fetch the values
		
		public static String getProperty(String key) {
	    	String value=null;
	    	try {
	    		value=prop.getProperty(key);
				if(CommonPage.isStringNullOrEmpty(value)){
					System.out.println("Property:" + key + ", is null or empty");
					System.exit(0);
				}
	    	}
	    	catch (Exception e) {
	            e.getMessage();
	        }
	        return value;
	    }
}
