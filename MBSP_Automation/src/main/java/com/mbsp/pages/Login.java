package com.mbsp.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.ExcelUtil;
import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class Login {
	
	
	public static String signIn="xpath:=//button[text()=\"Sign in\"]";
	
	public static String closeButton="id:=username_back_btn";
	public static String userId="xpath:=//input[@id=\"userid\"]";
	public static String next="id:=next-btn";
	public static String password="id:=password";
	public static String logon="id:=loginSubmitButton";
	public static String errorMessage="id:=errorLogin";
	public static String privacy="xpath:=//p[text()='Provider/Privacy']";
	public static String company_info="xpath:=(//p[@class='MuiTypography-root MuiTypography-body1 info-point css-9l3uo3'])[1]";
	public static String board_management="xpath:=(//span[@class='info-point'])[1]";
	public static String Supervisory_board="xpath:=(//span[@class='bold-font'])[3]";
	public static String userShortId="xpath:=//p[@class='MuiTypography-root MuiTypography-body1 welcome-text css-9l3uo3']";
	public static String profilePopUp="xpath:=//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation8 MuiPopover-paper css-65u2ix']";
	public static String portalmanager="xpath:=//div[@class='MuiListItemText-root css-1tsvksn']/span[1]";
	public static String portalManagerFields="xpath:=//div[@class='MuiTableContainer-root css-1f2y8pt']/table/thead/tr/th";
	public static String managerRowsList="xpath:=//tbody[@class='MuiTableBody-root table-content css-1xnox0e']/tr";
	public static String ManagerCellsList="xpath:=//td[@class='MuiTableCell-root MuiTableCell-body MuiTableCell-sizeMedium css-q34dxg']";
	public static String sendMessage="xpath:=(//button[text()='Send Message'])[1]";
	
	public static String manageAppsTitle="xpath:=//h5[text()='Manage Apps']";
	public static String createAppButton="xpath:=//div[@class='create-app-btn MuiBox-root css-0']/button";
	public static String createAppPopUp="xpath:=//div[@class='create-app-form MuiBox-root css-79elbk']";
	//SiteNotFound url 
	public static String siteNFSignIn="xpath:=//a[text()='Sign in']";
	public static String userIdSiteNF="xpath:=//span[text()='User ID']";
	public static String passSNF="xpath:=//span[text()='Password']";
	
	
	public static void ValidatingManageApps() {
		WebController.validateElementExistence(manageAppsTitle, "Manage Apps");
		WebController.validateElementExistence(createAppButton, "Create App");
		WebController.webClick(createAppButton, "Create App");
		WebController.validateElementExistence(createAppPopUp,"Create App PopUp");
		
	}
	public static void validatingPortalManagerFields() {
		
		WebController.wait(2);
		List<WebElement> rows=WebController.getWebElementList(managerRowsList);
		for(int i=0;i<rows.size();i++) {
			WebElement row = rows.get(i);
			List<WebElement> cells=row.findElements(By.xpath(".//td"));
			
			String uid = cells.get(0).getText();
			String fullName = cells.get(1).getText();
			String email = cells.get(2).getText();
			WebElement sendMessageButton = cells.get(3).findElement(By.tagName("button"));
			
				if (uid.isEmpty()) {
			        System.out.println("Row " + (i+1) + ": UID is missing.");
			        Report.reportEvent("The portal manager userId should be displayed", "The portal manager userid: "+uid +" is not displayed", "Fail", true);
			    }else
			    	Report.reportEvent("The portal manager userId should be displayed", "The portal manager userid: "+uid +" is displayed", "Pass", false);
			    if (fullName.isEmpty()) {
			        System.out.println("Row " + (i+1) + ": Full Name is missing.");
			        Report.reportEvent("The portal manager Full Name should be displayed", "The portal manager Full Name: "+fullName+" is not displayed", "Fail", true);
			    }else
			    	Report.reportEvent("The portal manager Full Name should be displayed", "The portal manager Full Name: "+fullName+" is displayed", "Pass", false);
			    if (email.isEmpty()) {
			        System.out.println("Row " + (i+1) + ": Invalid email address.");
			        Report.reportEvent("The portal manager Email should be displayed", "The portal manager Email: "+email+" is not displayed", "Fail", true);
			    }else
			    	Report.reportEvent("The portal manager Email should be displayed", "The portal manager Email: "+email+" is displayed", "Pass", false);
			    if (!sendMessageButton.isDisplayed()) {
			        System.out.println("Row " + (i+1) + ": Send Message button is not visible.");
			        Report.reportEvent("The portal manager of send message should be displayed", "The portal manager of send message is not displayed", "Fail", true);
			    }else
			    	Report.reportEvent("The portal manager of send message should be displayed", "The portal manager of send message is displayed", "Pass", false);
			
		}
	}
	
	public static void loginAsInternalEmp() {
		try {
		String expectedError="Login failed!\r\n"
				+ "Please check your username and password. If you have forgotten your password, please reset your password.";
		WebController.validateElementExistence(signIn, "Sign in");
		WebController.webClick(signIn, "Sign in");
		WebController.validateElementExistence(userId, "User Id");
		WebController.wait(2);
		String userIdName=ExcelUtil.getTestData("User Id");
		WebController.getWebElement(userId).sendKeys(ExcelUtil.getTestData("User Id"));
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
		WebController.wait(2);
		String userIdName=ExcelUtil.getTestData("User Id");
		WebController.getWebElement(userId).sendKeys(ExcelUtil.getTestData("User Id"));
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
		WebController.wait(2);
		String userIdName=ExcelUtil.getTestData("User Id");
		WebController.getWebElement(userId).sendKeys(ExcelUtil.getTestData("User Id"));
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
	public static void siteNotFoundLogin() {
		try {
			String expectedError="Login failed!\r\n"
					+ "Please check your username and password. If you have forgotten your password, please reset your password.";
			WebController.validateElementExistence(siteNFSignIn, "Sign in");
			WebController.webClick(siteNFSignIn, "Sign in");
			WebController.validateElementExistence(userId, "User Id");
			WebController.wait(1);
			String userIdName=ExcelUtil.getTestData("User Id");
			WebController.getWebElement(userId).sendKeys(ExcelUtil.getTestData("User Id"));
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
			WebController.validateElementExistence(ReUsableObjects.legalNotice("Legal Notice"), "Legal Notice");
			WebController.validateElementExistence(ReUsableObjects.cookies("Cookies"), "Cookies");
			WebController.validateElementExistence(ReUsableObjects.privacyStatement("Privacy Statement"), "Privacy Statement");
			WebController.validateElementExistence(company_info, "Company details :"+WebController.getElementText(company_info));
			WebController.validateElementExistence(board_management, "Board management details "+WebController.getElementText(board_management));
			WebController.validateElementExistence(Supervisory_board, WebController.getElementText(Supervisory_board));
			
			WebController.wait(1);
			WebController.webClick(ReUsableObjects.legalNotice("Legal Notice"), "Legal Notice");
			WebController.wait(1);
			WebController.webClick(privacy, "Provider/Privacy");
			WebController.wait(1);
			WebController.webClick(ReUsableObjects.cookies("Cookies"), "Cookies");
			WebController.wait(1);
			//WebController.webClick(privacy, "Provider/Privacy");
			WebController.wait(1);
			WebController.webClick(ReUsableObjects.privacyStatement("Privacy Statement"), "Privacy Statement");
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
