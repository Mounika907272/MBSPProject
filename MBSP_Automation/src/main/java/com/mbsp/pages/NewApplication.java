package com.mbsp.pages;



import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class NewApplication {

	
	// dev public static String furtheApplication="xpath:=//div[@class=\"MuiDialogContent-root css-1ty026z\"]";
	public static String furtheApplication="xpath:=//div[@class=\"MuiDialogContent-root css-1nbx5hx\"]";
	public static String applicationRows="xpath:=//tr[@class='MuiTableRow-root table-row css-l9ihh8']";
	public static String appdropDownBfRequest="xpath:=//button[@type='button' and contains(@class, 'MuiIconButton-root') and contains(@class, 'select-icon') and .//*[name()='svg']]";
	public static String appDropDownAfRequest="xpath:=(//div[@role='combobox' and @aria-expanded='false'])[3]";
	public static String yourApplication="xpath:=//h4[text()='Your Applications']";
	public static String hoverApplicationList="xpath:=//div[@class='btn-conatiner MuiBox-root css-0']";
	public static String launchApplication="xpath:=(//button[text()='Launch Application'])[1]";
	public static String ApplicationNames="xpath:=//table[@class='MuiTable-root css-1owb465']//tbody//tr//td[1]";
	public static String requestAccess="xpath:=(//button[text()='Request Access'])[1]";
	
	
	public static String titleView="xpath:=//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium list-grid-icon-active css-mfslm7']";
	public static String PageHeading="xpath:=//h4[text()='Your Applications']";
	public static String appList="xpath:=(//div[@role='combobox' and @aria-expanded='false'])[2]";
	public static String homeSearchInputBfRequest="xpath:=//input[@placeholder='Search by application name ...']";
	public static String homeSearchInputAfRequest="xpath:=(//input[@placeholder='Search by application name ...'])[2]";
	public static String appGridViewBtn="xpath:=//div[@class='MuiBox-root css-hq9xyj']/button[1]";
	public static String appListViewBtn="xpath:=//div[@class='MuiBox-root css-hq9xyj']/button[2]";
	public static String reqNewApplication="xpath:=//button[text()='Request New Applications']";
	public static String searchButton="xpath:=//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium search-icon css-1yxmbwk']";
	public static String lineView="xpath:=//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium list-grid-icon css-mfslm7']";
	
	public static String apphabeticalOrderTitle="xpath:=//h1[@class='MuiTypography-root MuiTypography-h1 ttl css-1mtf0mj']";
	public static String aphabeticalOrderLine="xpath:=//div[@class='MuiBox-root css-0']//p[@class='MuiTypography-root MuiTypography-body1 css-9l3uo3']";
	public static String applicationList="xpath:=//div[@class='row items grid app-grid bg-image MuiBox-root css-1a6l9vn']";
	
	public static String closePopupAFReq="xpath:=//div[@class='dailog-title MuiBox-root css-0']//*[name()='svg']";
	public static String gridAppList="xpath:=//h1[@class='MuiTypography-root MuiTypography-h1 ttl css-1x3016i']";
	

	public static void getRequestAccess() {
		WebController.validateElementExistence(requestAccess, "Request Access");
		//WebController.webClick(requestAccess, "Request Access");
	}
	public static void validating_Sections() {
		List<WebElement> rows = WebController.getWebElementList(applicationRows);
	    if (rows == null || rows.isEmpty()) {
	        Report.reportEvent("All the sections should be present", "All sections are not found", "Fail", true);
	        return;
	    }
	    for (int i = 0; i < rows.size(); i++) {
	        WebElement row = rows.get(i);
	        try {
	            String Application = row.findElement(By.xpath(".//td[1]")).getText().trim();
	            String RoleId = row.findElement(By.xpath(".//td[2]")).getText().trim();
	            String FunctionalArea = row.findElement(By.xpath(".//td[3]")).getText().trim();
	            String Rating = row.findElement(By.xpath(".//td[4]")).getText().trim();
	            String Actions = row.findElement(By.xpath(".//td[5]")).getText().trim();
	            
	            Report.reportEvent(Application+" should be displayed", Application+" is displayed", "Pass", false);
	            Report.reportEvent(RoleId+" should be displayed", RoleId+" is displayed", "Pass", false);
	            Report.reportEvent(FunctionalArea+" should be displayed", FunctionalArea+" is displayed", "Pass", false);
	            Report.reportEvent(Rating+" should be displayed", Rating+" is displayed", "Pass", false);
	            Report.reportEvent(Actions+" should be displayed", Actions+" is displayed", "Pass", false);
	        } catch (Exception e) {
	            Report.reportEvent("The portal manager fields should be displayed", "The portal manager fields are not displayed", "Fail", true);
	        }
	    }
	}
	public static void getAppDropDrown(String locator, String text) {
		WebController.selectCustomDropdown(WebController.getlocator(locator), WebController.getlocator(text));
	}
	
	public static void getYourApplications() {
		WebController.scroll_to_an_element(yourApplication);
		WebController.validateElementExistence(yourApplication, "Your Applications");	
	}
	
	public static void validate_LaunchApplication(){
		try {
	        List<WebElement> hoverApps = WebController.getWebElementList(hoverApplicationList);
	        List<WebElement> appNames = WebController.getWebElementList(gridAppList);

	        if (hoverApps == null || hoverApps.isEmpty()) {
	            Report.reportEvent("Hover Apps Not Found", "hoverApplicationList is empty or null", "Fail", true);
	            return;
	        }
	        if (appNames == null || appNames.isEmpty()) {
	            Report.reportEvent("App Names Not Found", "gridAppList is empty or null", "Fail", true);
	            return;
	        }

	      //  String parentWindow = WebController.getCurrentWindowHandle();
	        int size = Math.min(hoverApps.size(), appNames.size());

	        for (int i = 0; i < size; i++) {
	            try {
	                WebElement launch = hoverApps.get(i);
	                WebElement appElement = appNames.get(i);
	                String appName = appElement.getText().trim();

	                System.out.println("Validating app: " + appName);
	                WebController.validateElementExistence(launch, appName);

	                launch.click();
	                WebController.switchWindow(); // Switch to new window/tab
	                WebController.jsWaitForPageToLoad(5);

	                Report.reportEvent(appName + " Page should be displayed",
	                        appName + " page is displayed", "Pass", false);
	                WebController.switchbackWindow();
	            } catch (Exception e) {
	                Report.reportEvent("Error while launching application at index: " + i,
	                        e.getMessage(), "Fail", true);
	            }
	        }
	        } catch (Exception e) {
	            Report.reportEvent("validate_LaunchApplication failed", e.getMessage(), "Fail", true);
	        }
	}
	public static void searchApplication(String locator,String text) {
		WebController.scroll_to_an_element(locator);
		WebController.validateElementExistence(locator, "Search by application name");
		WebController.enterText(locator, text, "Search by application name");
		WebController.webClick(ReUsableObjects.searchResult(text), text);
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
