package navigation;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateToUrl {
	public static void main(String[] args) throws InterruptedException, MalformedURLException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//Navigating to Amazon
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
		URL url1=new URL("https://www.flipkart.com");
		driver.navigate().to(url1);
		Thread.sleep(2000);
		
		//Navigato to ubereats
		
		URL url2= new URL("https://www.uber.com/in/en/ride/?ad_id=729031234271&adg_id=171273071999&campaign_id=22026036175&cre=729031234271&dev=c&dev_m=&fi_id=&gad_campaignid=22026036175&gad_source=1&gbraid=0AAAAADiA3jqx-jHMBS9O4-_aw7VxArLC2&gclid=Cj0KCQiA5I_NBhDVARIsAOrqIsbYp-d-0KTX75yHNVA0Lp_Lt3hUKNjT6Ab9rXrqa85hbLnviXrmWeMaAi8aEALw_wcB&gclsrc=aw.ds&kw=uber&kwid=kwd-12633382&match=b&net=g&placement=&tar=&utm_campaign=CM2538763-search-google-brand_77_-99_IN-National_r_web_acq_cpc_en_T1_Generic_BM_Southern_uber_kwd-12633382_729031234271_171273071999_b_c&utm_source=AdWords_Brand");
		driver.navigate().to(url2);
	}
}
