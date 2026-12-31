package xyzpage.pkg;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddCustomer {
WebDriver driver;
	
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[1]/button[1]")
	WebElement addcustomer;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div/form/div[1]/input")
	WebElement firstname;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div/form/div[2]/input")
	WebElement lastname;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div/form/div[3]/input")
	WebElement postCode;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div/form/button")
	WebElement addCustomer;
	
	public AddCustomer(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void addCustomer() throws InterruptedException {
		addcustomer.click();
	}
	public void customerFields(String fname,String lname,String pcode) throws InterruptedException {
		firstname.sendKeys(fname);
		lastname.sendKeys(lname);
		postCode.sendKeys(pcode);
	}
	public void addcustomerbtn() throws InterruptedException {
		addCustomer.click();
		Alert al=driver.switchTo().alert();
		al.accept();
	}
}
