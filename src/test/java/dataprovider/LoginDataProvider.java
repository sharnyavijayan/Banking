package dataprovider;

import org.testng.annotations.DataProvider;

import pages.ExcelUtil;

public class LoginDataProvider {

//all login 
		@DataProvider(name = "loginData")
	    public Object[][] getLoginData() {

	        String path = System.getProperty("excelFilePath","C:\\Users\\sharn\\eclipse-workspace\\BankingFin\\src\\test\\resources\\TestData\\LoginBank.xlsx");
	             
	        return ExcelUtil.getData(path, "data");
	    }
//valid login		
		@DataProvider(name = "loginvalid")
	    public Object[][] getLoginData1() {

	        String path = System.getProperty("excelFilePath","C:\\Users\\sharn\\eclipse-workspace\\BankingFin\\src\\test\\resources\\TestData\\Loginvalid.xlsx");
	             
	        return ExcelUtil.getData(path, "data");
		}
//forgot login inputs		
		@DataProvider(name = "forgotlogin")
	    public Object[][] getLoginData2() {

	        String path = System.getProperty("excelFilePath","C:\\Users\\sharn\\eclipse-workspace\\BankingFin\\src\\test\\resources\\TestData\\Forgotlogin.xlsx");
	             
	        return ExcelUtil.getData(path, "data");
		}
//	month credit debit
		@DataProvider(name = "month&type")
	    public Object[][] getData3() {

	        String path = System.getProperty("excelFilePath","C:\\Users\\sharn\\eclipse-workspace\\BankingFin\\src\\test\\resources\\TestData\\Month.xlsx");
	             
	        return ExcelUtil.getData(path, "data");
		}
//	loan amount downpayment account
		@DataProvider(name = "loan")
	    public Object[][] getDataloan() {

	        String path = System.getProperty("excelFilePath","C:\\Users\\sharn\\eclipse-workspace\\BankingFin\\src\\test\\resources\\TestData\\Loan.xlsx");
	             
	        return ExcelUtil.getData(path, "data");
		}	
//customer support
			@DataProvider(name = "support")
		    public Object[][] getDatasupport() {

		        String path = System.getProperty("excelFilePath","C:\\Users\\sharn\\eclipse-workspace\\BankingFin\\src\\test\\resources\\TestData\\Customersupport.xlsx");
		             
		        return ExcelUtil.getData(path, "data");
			}	
//transfer funds
			@DataProvider(name = "transfer")
		    public Object[][] getDatafunds() {

		        String path = System.getProperty("excelFilePath","C:\\Users\\sharn\\eclipse-workspace\\BankingFin\\src\\test\\resources\\TestData\\TransferFunds.xlsx");
		             
		        return ExcelUtil.getData(path, "data");
			}
		
	}


