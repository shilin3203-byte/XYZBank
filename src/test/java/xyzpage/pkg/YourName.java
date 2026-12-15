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

public class YourName {
WebDriver driver;
	
	@FindBy (id="userSelect")
	WebElement name;
	@FindBy(xpath="/html/body/div/div/div[2]/div/form/button")
	WebElement login;
	
	public YourName(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void nameSelection(String n) {
		Select user=new Select(name);
		user.selectByVisibleText(n);
	}
	public void loginbtn() throws IOException {
		/*File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Yourname.png"));*/
		login.click();
	}

}
