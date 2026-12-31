package xyzpage.pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class BankManagerLogin {
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[1]/button[3]")
	WebElement customer;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/form/div/div/input")
	WebElement searchby;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div/table/thead/tr/td[1]/a")
	WebElement firstname;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[2]/div/div/table/tbody/tr[4]/td[5]/button")
	WebElement delete;
	
	public BankManagerLogin(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void customerBtn() throws InterruptedException {
		customer.click();
	}
	public void searchField(String value1) throws InterruptedException {
		searchby.sendKeys(value1);
	}
	public void firstname() throws InterruptedException {
		searchby.clear();
		Thread.sleep(3000);
		firstname.click();
		
	}
	public void deleteBtn1() throws InterruptedException {
		delete.click();
	}
	

}
