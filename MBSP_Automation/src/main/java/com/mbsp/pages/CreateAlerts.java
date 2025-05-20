package com.mbsp.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.mbsp.pages.ReUsableObjects;
import com.mbsp.frameworkUtiles.ExcelUtil;
import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class CreateAlerts {
	
	public static String CreateNewAlert = "xpath:=//button[contains (text(),'Creat New Alert')]";
	public static String  AlertTitle = "xpath:=//input[@placeholder='Enter Alert Title']";
	public static String  Target = "xpath:=//em[text()='Select Announcement target']";
	public static String  TargetList = "xpath:=//ul[@role='listbox' and @id=':r4:']//li";
	public static String  Type = "xpath:=//em[text()='Select Target Type']";
	
	public static void NavigateToCreateAlerts() {	
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Manage Alerts"), "Manage Alerts");
		WebController.webClick(ReUsableObjects.normalizeText("Manage Alerts"), "Manage Alerts");
		WebController.wait(1);
		WebController.waitForElementTovisible(CreateNewAlert,1);
		WebController.waitForElementTovisible(ReUsableObjects.objectByText("Active Alerts"), 120);
		WebController.wait(3);
		WebController.validateElementExistence(ReUsableObjects.objectByText("Active Alerts"), "Active Alerts Tab");
		WebController.validateElementExistence(ReUsableObjects.objectByText("Expired Alerts"), "Expired Alerts Tab");
		WebController.validateElementExistence(ReUsableObjects.objectByText("Deactivated Alerts"), "Deactivated Alerts Tab");
	}

	public static void CreateGlobalInfoAlert() {
		WebController.waitForElementTovisible(CreateNewAlert,1);
		WebController.webClick(CreateNewAlert,"CreateNewAlert");
		WebController.wait(1);
		WebController.validateElementExistence(AlertTitle,"Enter Alert Title");
		WebController.enterText(AlertTitle,"TestGlobalInfoAlert", "AlertTitle");
		WebController.webClick(Target,"Target");
		ArrayList TargetListValues = getWebElementList(TargetList); 
		
//		List<WebElement> TargetListValues = WebController.findElements(By.xpath("//ul[contains(@role, 'listbox')]//li"));
//		ArrayList <WebElement>TargetListValues = WebController.getWebElementList(TargetList);
		System.out.println(TargetListValues);
		if(TargetListValues.size()==2) {
			Report.reportEvent("Announcement Target should have 2 options", "Announcement Target has 2 options", "pass", false);
		}else{Report.reportEvent("Announcement Target should have 2 options", "Announcement Target does not have 2 options", "fail", true);}	
		WebController.webClick(Target,"Target");
		WebController.webClick(Type,"Type");
				
	}
	private static ArrayList getWebElementList(String targetList2) {
		// TODO Auto-generated method stub
		return null;
	}

	public static void CreateGlobalUrgentAlert() {
	}
	public static void CreateAppInfoAlert() {
	}
	public static void CreateAppUrgentAlert() {
	}

}
