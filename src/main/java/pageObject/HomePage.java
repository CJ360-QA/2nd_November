package pageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import baseClass.BaseClass;

public class HomePage extends BaseClass{

	
	public HomePage() {
		
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//button[@id='text' and @name='name']/parent::input[@id='test']") WebElement input;
	@FindBy(xpath="//img[@id='text' or @name='text']/preceding-sibling::div[@id='tet']") WebElement ps;
	@FindBy(xpath="//label[@name='text']/following-sibling::li[@name='text']") WebElement fs;
	@FindBy(xpath="//select[@id='text']/following::option[@id='text']") WebElement ff;
	@FindBy(xpath="//a[@id='tex']/ancestor::*[@id='text']") WebElement star;
	@FindBy(xpath="(//input[text()='text'])[2]") WebElement index;
	@FindBy(xpath="//a[normalize-space()='text']/div/span[@id='text']") WebElement nors;
	@FindBy(xpath="//button[contains(@id, 'text')/div//li") WebElement contains ;
	@FindBy(xpath="//img[starts-with(text(), 'text')]") WebElement sw;
	@FindBy(css="div[div='text]") WebElement div;
	@FindBy(id="iox") WebElement ks;

	public LoginPage login(String name, String pass) {
		input.sendKeys(name);
		input.sendKeys(pass);
		ps.click();
		
		return new LoginPage();
	}
	
	public void dd() {
		Select slt=new Select(ps);
		
		boolean fl=slt.isMultiple();
		
		List<WebElement> opts=slt.getOptions();
		
		for(int i=0; i<opts.size(); i++) {
			String txt=opts.get(i).getText();
	
			if(txt.contains("indian") || txt.endsWith("sa") || txt.startsWith("tv")) {
				slt.selectByVisibleText(txt);
			}
			
			if(txt.isEmpty()) {
				System.out.println("value os empty:"+txt);
			}
			
			if(opts.get(i).isSelected()) {
				System.out.println("selected options:"+txt);
			}
			if(opts.get(i).isDisplayed()) {
				System.out.println("displayed:"+txt);
			}
			if(opts.get(i).isEnabled()) {
				System.out.println("enabled:"+txt);
			}
		
		}
		
		
		for(int i=0; i<opts.size(); i++) {
			String txt=opts.get(i).getText();
			for(int j=i+1; j<opts.size(); j++) {
				String txt2=opts.get(i).getText();
				if(txt.equals(txt2)) {
					System.out.println("duplicate is:"+txt);
				}

			}
		}	
	}
	
	public boolean isVisible() {
		boolean fl=ps.isDisplayed();
		
		return fl;
	}
public boolean isEnable() {
		boolean fl=ps.isEnabled();
		return fl;
	}
public boolean isSelected() {
	boolean fl=ps.isSelected();
	return fl;
}

public boolean verifyTitle() {
	boolean fl=driver.getTitle().contains("ssl");
	return fl;
}

public boolean verifyUrl() {
	boolean fl=driver.getCurrentUrl().contains("ss");
	return fl;
}

public boolean isEmpty() {
	boolean fl=ps.getText().isEmpty();
	return fl;
}
	
	 
}
