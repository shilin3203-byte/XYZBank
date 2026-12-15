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

public class AccountNumber {
	WebDriver driver;
	
	@FindBy (id="accountSelect")
	WebElement account;
	
	public AccountNumber(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void accountnumber(String n) throws InterruptedException, IOException {
		Select user=new Select(account);
		user.selectByValue(n);
		Thread.sleep(3000);
		/*File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit\\Account.png"));*/
		
		
	}

}
