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
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class AccountDepositeScreen {
WebDriver driver;
	
	//@FindBy (id="accountSelect")
	//WebElement account;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[3]/button[2]")
	WebElement depo;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/form/div/input")
	WebElement amount;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/form/button")
	WebElement depositbtn;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/span")
	WebElement bttn;
	
	public AccountDepositeScreen(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void deposit(String n) throws InterruptedException, IOException {
		
		depo.click();
		amount.sendKeys(n);
		Thread.sleep(5000);
		File src1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\depositamount.png"));
		depositbtn.click();
		Thread.sleep(5000);
		
		String actual=bttn.getText();
		String expected="Deposit Successful";
		Assert.assertEquals(actual, expected);
		System.out.println("PASSED Deposite");
		Thread.sleep(5000);
		
	}
	

}
