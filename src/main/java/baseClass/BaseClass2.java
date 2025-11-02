//package baseClass;
//
//import java.time.Duration;
//import java.util.Properties;
//
//import org.apache.logging.log4j.Logger;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.edge.EdgeDriver;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.Parameters;
//
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//public class BaseClass2 {
//
//	
//	public static WebDriver driver;
//	public static Properties prop;
//	public static Logger logger;
//	
//	@BeforeClass(groups="smoke")
//	@Parameters({"browser","url"})
//	public void setup(String br, String url) {
//	if(driver==null) {
//		switch (br.toLowerCase()) {
//		case"chrome":WebDriverManager.chromedriver().setup();
//		             ChromeOptions opt=new ChromeOptions();
//		             opt.addArguments("--start-maximized");
//		             opt.addArguments("--disable-notification");
//		             driver=new ChromeDriver(opt); break;
//		case "edge": WebDriverManager.edgedriver().setup();
//		            driver= new EdgeDriver(); break;
//		default:System.out.println("invalid Browser"+br);return;
//		
//		}
//		
//		driver.get(url);
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		driver.manage().window().maximize();
//		driver.manage().deleteAllCookies();
//		
//	}
//	
//}
//}