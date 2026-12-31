package xyzpage.pkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class XYZHomeScreen {
	WebDriver driver;
	
	@FindBy (xpath="/html/body/div/div/div[2]/div/div[1]/div[1]/button")
	WebElement customer;
	@FindBy (xpath="/html/body/div/div/div[2]/div/div[1]/div[2]/button")
	WebElement manager;
	
	public XYZHomeScreen(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void buttonClick() throws IOException, InterruptedException {
		String title=driver.getTitle();
		System.out.println("Title :"+title);
		customer.click();
	}
	public void managerbtn() {
		manager.click();
	}
	

}
