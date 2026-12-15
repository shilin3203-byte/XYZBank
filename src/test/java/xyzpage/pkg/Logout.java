package xyzpage.pkg;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Logout {
WebDriver driver;
	
	@FindBy(xpath="/html/body/div/div/div[1]/button[2]")
	WebElement logout;
	@FindBy(xpath="/html/body/div/div/div[1]/button[1]")
	WebElement home;
	
	public Logout(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void logoutbtn() throws InterruptedException, IOException {
		logout.click();
		Thread.sleep(5000);
	}
	public void homebtn() throws InterruptedException, IOException {
		home.click();
		Thread.sleep(5000);
	}

}
