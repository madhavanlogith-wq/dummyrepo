package genericutility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesFile {
	FileInputStream fis;
	public void configure() throws IOException {
		 fis = new FileInputStream(".src/test/resources/OrangeHrmCommonData/commomdata.properties");
		 Properties prop = new Properties();
		 prop.load(fis);
	}
}

//.src/test/resources/OrangeHrmCommonData/commomdata.properties