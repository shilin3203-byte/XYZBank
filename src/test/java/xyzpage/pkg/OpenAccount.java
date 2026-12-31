package xyzpage.pkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class OpenAccount {
WebDriver driver;
	
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[1]/button[2]")
	WebElement openaccount;
	@FindBy(id="userSelect")
	WebElement customer;
	@FindBy(id="currency")
	WebElement currency;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div/form/button")
	WebElement processbtn;
	
	
	public OpenAccount(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void openAccount() {
		openaccount.click();
	}
	public void customerName(String name) {
		Select s=new Select(customer);
		s.selectByVisibleText(name);
	}
	public void addCurrency() {
		Select s=new Select(currency);
		s.selectByVisibleText("Rupee");
		//Read this
	}
	public void processBtn() {
	processbtn.click();
	
	Alert al=driver.switchTo().alert();
	al.accept();
	//use this
	}

}
