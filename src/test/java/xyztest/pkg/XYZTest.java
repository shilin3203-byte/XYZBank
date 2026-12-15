package xyztest.pkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import xyzenv.pkg.XYZEnv;
import xyzpage.pkg.AccountDepositeScreen;
import xyzpage.pkg.AccountNumber;
import xyzpage.pkg.AccountTransactionScreen;
import xyzpage.pkg.AccountWithdrawalScreen;
import xyzpage.pkg.Logout;
import xyzpage.pkg.XYZHomeScreen;
import xyzpage.pkg.YourName;

public class XYZTest extends XYZEnv {
	//Transaction,Deposit,Withdrawal
	@Test
	public void testing1() throws InterruptedException, IOException {
		//Home screen
		XYZHomeScreen ob1=new XYZHomeScreen(driver);
		Thread.sleep(5000);
		File src1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Home.png"));
		ob1.buttonClick();
		
		//Your name screen
		YourName ob2=new YourName(driver);
		Thread.sleep(5000);
		File src2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src2, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Yourname.png"));
		ob2.nameSelection("Harry Potter");
		Thread.sleep(5000);
		
		File src3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src3, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Harryporter.png"));
		Thread.sleep(5000);
		ob2.loginbtn();
		
		//Account number
		AccountNumber ob3=new AccountNumber(driver);
		ob3.accountnumber("number:1004");
		File src4=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src4, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Accountnumber.png"));
		Thread.sleep(5000);
		
		//Customer Deposit screen
		AccountDepositeScreen ob4=new AccountDepositeScreen(driver);
		ob4.deposit("25");
		File src5=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src5, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\depositsuccessfull.png"));
		Thread.sleep(5000);
		
		//Withdrawal screen
		AccountWithdrawalScreen ob5=new AccountWithdrawalScreen(driver);
		ob5.withDrawal("10");
		Thread.sleep(5000);
		File src6=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src6, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\withdrawalsuccessfull.png"));
		Thread.sleep(5000);
		
		//Transaction screen
		AccountTransactionScreen ob6=new AccountTransactionScreen(driver);
		ob6.transactions();
		Thread.sleep(5000);
		File src7=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src7, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Transaction.png"));
		ob6.backBtn();
		Thread.sleep(5000);
		File src8=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src8, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Back.png"));
			
	}
	
	//Reset button
	@Test(priority = 1)
	public void testing2() throws InterruptedException, IOException {
		
		//Home screen
		XYZHomeScreen ob1=new XYZHomeScreen(driver);
		Thread.sleep(5000);
		File src1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Reset\\Home.png"));
		ob1.buttonClick();
				
		//Your name screen
		YourName ob2=new YourName(driver);
		Thread.sleep(5000);
		File src2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src2, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Reset\\Yourname.png"));
		ob2.nameSelection("Harry Potter");
		Thread.sleep(5000);
				
		File src3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src3, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Reset\\Harryporter.png"));
		Thread.sleep(5000);
		ob2.loginbtn();
				
		//Account number
		AccountNumber ob3=new AccountNumber(driver);
		ob3.accountnumber("number:1004");
		File src4=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src4, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Reset\\Accountnumber.png"));
		Thread.sleep(5000);
				
		//Customer Deposit screen
		AccountDepositeScreen ob4=new AccountDepositeScreen(driver);
		ob4.deposit("25");
		File src5=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src5, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Reset\\depositsuccessfull.png"));
		Thread.sleep(5000);
				
		//Transaction screen
		AccountTransactionScreen ob6=new AccountTransactionScreen(driver);
		ob6.transactions();
		Thread.sleep(5000);
		File src7=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src7, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Reset\\Transaction.png"));
		ob6.reSet();
		File src8=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src8, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Reset\\Reset.png"));
		Thread.sleep(5000);
		ob6.backBtn();			
	}

	
	//Logout user screen
	@Test(priority = 2)
	public void testing3() throws InterruptedException, IOException {
		
		//Home screen
		XYZHomeScreen ob1=new XYZHomeScreen(driver);
		Thread.sleep(5000);
		File sr1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Logout\\Home.png"));
		ob1.buttonClick();
				
		//Your name screen
		YourName ob2=new YourName(driver);
		Thread.sleep(5000);
		File sr2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr2, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Logout\\Yourname.png"));
		ob2.nameSelection("Harry Potter");
		Thread.sleep(5000);
				
		File sr3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr3, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Logout\\Harryporter.png"));
		Thread.sleep(5000);
		ob2.loginbtn();
				
		//Account number
		AccountNumber ob3=new AccountNumber(driver);
		ob3.accountnumber("number:1004");
		File sr4=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr4, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Logout\\Accountnumber.png"));
		Thread.sleep(5000);
		
		//Logout
		Logout ob4=new Logout(driver);
		ob4.logoutbtn();
		File sr5=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr5, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Logout\\Logout.png"));
		Thread.sleep(5000);
		
	}
	/*@Test(priority = 3)
	public void testing4() throws InterruptedException, IOException {
		
		//Home screen
		XYZHomeScreen ob1=new XYZHomeScreen(driver);
		Thread.sleep(5000);
		File sr1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Home.png"));
		ob1.buttonClick();
				
		//Your name screen
		YourName ob2=new YourName(driver);
		Thread.sleep(5000);
		File sr2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr2, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Yourname.png"));
		ob2.nameSelection("Harry Potter");
		Thread.sleep(5000);
				
		File sr3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr3, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Harryporter.png"));
		Thread.sleep(5000);
		ob2.loginbtn();
				
		//Account number
		AccountNumber ob3=new AccountNumber(driver);
		ob3.accountnumber("number:1004");
		File sr4=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr4, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Accountnumber.png"));
		Thread.sleep(5000);
		
		//Logout
		Logout ob4=new Logout(driver);
		ob4.homebtn();
		File sr5=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(sr5, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Deposit_Transactions_Withdrawal\\Accountnumber.png"));
		Thread.sleep(5000);
		
	}*/
	
}
