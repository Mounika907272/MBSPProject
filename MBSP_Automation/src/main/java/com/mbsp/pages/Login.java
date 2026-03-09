package com.mbsp.pages;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.ExcelUtil;
import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class Login {
	
	
	public static String signIn="xpath:=//button[text()=\"Sign in\"]";
	public static String siteNotFoundSignIn="xpath:=//a[text()='Sign in']";
	public static String closeButton="id:=username_back_btn";
	public static String userId="xpath:=//input[@id='userid']";
	public static String next="id:=next-btn";
	public static String password="id:=password";
	public static String logon="id:=loginSubmitButton";
	public static String errorMessage="id:=errorLogin";
	
	public static String privacy="xpath:=//p[text()='Provider/Privacy']";
	public static String privacyPopUp="xpath:=//div[@class='MuiDialogContent-root dialogue-content css-1nbx5hx']";
	public static String company_info="xpath:=(//p[@class='MuiTypography-root MuiTypography-body1 info-point css-fyswvn'])[1]";
	public static String board_management="xpath:=(//span[@class='info-point'])[1]";
	public static String Supervisory_board="xpath:=(//span[@class='bold-font'])[3]";
	
	public static String signInSNF="xpath:=//a[text()='Sign in']";
	public static String userIDSNF="xpath:=//input[@name='userid']";
	public static String passwordSNF="xpath:=//input[@name='password-encrypted']";
	
	public static String userShortId="xpath:=//div[@class='user-info MuiBox-root css-0']/p[1]";
	public static String supplierId="xpath:=//div[@class='user-info MuiBox-root css-0']/p[2]";
	public static String loginError="xpath:=//div[@class='text-container MuiBox-root css-0']";
	

	
	public static void loginAsInternalEmp() {
		try {
		String expectedError="Login failed!\r\n"
				+ "Please check your username and password. If you have forgotten your password, please reset your password.";
		WebController.validateElementExistence(signIn, "Sign in");
		WebController.webClick(signIn, "Sign in");
		WebController.validateElementExistence(userId, "User Id");
		String userIdName=ExcelUtil.getTestData("User Id");
		WebController.getWebElement(userId).sendKeys(userIdName);
		Report.reportEvent("The user id should be entered", "The user id: "+userIdName+" is entered", "Pass", false);
		WebController.validateElementExistence(next, "Next");
		WebController.webClick(next, "Next");
		WebController.validateElementExistence(password, "Password");
		WebController.getWebElement(password).sendKeys(ExcelUtil.getTestData("Password"));
		WebController.webClick(logon, "Log on");
		String actualError = WebController.getElementText(errorMessage);
		if(actualError.equals(expectedError)){
			 Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Pass",false);      
		}else {
			Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Fail",true);   
		}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void loginAsSystemAdmin() {
		try {
			String expectedError="Login failed!\r\n"
					+ "Please check your username and password. If you have forgotten your password, please reset your password.";
			WebController.validateElementExistence(signIn, "Sign in");
			WebController.webClick(signIn, "Sign in");
			WebController.validateElementExistence(userId, "User Id");
			String userIdName=ExcelUtil.getTestData("User Id");
			WebController.getWebElement(userId).sendKeys(userIdName);
			Report.reportEvent("The user id should be entered", "The user id: "+userIdName+" is entered", "Pass", false);
			WebController.validateElementExistence(next, "Next");
			WebController.webClick(next, "Next");
			WebController.validateElementExistence(password, "Password");
			WebController.getWebElement(password).sendKeys(ExcelUtil.getTestData("Password"));
			WebController.webClick(logon, "Log on");
			String actualError = WebController.getElementText(errorMessage);
			if(actualError.equals(expectedError)){
				 Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Pass",false);      
			}else {
				Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Fail",true);   
			}
			}catch(Exception e) {
				e.printStackTrace();
			}
	}
	public static void loginAsSupplier() {
		try {
			String expectedError="Login failed!\r\n"
					+ "Please check your username and password. If you have forgotten your password, please reset your password.";
			WebController.validateElementExistence(signIn, "Sign in");
			WebController.webClick(signIn, "Sign in");
			WebController.validateElementExistence(userId, "User Id");
			String userIdName=ExcelUtil.getTestData("User Id");
			WebController.getWebElement(userId).sendKeys(userIdName);
			Report.reportEvent("The user id should be entered", "The user id: "+userIdName+" is entered", "Pass", false);
			WebController.validateElementExistence(next, "Next");
			WebController.webClick(next, "Next");
			WebController.validateElementExistence(password, "Password");
			WebController.getWebElement(password).sendKeys(ExcelUtil.getTestData("Password"));
			WebController.webClick(logon, "Log on");
			String actualError = WebController.getElementText(errorMessage);
			if(actualError.equals(expectedError)){
				 Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Pass",false);      
			}else {
				Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Fail",true);   
			}
			}catch(Exception e) {
				e.printStackTrace();
			}
	}
	public static void loginAsPortalManager() {
		try {
			String expectedError="Login failed!\r\n"
					+ "Please check your username and password. If you have forgotten your password, please reset your password.";
			WebController.validateElementExistence(signIn, "Sign in");
			WebController.webClick(signIn, "Sign in");
			WebController.validateElementExistence(userId, "User Id");
			String userIdName=ExcelUtil.getTestData("User Id");
			WebController.getWebElement(userId).sendKeys(userIdName);
			Report.reportEvent("The user id should be entered", "The user id: "+userIdName+" is entered", "Pass", false);
			WebController.validateElementExistence(next, "Next");
			WebController.webClick(next, "Next");
			WebController.validateElementExistence(password, "Password");
			WebController.getWebElement(password).sendKeys(ExcelUtil.getTestData("Password"));
			WebController.webClick(logon, "Log on");
			String actualError = WebController.getElementText(errorMessage);
			if(actualError.equals(expectedError)){
				 Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Pass",false);      
			}else {
				Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Fail",true);   
			}
			}catch(Exception e) {
				e.printStackTrace();
			}
	}
	public static void changepasswordLogin() {
		try {
		WebController.validateElementExistence(userId, "User Id");
		String userIdName="S1MOHITB";
		WebController.getWebElement(userId).sendKeys(userIdName);
		Report.reportEvent("The user id should be entered", "The user id: "+userIdName+" is entered", "Pass", false);
		WebController.validateElementExistence(next, "Next");
		WebController.webClick(next, "Next");
		WebController.validateElementExistence(password, "Password");
		WebController.getWebElement(password).sendKeys("Kola@ks22$$$");
		WebController.webClick(logon, "Log on");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void siteNotFoundLogin() {
		try {
			String expectedError="Login failed!\r\n"
					+ "Please check your username and password. If you have forgotten your password, please reset your password.";
			WebController.validateElementExistence(signInSNF, "Sign in");
			WebController.webClick(signInSNF, "Sign in");
			WebController.validateElementExistence(userIDSNF, "User Id");
			String userIdName=ExcelUtil.getTestData("User Id");
			WebController.getWebElement(userIDSNF).sendKeys(userIdName);
			Report.reportEvent("The user id should be entered", "The user id: "+userIdName+" is entered", "Pass", false);
			WebController.validateElementExistence(next, "Next");
			WebController.webClick(next, "Next");
			WebController.validateElementExistence(password, "Password");
			WebController.getWebElement(password).sendKeys(ExcelUtil.getTestData("Password"));
			WebController.webClick(logon, "Log on");
			String actualError = WebController.getElementText(errorMessage);
			if(actualError.equals(expectedError)){
				 Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Pass",false);      
			}else {
				Report.reportEvent(expectedError + "Should be display",actualError +" is displayed","Fail",true);   
			}
			}catch(Exception e) {
				e.printStackTrace();
			}
	}
	public static void validatePrivacyLink() {
		try {
			WebController.validateElementExistence(privacy, "Provider/Privacy");
			WebController.webClick(privacy, "Provider/Privacy");
			WebController.validateElementExistence(privacyPopUp, "Privacy pop up");
			WebController.validateElementExistence(company_info, "Company details :"+WebController.getElementText(company_info));
			WebController.validateElementExistence(board_management, "Board management details "+WebController.getElementText(board_management));			
			WebController.validateElementExistence(Supervisory_board, WebController.getElementText(Supervisory_board));
			WebController.validateElementExistence(ReUsableObjects.legalNotice("Legal Notice"), "Legal Notice");
			WebController.webClick(ReUsableObjects.legalNotice("Legal Notice"), "Legal Notice");
			WebController.wait(3);
			String titleAfter=WebController.getPageTitle();
			System.out.println(titleAfter);
			if(titleAfter.contains("Legal Notice"))Report.reportEvent("Legal Notice page should be displayed", titleAfter+" is diplayed", "Pass", false);
			else Report.reportEvent("Legal Notice page should be displayed", titleAfter+" page is diplayed", "fail", true);
			WebController.navigate_back();
			WebController.webClick(privacy, "Provider/Privacy");
			WebController.validateElementExistence(ReUsableObjects.cookies("Cookies"),"Cookies");
			WebController.webClick(ReUsableObjects.cookies("Cookies"),"Cookies");
			WebController.shadowRootForCookies();
			/*titleAfter=WebController.getPageTitle();
			if(titleAfter.contains("Cookies"))Report.reportEvent("Cookies page should be displayed", titleAfter+" is diplayed", "Pass", false);
			else Report.reportEvent("Cookies page should be displayed", titleAfter+" page is diplayed", "fail", true);
			WebController.navigate_back();*/
			WebController.validateElementExistence(ReUsableObjects.privacyStatement("Privacy Statement"), "Privacy Statement");
			WebController.webClick(ReUsableObjects.privacyStatement("Privacy Statement"), "Privacy Statement");
			WebController.wait(3);
			titleAfter=WebController.getPageTitle();
			if(titleAfter.contains("Privacy Statement"))Report.reportEvent("Privacy Statement page should be displayed", titleAfter+" is diplayed", "Pass", false);
			else Report.reportEvent("Privacy page Statement should be displayed", titleAfter+" page is diplayed", "fail", true);	
			WebController.navigate_back();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
