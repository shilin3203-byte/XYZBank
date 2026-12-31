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
import xyzpage.pkg.AddCustomer;
import xyzpage.pkg.BankManagerLogin;
import xyzpage.pkg.Logout;
import xyzpage.pkg.OpenAccount;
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
	
	//Home screen from Account screen
	@Test(priority = 3)
	public void testing4() throws InterruptedException, IOException {
		
		//Home screen
		XYZHomeScreen ob1=new XYZHomeScreen(driver);
		Thread.sleep(5000);
		File s1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Home\\Home.png"));
		ob1.buttonClick();
				
		//Your name screen
		YourName ob2=new YourName(driver);
		Thread.sleep(5000);
		File s2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s2, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Home\\Yourname.png"));
		ob2.nameSelection("Harry Potter");
		Thread.sleep(5000);
				
		File s3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s3, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Home\\Harryporter.png"));
		Thread.sleep(5000);
		ob2.loginbtn();
				
		//Account number
		AccountNumber ob3=new AccountNumber(driver);
		ob3.accountnumber("number:1005");
		File s4=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s4, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Home\\Accountnumber.png"));
		Thread.sleep(5000);
		
		//Home button
		Logout ob4=new Logout(driver);
		ob4.homebtn();
		File s5=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s5, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Home\\HomeAfterbuttonclick.png"));
		Thread.sleep(5000);
		
	}
	//Manager Customer screen
		@Test(priority = 4)
		public void testing5() throws InterruptedException, IOException {
			
			//Home screen
			XYZHomeScreen ob1=new XYZHomeScreen(driver);
			Thread.sleep(5000);
			File s1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Customer_Manager\\Home.png"));
			ob1.managerbtn();
					
			//Manager screen
			BankManagerLogin ob2=new BankManagerLogin(driver);
			Thread.sleep(5000);
			File s2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s2, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Customer_Manager\\Managerscreen.png"));
			ob2.customerBtn();
			Thread.sleep(5000);
			
			//Search field		
			File s3=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s3, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Customer_Manager\\Customerscreen.png"));
			Thread.sleep(5000);
			ob2.searchField("Harr");
			Thread.sleep(5000);
			File s4=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s4, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Customer_Manager\\Search.png"));
					
			//FirstName
			ob2.firstname();
			File s5=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s5, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Customer_Manager\\FirstnameSort.png"));
			Thread.sleep(5000);
			
			//Home button
			ob2.deleteBtn1();
			File s6=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s6, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Customer_Manager\\Deletebtn.png"));
			Thread.sleep(5000);
			
		}
		//Add Customer screen
				@Test(priority = 5)
				public void testing6() throws InterruptedException, IOException {
					
					//Home screen
					XYZHomeScreen ob1=new XYZHomeScreen(driver);
					Thread.sleep(5000);
					File s1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
					FileHandler.copy(s1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\AddCustomer\\Home.png"));
					ob1.managerbtn();
							
					//AddCustomer screen
					AddCustomer ob2=new AddCustomer(driver);
					Thread.sleep(5000);
					File s2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
					FileHandler.copy(s2, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\AddCustomer\\Managerscreen.png"));
					ob2.addCustomer();
					Thread.sleep(5000);
					
					//Customer details		
					Thread.sleep(5000);
					ob2.customerFields("Hari", "Haran", "768596");
					Thread.sleep(5000);
					File s4=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
					FileHandler.copy(s4, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\AddCustomer\\NewCustomerdetails.png"));
					Thread.sleep(5000);
					
					//Add customer button
					ob2.addcustomerbtn();
					File s6=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
					FileHandler.copy(s6, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\Customer_Manager\\Deletebtn.png"));
					Thread.sleep(5000);
					
				}
			//Open Account screen
			@Test(priority = 6)
			public void testing7() throws InterruptedException, IOException {
					
					//Home screen
					XYZHomeScreen ob1=new XYZHomeScreen(driver);
					Thread.sleep(5000);
					File s1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
					FileHandler.copy(s1, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\OpenAccount\\Home.png"));
					ob1.managerbtn();
							
					//OpenAccount screen
					OpenAccount ob2=new OpenAccount(driver);
					Thread.sleep(5000);
					File s2=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
					FileHandler.copy(s2, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\OpenAccount\\Managerscreen.png"));
					ob2.openAccount();
					Thread.sleep(5000);
					
					//Customer details		
					Thread.sleep(5000);
					ob2.customerName("Ron Weasly");
					Thread.sleep(5000);
					File s4=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
					FileHandler.copy(s4, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\OpenAccount\\OpenAccount.png"));
					Thread.sleep(5000);
					
					//Process button
					ob2.addCurrency();
					File s6=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
					FileHandler.copy(s6, new File("C:\\Users\\dilsh\\OneDrive\\Desktop\\Project\\XYZ Bznk\\Screenshots\\OpenAccount\\Process.png"));
					Thread.sleep(5000);
					
				}		
	
}
