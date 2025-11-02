package tests;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.function.Function;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import baseClass.BaseClass;
import pageObject.HomePage;
import utils.RetryAnalyzer;

public class HomeTest extends BaseClass{

	
	@Test (priority=1, groups= {"smoke", "reg"}, description="login", timeOut=2000, enabled=false, retryAnalyzer=RetryAnalyzer.class, invocationCount=3, dataProvider="dp")
	public void t1(String name, String pass) {

		HomePage hp=new HomePage();
		hp.login(name, pass);
		
		Assert.assertTrue(hp.isEnable());
		SoftAssert sa=new SoftAssert();
		sa.assertEquals(hp.isEmpty(), true);
		sa.assertEquals(hp.verifyTitle(), true);
		sa.assertAll();
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		System.out.println(links.size());
		
		for(int i=0; i<links.size(); i++) {
			String txt=links.get(i).getText();
			String href=links.get(i).getAttribute("href");
			
			System.out.println(href+" "+txt);
		links.get(i).click();	
		
		//specific click
		if(txt.contains("electronics")) {
			links.get(i).click();
		}else if(txt.startsWith("in")|| !txt.isEmpty() || txt.length()==7) {
			links.get(i).click();
		}
		}
		
		
		//click one by one
		for(int i=0; i<links.size(); i=i+2) {
			links.get(i).click();
			
		}	
	}
	
	@Test (dependsOnMethods="t1", dependsOnGroups="smoke")
	public void t2() {
		
		List<WebElement> links =driver.findElements(By.tagName("a"));
		
		for(int i=0; i<links.size(); i++) {
			String txt=links.get(i).getText();
			
			if(links.get(i).isDisplayed()) {
				System.out.println(txt);
			}else {
				System.out.println("not displaye:"+txt);
			}
			
			if(links.get(i).isEnabled()) {
				System.out.println(txt);
			}else {
				System.out.println("disabled:"+txt);
			}
			
			if(!links.get(i).isSelected()) {
				System.out.println("not selected:"+txt);
			}else {
				System.out.println(txt);
			}
		}
		
	}
	
	@Test
	public void t4() {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		for(int i=0; i<links.size(); i++) {
			String txt=links.get(i).getText();
			for(int j=i+1; i<links.size(); i++) {
				String txt2=links.get(i).getText();
				
				if(txt.equals(txt2)) {
					System.out.println("duplicate:"+txt);
				}else {
					System.out.println("unique:"+txt);
				}
			}
		}
	}
	
	@Test
	public void t5() throws IOException {
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		for(int i=0; i<links.size(); i++) {
			String href=links.get(i).getAttribute("href");
			
			if(href.isEmpty() || href==null) {
				System.out.println("link value:"+href);
			}
			
			URL linkUrl=new URL(href);
			
				HttpURLConnection conn=(HttpURLConnection) linkUrl.openConnection();
			conn.connect();
			conn.setReadTimeout(3000);
			conn.setConnectTimeout(3000);
			
			if(conn.getResponseCode()>400) {
				System.out.println("broken link:"+href+"with response msg:"+conn.getResponseMessage()+" with response code:"+conn.getResponseCode());
			}else {
				System.out.println("valid link:"+href);
			}
			
			
		}
	}
	
