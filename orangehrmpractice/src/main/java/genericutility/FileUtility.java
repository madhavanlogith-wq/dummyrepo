package genericutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	 Properties prop = new Properties();
	public void loadPropertiesFile(String filePath) throws IOException {
		FileInputStream fis = new FileInputStream(filePath);		
		prop.load(fis);
	}
	public String readValueFromPropertiesFile(String key,String filePath) throws IOException {
		loadPropertiesFile(filePath);
		return prop.getProperty(key);
	}
	public void writeDataFromPropertiesFile(String key , String value, String filePath) throws IOException {
		loadPropertiesFile(filePath);
		prop.setProperty(key, value);
		FileOutputStream fos = new FileOutputStream(filePath);
		prop.store(fos, "data updated");
	}
	
}
