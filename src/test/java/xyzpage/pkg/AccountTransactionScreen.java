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

public class AccountTransactionScreen{
	WebDriver driver;
	
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[1]/button[1]")
	WebElement back;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[1]/button[2]")
	WebElement reset;
	@FindBy(xpath="/html/body/div/div/div[2]/div/div[3]/button[1]")
	WebElement tran;
	public AccountTransactionScreen(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
public void transactions() throws InterruptedException, IOException {
		tran.click();
		Thread.sleep(5000);
		/*File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Transaction\\Transaction.png"));*/
		Thread.sleep(5000);
	}
public void backBtn() throws InterruptedException, IOException {
	back.click();
}
public void reSet() throws InterruptedException, IOException {
	reset.click();
	Thread.sleep(5000);
	
}

}
