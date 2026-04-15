package GenerocUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	FileInputStream fis;
	Properties prop;
	FileOutputStream fos;
	//Read
	public String getPropertyKeyValue(String key) throws IOException {
		fis = new FileInputStream("D:\\SELENIUM\\SeleniumUiFrameWorkOrangeHrm\\src\\test\\resources\\OrangeHrmCommonData\\commomdata.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String value = prop.getProperty(key);
		return value;
	}
	//Write
	public void setPropertyPair(String key , String value) throws IOException {
		prop=new Properties();
		prop.setProperty(key, value);
		fos=new FileOutputStream("D:\\SELENIUM\\SeleniumUiFrameWorkOrangeHrm\\src\\test\\resources\\OrangeHrmCommonData\\commomdata.properties");
		prop.store(fos, "updated Common data ");
		fos.close();
	}
}
