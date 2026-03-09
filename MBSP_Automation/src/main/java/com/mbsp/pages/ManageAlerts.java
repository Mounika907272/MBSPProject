package com.mbsp.pages;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class ManageAlerts {
	
	public static String CreateNewAlert = "xpath:=//button[contains (text(),'Add New Alert')]";
	public static String  AlertTitle = "xpath:=//input[@placeholder='Enter Alert Title']";
//	public static String Global = "//ul[@role='listbox']//li[text()='global']";
	public static String TypeContent = "//ul[@role='listbox']";
	public static String AddDesc = "xpath:=//textarea[@placeholder='Add Description']";
	public static String Target = "xpath:=//label[normalize-space(text())='Target']";
	public static String Type = "xpath:=//label[normalize-space(text())='Type']";
	public static String StartDate = "xpath:=//label[contains(text(),'Start')]";
	public static String EndDate =  "xpath:=//label[contains(text(),'End')]";
	public static String closeEditAlert =  "xpath:=//div[@class='dialog-header MuiBox-root css-0']//div[@class='dailog-title MuiBox-root css-0']//*[name()='svg']";
	public static String cancelEditAlertBtn= "xpath:=//button[contains (text(),'Cancel')]";		
	public static String editAlertSaveBtn= "xpath:=//button[contains (text(),'Save')]";
	public static String DeactivateBtn = "xpath:=//span[contains (text(),'Deactivate')]";


 public static void NavigateToManageAlerts() {
	
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Manage Alerts"), "Manage Alerts");
		WebController.webClick(ReUsableObjects.normalizeText("Manage Alerts"), "Manage Alerts");
		WebController.wait(1);
		WebController.waitForElementTovisible(CreateNewAlert,1);
		WebController.validateElementExistence(ReUsableObjects.objectByText("Active Alerts"), "Active Alerts Tab");
		WebController.validateElementExistence(ReUsableObjects.objectByText("Expired Alerts"), "Expired Alerts Tab");
		WebController.validateElementExistence(ReUsableObjects.objectByText("Deactivated Alerts"), "Deactivated Alerts Tab");
	}
 public static void ManageAlerts() {
	 
	 if(WebController.waitForElementToDisplay(ReUsableObjects.normalizeText("Manage Alerts"), 10)) {
			WebController.webClick(ReUsableObjects.normalizeText("Manage Alerts"), "Manage Alert Option");
			}else Report.reportEvent("Manage Alert Button should be displayed","Manage Alert Button is not displayed", "fail", true);
			if(WebController.waitForElementTovisible(ReUsableObjects.objectByText("Manage Alerts"), 10)) {
				Report.reportEvent("Manage Alerts page should Opened","Manage Alerts page opened", "Pass", false);	
			}else { Report.reportEvent("Manage Alerts page should Opened","Manage Alerts page not opened", "fail", true);}
			if(!(WebController.waitForElementTovisible(ReUsableObjects.objectByText("No items found"), 5))) {
				if(WebController.waitForElementToDisplay(ReUsableObjects.activeAlert3Dot(), 3)) { 
					WebController.webClick(ReUsableObjects.activeAlert3Dot(), "Active Alert Three Dot Button");
				}else {Report.reportEvent("Active Alert 3 Dot Button should display","Active Alert 3 Dot Button is not displayed", "fail", true);}
				WebController.validateElementExistence(ReUsableObjects.alertdrpEdit("Edit"), "Edit Button");
				WebController.validateElementExistence(ReUsableObjects.alertdrpEdit("Deactivate"), "Deactivate");
				WebController.wait(2);
				WebController.jsClick(ReUsableObjects.alertdrpEdit("Edit"), "Edit Button");
				WebController.validateElementExistence(ReUsableObjects.objectByText("Edit Alert"), "Edit Alert PopUp");
				WebController.wait(2);
				validate_AlertLabels(); 
				editAlertDetails();
			}else Report.reportEvent("Active alerts should be displayed in Active Alert Tab", "No Active alerts are present in Active Alerts Tab", "fail", true);
 }

 public static void validate_AlertLabels(){
		try {
			WebController.validateElementExistence(AlertTitle, "Alert Title");
			WebController.validateElementExistence(Target, "Alert Target");
			WebController.validateElementExistence(Type, "Alert Type");
			WebController.validateElementExistence(AddDesc, "Alert Description");
			WebController.validateElementExistence(StartDate, "Alert Start Day");
			WebController.validateElementExistence(EndDate, "Alert End Day");
			WebController.validateElementExistence(closeEditAlert, "Edit Alert X Button");
			WebController.validateElementExistence(cancelEditAlertBtn, "Cancel Edit Alert Button");
			WebController.validateElementExistence(editAlertSaveBtn, "Alert Save Button");
			}catch(Exception e) {Report.reportEvent("Alert Labels should be validated", "Failed to validate Alert Labels", "fail", true);
			e.printStackTrace();
		}
	}	
 public static void editAlertDetails(){
	 try {
	    	if(WebController.getElementAttributeValue(AlertTitle, "value")!=null) {
	    		Report.reportEvent("Alert Title should be filled", "Alert Title is filled", "Pass", false);
			}else {Report.reportEvent("Alert Title should be filled", "Alert Title is not filled", "fail", true);}
	    	String alertDescription = (String) WebController._js.executeScript("return arguments[0].value", WebController.getWebElement(AddDesc)).toString();
	    	if(alertDescription.length()>0) {
	    		Report.reportEvent("Alert Description should be filled", "Alert Description is filled", "Pass", false);
			}else {Report.reportEvent("Alert Description should be filled", "Alert Description is not filled", "fail", true);}
//	    	if(WebController.getElementAttributeValue(Home.editAlertApplication, "class").contains("has-items")) {
//	    		Report.reportEvent("Alert Application should be filled", "Alert Application is filled", "Pass", false);
//			}else {Report.reportEvent("Alert Application should be filled", "Alert Application is not filled", "fail", true);}
	    	if(WebController.getElementText(StartDate)!=null) {
	    		Report.reportEvent("Alert StartDay should be filled", "Alert StartDay is filled", "Pass", false);
			}else {Report.reportEvent("Alert StartDay should be filled", "Alert StartDay is not filled", "fail", true);}
	    	if(WebController.getElementText(EndDate)!=null) {
	    		Report.reportEvent("Alert EndDay should be filled", "Alert EndDay is filled", "Pass", false);
			}else {Report.reportEvent("Alert EndDay should be filled", "Alert EndDay is not filled", "fail", true);}
    	WebController.enterText(AlertTitle, "Alert Title", "Alert Title");
	    	WebController.wait(2);
	    	String alertTitle = (String) WebController._js.executeScript("return arguments[0].value", WebController.getWebElement(AddDesc)).toString();
	    		}catch(Exception e){e.printStackTrace();Report.reportEvent("Alert details are editable should be validated", "Failed to validate Edit alert", "fail", true);}
	     }


 	public static void DeactivateAlerts(){
    	WebController.webClick(cancelEditAlertBtn, "Cancel");
			if(!(WebController.waitForElementTovisible(ReUsableObjects.objectByText("No items found"), 3))) {
					if(WebController.waitForElementToDisplay(ReUsableObjects.activeAlert3Dot(), 3)) { 
						WebController.webClick(ReUsableObjects.activeAlert3Dot(), "Active Alert Three Dot Button");
					}else {Report.reportEvent("Active Alert 3 Dot Button should display","Active Alert 3 Dot Button is not displayed", "fail", true);}
					WebController.validateElementExistence(ReUsableObjects.alertdrpEdit("Edit"),"Edit Button");
					WebController.validateElementExistence(ReUsableObjects.alertdrpEdit("Deactivate"), "Deactivate");
					WebController.wait(2);
					WebController.waitForElementToClickable(DeactivateBtn,2);
					WebController.jsClick(DeactivateBtn, "Deactivate");
					WebController.wait(2);
					Report.reportEvent("Deactivated alerts should not be displayed in Active Alert Tab", "Deactived alerts are not present in Active Alerts Tab", "pass", false);
	
				}else Report.reportEvent("Deactivated alerts should not be displayed in Active Alert Tab", "Deactived alerts are present in Active Alerts Tab", "fail", true);
	 }
 	
 	
 	public static void ReactivateExpiredAlerts() {
 		WebController.validateElementExistence(ReUsableObjects.objectByText("Expired Alerts"), "Expired Alerts Tab");
 		WebController.jsClick(ReUsableObjects.objectByText("Expired Alerts"), "Expired Alerts Tab");
 		if(WebController.waitForElementToDisplay(ReUsableObjects.activeAlert3Dot(), 3)) { 
			WebController.webClick(ReUsableObjects.activeAlert3Dot(), "Expired Alert Three Dot Button");
		}else {Report.reportEvent("Expired Alert 3 Dot Button should display","Expired Alert 3 Dot Button is not displayed", "fail", true);}
 		WebController.validateElementExistence(ReUsableObjects.alertdrpEdit("Edit"), "Edit Button");
 		WebController.validateElementExistence(ReUsableObjects.alertdrpEdit("Delete"), "Delete");
 		WebController.wait(2);
		WebController.waitForElementToClickable(ReUsableObjects.alertdrpEdit("Edit"),2);
		WebController.jsClick(ReUsableObjects.alertdrpEdit("Edit"), "Edit");
//		WebController.validateElementExistence(StartDate, "Alert Start Day");
//		WebController.jsClick(StartDate, "StartDate");
//		WebController.jsenterText(StartDate, "12", "StartDate");
 	}
}
