package com.mbsp.pages;



import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class NewApplication {

	
	public static String furtheApplication="xpath:=//div[@class=\"MuiDialogContent-root css-1ty026z\"]";
	public static String application="xpath:=//th[text()='Application']";
	public static String functionArea="xpath:=//th[text()='Functional Area']";
	public static String rating="xpath:=//th[text()='Rating']";
	public static String actions="xpath:=//th[text()='Actions']";
	public static String roleId="xpath:=//th[text()='Role Id']";
	public static String appdropDownBfRequest="xpath:=//button[@type='button' and contains(@class, 'MuiIconButton-root') and contains(@class, 'select-icon') and .//*[name()='svg']]";
	public static String appDropDownAfRequest="xpath:=(//div[@role='combobox' and @aria-expanded='false'])[3]";
	public static String yourApplication="xpath:=//div[@class='grid app bg-image margin-bottom-30 MuiBox-root css-wavtch']";
	public static String hoverApplication="xpath:=(//h1[text()=\"Supplier-Workshop Wiring Harness\"])[1]";
	public static String launchApplication="xpath:=(//button[text()='Launch Application'])[1]";
	public static String ApplicationNames="xpath:=//table[@class='MuiTable-root css-1owb465']//tbody//tr//td[1]";
	public static String requestAccess="xpath:=(//button[text()='Request Access'])[1]";
	
	
	public static String titleView="xpath:=//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium list-grid-icon-active css-1yxmbwk']";
	public static String PageHeading="xpath:=//h4[text()='Your Applications']";
	public static String appList="xpath:=(//div[@role='combobox' and @aria-expanded='false'])[2]";
	public static String homeSearchInputBfRequest="xpath:=//input[@placeholder='Search by application name ...']";
	public static String homeSearchInputAfRequest="xpath:=(//input[@placeholder='Search by application name ...'])[2]";
	public static String appGridViewBtn="xpath:=//div[@class='MuiBox-root css-hq9xyj']/button[1]";
	public static String appListViewBtn="xpath:=//div[@class='MuiBox-root css-hq9xyj']/button[2]";
	public static String reqNewApplication="xpath:=//button[text()='Request New Applications']";
	public static String searchButton="xpath:=//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium search-icon css-1yxmbwk']";
	public static String lineView="xpath:=//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium list-grid-icon css-1yxmbwk']";
	
	public static String apphabeticalOrderTitle="xpath:=//h1[@class='MuiTypography-root MuiTypography-h1 ttl css-1mtf0mj']";
	public static String aphabeticalOrderLine="xpath:=//div[@class='MuiBox-root css-0']//p[@class='MuiTypography-root MuiTypography-body1 css-9l3uo3']";
	public static String applicationList="xpath:=//div[@class='row items grid app-grid bg-image MuiBox-root css-1a6l9vn']";
	
	public static String closePopupAFReq="xpath:=//div[@class='dailog-title MuiBox-root css-0']//*[name()='svg'][@data-testid='CloseIcon']";

	public static void getRequestAccess() {
		WebController.validateElementExistence(requestAccess, "Request Access");
		//WebController.webClick(requestAccess, "Request Access");
	}
	
	public static void getSections() {
		WebController.validateElementExistence(application,"APPLICATION");
		WebController.validateElementExistence(roleId,"ROLE ID");
		WebController.validateElementExistence(functionArea,"FUNCTIONAL AREA");
		WebController.validateElementExistence(rating,"RATING");
		WebController.validateElementExistence(actions,"ACTIONS");
	}
	public static void getAppDropDrown(String locator, String text) {
		WebController.selectCustomDropdown(WebController.getlocator(locator), WebController.getlocator(text));
	}
	
	public static void getYourApplications() {
		WebController.scroll_to_an_element(yourApplication);
		WebController.validateElementExistence(yourApplication, "Your Applications");	
	}
	public static void hoverApplicationTitle() {
		try {
		WebController.move_to_an_element(hoverApplication);
		WebController.wait(1);
		WebController.move_to_an_element(launchApplication);
		WebController.validateElementExistence(launchApplication, "Launch Application");	
		WebController.wait(2);
		WebController.getWebElement(launchApplication).click();
		Report.reportEvent("Launch application should be click", "Launch application is clicked", "Pass", false);
		}catch(Exception e){
			Report.reportEvent("Launch application should be click", "Launch application is not clicked", "Fail", true);
		}
	}
	public static void searchApplication(String locator,String text) {
		WebController.scroll_to_an_element(locator);
		WebController.validateElementExistence(locator, "Search by application name");
		WebController.enterText(locator, text, "Search by application name");
	}
	 public static boolean isApplicationVisible(String appName) {
		 try {
		ArrayList<WebElement> applications= WebController.getWebElementList(ApplicationNames);
	        for (WebElement app : applications) {
	            if (app.getText().equalsIgnoreCase(appName)) {
	                return true;
	            }
	        }
	        Report.reportEvent("The user should be see the only "+appName +" he/she has access", "The user is seing the only "+appName+" he/she has access", "Pass", true);
	       // return false;
		 }catch(Exception e) {
			 Report.reportEvent("The user should be see the only "+appName +" he/she has access", "The user is not seing the only "+appName+" he/she has access", "Fail", false);
		 }
		return false;
	 }
	 public static void validatingAlphabeticalOrder(String objectLocator) {
		
		List<WebElement> nameElements= WebController.getWebElementList(objectLocator);
		List<String> originalList = new ArrayList<>();
		for (WebElement element : nameElements) {
		    originalList.add(element.getText().trim());
		}
		List<String> sortedList = new ArrayList<>(originalList);
		Collections.sort(sortedList);
		if (originalList.equals(sortedList)) {
		    Report.reportEvent("The applicaion names should be in alphabetical order", "The applicaion names are in alphabetical order", "pass", false);
		} else {
			 Report.reportEvent("The applicaion names should be in alphabetical order", "The applicaion names are not in alphabetical order", "fail", true);
		}

	 }
}