	@Test
	public void t7() {
		
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(20));
		Wait<WebDriver> wait=new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(10)).pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
		
		WebElement el1=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(null)));
				WebElement el2=mywait.until(ExpectedConditions.elementToBeClickable(By.name(null)));
				WebElement el3=mywait.until(new Function<WebDriver, WebElement>(){
					public WebElement apply(WebDriver driver) {
						return driver.findElement(By.xpath(null));
					}
				});
				WebElement el4=driver.findElement(By.xpath(null));
	try {			
				Actions act=new Actions(driver);
				act.moveToElement(el1).moveToElement(el2).click().perform();
				act.dragAndDrop(el1, el4).perform();
				act.clickAndHold(el1).moveToElement(el2).release().perform();
				act.sendKeys(Keys.END).perform();
				act.moveToElement(el1).keyDown(Keys.SHIFT).click().moveToElement(el2).click().moveToElement(el4).keyUp(Keys.SHIFT).perform();
				act.contextClick(el1).perform();
				act.doubleClick(el2).perform();
			
				Alert a=wait.until(ExpectedConditions.alertIsPresent());
				String msg=a.getText();
				if(msg.contains("saa") || msg.length()==4||msg.endsWith("ss")) {
					a.sendKeys("ok");
					a.accept();
				}else {
					a.dismiss();
				}
	}catch (StaleElementReferenceException e) {
		e.printStackTrace();
	}
	}
	
	
	@Test
	public void t8() {
		WebElement frm=driver.findElement(By.xpath(null));
		driver.switchTo().frame(frm);
		driver.switchTo().frame(2);
		driver.switchTo().frame("text");
		
		driver.switchTo().parentFrame();
		driver.switchTo().defaultContent();
		
		String tab1=driver.getWindowHandle();
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("kn.in");
		
		String tab2=driver.getWindowHandle();
		
		driver.switchTo().window(tab1);
		
		Set<String> tabs=driver.getWindowHandles();
		Iterator<String> itt=tabs.iterator();
		
		for(String tab:tabs) {
			driver.switchTo().window(tab);
		}
	}
	
	@Test
	public void t9() {
		WebElement el1=driver.findElement(By.xpath(null));
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("arguments[0].click();", el1);
	js.executeScript("arguments[0].scrollIntoView(true);", el1);
	js.executeScript("arguments[0].style.display='block';", el1);
	js.executeScript("window.scrollTo(0,2000);");
	
	
}
	
	@Test
	public void t10() throws IOException {
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\testData\\cj.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook(fis);
		XSSFSheet sheet=wb.getSheet("sheet 1");
		
		int rows=sheet.getLastRowNum();
		int cells=sheet.getRow(0).getLastCellNum();
		
		for(int r=0; r<rows; r++) {
			XSSFRow row=sheet.getRow(r);
		for(int c=0; c<cells; c++) {
			XSSFCell cell=row.getCell(c);
			
			System.out.println(cell.toString());
		}
		}
		
		wb.close();
		fis.close();
	}
	
	@Test
	public void t11() throws IOException {
		FileOutputStream fos=new FileOutputStream(System.getProperty("user.dir")+"\\testData\\cj.xlsx");
		XSSFWorkbook wb=new XSSFWorkbook();
		XSSFSheet sheet=wb.createSheet("sheet1");
		
		XSSFRow row1=sheet.createRow(0);
		row1.createCell(0).setCellValue("ccka");
		row1.createCell(1).setCellValue(4);
		
		wb.write(fos);
		wb.close();
	}
	
	@Test
	public void t12(){
		List<WebElement> searchresult=driver.findElements(By.xpath("//span[@data-component-type='s-search-results']"));
		
		for(int i=0; i<searchresult.size(); i++) {
			try {
			String price=searchresult.get(i).findElement(By.xpath(".//span[@data-component-type='s-search-results']//span[contains(text(), '$')]")).getText();
			String desc=searchresult.get(i).findElement(By.xpath(".//span[@data-component-type='s-search-results']//h2//span")).getText();
			
			System.out.println(desc);
			System.out.println(price);
		}catch(NoSuchElementException e) {
			System.out.println("element not found for this item:"+i);
		}catch(StaleElementReferenceException e) {
			System.out.println("stale element:"+i);
		}
			
	}
	
}
	@Test
	public void t13() {
		List<WebElement> row=driver.findElements(By.xpath("//table[@id='text']/tbody/tr"));
		List<WebElement> cell=driver.findElements(By.xpath("//table[@id='text']/thead/tr/th"));
		
		for(int i=1; i<=row.size(); i++) {
			for(int j=1; j<=cell.size(); j++) {
				String text=driver.findElement(By.xpath("//table[@id='text']/tbody/tr["+i+"]/td["+j+"]")).getText();
				
				System.out.print(text+"\t");
			}
			System.out.println();
		}
		
	}
	
}