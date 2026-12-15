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
import org.testng.Assert;

public class AccountWithdrawalScreen {
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[3]/button[3]")
	WebElement withdrawal;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/form/div/input")
	WebElement amount1;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/form/button")
	WebElement withbtn;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[4]/div/span")
	WebElement bttn1;
	
	public AccountWithdrawalScreen(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void withDrawal(String n) throws InterruptedException, IOException {
		withdrawal.click();
		Thread.sleep(5000);
		amount1.sendKeys(n);
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\withdrwalamount.png"));
		withbtn.click();
		Thread.sleep(5000);
		
		String result=bttn1.getText();
		String expected="Transaction successful";
		Assert.assertEquals(result, expected);
		System.out.println("PASSED Withdrawal");
		Thread.sleep(5000);
		
		
	}

}
