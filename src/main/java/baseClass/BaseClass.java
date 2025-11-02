package baseClass;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	
	public static WebDriver driver;
	public static Logger logger;
	public static Properties prop;
	
	@BeforeClass (groups= {"smoke", "sanity"})
	public void setup() {
		logger=LogManager.getLogger(this.getClass());
		if(driver==null) {
			try {
				prop=new Properties();
				FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\main\\resources\\configProp\\config.Properties");
				prop.load(fis);
			}catch (IOException e) {
				e.printStackTrace();
			}
			String browser =prop.getProperty("browser");
		
		if(browser.equalsIgnoreCase("chrome")) {
			System.setProperty("webdriver.chrome.driver", System.getProperty("//ZZZNovember1//chromedriver.exe"));
			ChromeOptions opt=new ChromeOptions();
			opt.addArguments("--incognito");
			opt.addArguments("--disable-notification");
			opt.addArguments("--start-maximized");
			driver=new ChromeDriver();
		}else if(browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			EdgeOptions opt=new EdgeOptions();
			opt.addArguments("--headless");
			driver=new EdgeDriver(opt);
		}else {
			throw new RuntimeException("invalidBrowser"+browser);
		}
		
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		
		
		}
	}
	
	
	@AfterClass
	public void tearDown() {

		if(driver !=null) {
			driver.quit();
		}
	}
	
	
	@DataProvider (name="dp", indices= {0,3,4,5,6})
	public Object [][] loginData(){
		
		Object data[][]= {
				{"user", "pass"},
				{"user", "pass"},
				{"user", "pass"},
				{"user", "pass"},
				{"user", "pass"},
				{"user", "pass"},
				{"user", "pass"},
				{"user", "pass"},
		};
		return data;
	}
	
	
	public String captureScreen(String ss) throws IOException{
		String time=new SimpleDateFormat("dd.MM.yyyy.hh.mm.ss").format(new Date());
		TakesScreenshot ts=(TakesScreenshot)driver;
		File src= ts.getScreenshotAs(OutputType.FILE);
		
		String fileDrop=System.getProperty("user.dir")+"\\screenshots\\"+ss+Math.random()+time+".png";
		File trg=new File(fileDrop);
		
		FileUtils.copyFile(src, trg);
		
		return fileDrop;
	}
	
}
