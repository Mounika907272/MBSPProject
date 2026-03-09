package com.mbsp.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class ValidateAlerts {
	
	 public static String GlobalInfoAlert ="xpath:=//div[@class='MuiBox-root css-4j21g1']";
	 public static String GlobalUrgentAlert="xpath:=//div[@class='alert-box MuiBox-root css-1fjtzvx']";
	 public static String MultipleAlertSlider = "xpath:=//li[contains(@class, 'slider-item')]";
	 public static String AppInfoAlert = "xpath:=//div[@class='alert MuiBox-root css-0']";
	 public static String AppAlertBox = "xpath:=//div[@class='MuiBox-root css-1bfz6db']";
	// public static String CloseAlertBox  ="xpath:=//div[@class='alert-box MuiBox-root css-1fjtzvx' and contains(., 'Alert')]";
	 public static String CloseAlertBox="xpath:=//div[@class='dailog-title MuiBox-root css-0']//*[name()='svg']";
	 
	public static void ValidateGlobalInfoAlerts() {	
		
		try {
   		
   		WebElement infoAlertText = WebController._controller.findElement(By.xpath("//div[@class='MuiBox-root css-3rwuu8']"));
			int height = infoAlertText.getSize().getHeight();
			int width = infoAlertText.getSize().getWidth();
			System.out.println(height);
			System.out.println(width);
			if(height !=0 && width !=0 && height != width) {
				Report.reportEvent("Info alert should Displayed as rectangle", "Info Alert is Displayed as rectangle", "pass", false);
			}else {Report.reportEvent("Info alert should Displayed as rectangle", "Info Alert is NOT Displayed as rectangle", "fail", true);}			
			WebElement GlobalInfoAlert = WebController._controller.findElement(By.xpath("//div[@class='MuiBox-root css-3rwuu8']"));
			String infoAlertTextColor = GlobalInfoAlert.getCssValue("Color");
			String infoAlertTextFont = GlobalInfoAlert.getCssValue("font-family");
			System.out.println(infoAlertTextColor);
			System.out.println(infoAlertTextFont);
			if(infoAlertTextColor.equalsIgnoreCase("rgb(0, 0, 0)") && infoAlertTextFont.contains("MBCorpoSText-Light-Web, Arial, sans-serif")) {
			Report.reportEvent("Info alert should Displayed in MBCorpoSText Black", "Info Alert is Displayed in MBCorpoSText Black", "pass", false);
			}else {Report.reportEvent("Info alert should Displayed in MBCorpoSText Black", "Info Alert is NOT Displayed in MBCorpoSText Black", "fail", true);}
			WebElement infoAlertFrame = WebController._controller.findElement(By.xpath("//div[@class='MuiBox-root css-3rwuu8']"));
			String leftInfoFrameCSS =infoAlertFrame.getCssValue("border-left");	
			System.out.println(leftInfoFrameCSS);
	   		if(leftInfoFrameCSS.contains("solid rgb(0, 0, 0)")) {
	   		Report.reportEvent("Left Frame should Displayed in MBCorpoSText Black", "Left Frame is Displayed in MBCorpoSText Black", "pass", false);
  		}else {Report.reportEvent("Left Frame should Displayed in MBCorpoSText Black", "Left Frame is not Displayed in MBCorpoSText Black", "fail", true);}
			
   	}catch(Exception e) {Report.reportEvent("Info alert should be validated", "Failed to validate Info Alert", "fail", true);e.printStackTrace();}
   }
	
	public static void ValidateGlobalUrgentAlerts() {
		
		try {
			WebElement urgentAlertBox = WebController._controller.findElement(By.xpath("//div[@class='alert-box MuiBox-root css-1fjtzvx']"));
			int urgentAlertBoxHeight = urgentAlertBox.getSize().getHeight();
			int urgentAlertBoxWidth = urgentAlertBox.getSize().getWidth();
			if(urgentAlertBoxHeight !=0 && urgentAlertBoxWidth !=0 && urgentAlertBoxHeight != urgentAlertBoxWidth) {
			Report.reportEvent("Urgent alert should be Displayed as rectangle", "Urgent Alert is Displayed as rectangle", "pass", false);
			}else {Report.reportEvent("Urgent alert should be Displayed as rectangle", "Urgent Alert is NOT Displayed as rectangle", "fail", true);}
			WebElement urgentAlertText = WebController._controller.findElement(By.xpath("//div[@class='alert-box MuiBox-root css-1fjtzvx']"));
			String urgentAlertTextColor = urgentAlertText.getCssValue("Color");
			String urgentAlertTextFont = urgentAlertText.getCssValue("font-family");
			System.out.println(urgentAlertTextColor);
			System.out.println(urgentAlertTextFont);
			if(urgentAlertTextColor.equalsIgnoreCase("rgb(0, 0, 0)") && urgentAlertTextFont.contains("MBCorpoSText-Light-Web, Arial, sans-serif")) {
			Report.reportEvent("Urgent alert should Displayed in MBCorpoSText Black", "Urgent Alert is Displayed in MBCorpoSText Black", "pass", false);
			}else {Report.reportEvent("Urgent alert should Displayed in MBCorpoSText Black", "Urgent Alert is NOT Displayed in MBCorpoSText Black", "fail", true);}
			WebElement UrgentAlertFrame = WebController._controller.findElement(By.xpath("//div[@class='MuiBox-root css-4j21g1']"));
			String leftUrgentFrameCSS =UrgentAlertFrame.getCssValue("border-left-color");	
	   		System.out.println(leftUrgentFrameCSS);
	   		if(leftUrgentFrameCSS.contains("rgba(159, 25, 36, 1)")) {
	   		Report.reportEvent("Left Frame should Displayed in Bold RED", "Left Frame is Displayed in Bold RED", "pass", false);
	   		}else {Report.reportEvent("Left Frame should Displayed in Bold RED", "Left Frame is not Displayed in Bold RED", "fail", true);}
	   }catch(Exception e) {Report.reportEvent("Urgent alert should be validated", "Failed to validate Urgent Alert", "fail", true);e.printStackTrace();}
   }
	
	public static void ValidateAlertStructure() {
		
		try {
			
			WebElement urgentAlertBox = WebController._controller.findElement(By.xpath("//div[@class='alert-box MuiBox-root css-1fjtzvx']"));
			WebElement infoAlertText = WebController._controller.findElement(By.xpath("//div[@class='MuiBox-root css-3rwuu8']"));
			if (urgentAlertBox.getLocation().getY() < infoAlertText.getLocation().getY()) {
				Report.reportEvent("Urgent Alert  should be displayed above Info Alert ", "Urgent Alert is displayed above Info Alert", "pass", false);
			}else {
			    Report.reportEvent("Urgent Alert  should be displayed above Info Alert", "Urgent Alert is NOT displayed above Info Alert", "fail", true);
			    }
		 }catch(Exception e) {
		 }
		 }

	public static void ValidateMultipleAlerts() {
		try {
			
			WebElement MultipleAlertSlider = WebController._controller.findElement(By.xpath("//li[contains(@class, 'slider-item')]"));
			if (MultipleAlertSlider.isDisplayed()) {
				Report.reportEvent("Validate if Multiple Alerts are displayed ", " Alerts are displayed ", "pass", false);
			}else {
			    Report.reportEvent("Validate if Multiple Alerts are displayed", "Multiple Alerts are NOT displayed", "fail", true);
			    }
		 }catch(Exception e) {
		 }
	}
public static void ValidateAppInfoAlerts() {
		

		try {
   		
   		WebElement infoAlertText = WebController._controller.findElement(By.xpath("//div[@class='alert MuiBox-root css-0']"));
			int height = infoAlertText.getSize().getHeight();
			int width = infoAlertText.getSize().getWidth();
			System.out.println(height);
			System.out.println(width);
			if(height !=0 && width !=0) {
				Report.reportEvent("App Info alert should Displayed as i icon", "App Info Alert is Displayed as i icon", "pass", false);
			}else {Report.reportEvent("App Info alert should Displayed as i icon", "App Info Alert is NOT Displayed as i icon", "fail", true);}			
			WebElement ValAppInfoAlert = WebController._controller.findElement(By.xpath("//div[@class='alert MuiBox-root css-0']"));
			String infoAlertTextColor = ValAppInfoAlert.getCssValue("background-color");
			String infoAlertTextFont = ValAppInfoAlert.getCssValue("font-family");
			System.out.println(infoAlertTextColor);
			System.out.println(infoAlertTextFont);
			if(infoAlertTextColor.equalsIgnoreCase("rgba(250, 204, 0, 1)") && infoAlertTextFont.contains("MBCorpoSText-Regular-Web, Arial, sans-serif")) {
			Report.reportEvent("App Info alert should Displayed in MBCorpoSText yellow", "App Info Alert is Displayed in MBCorpoSText yellow", "pass", false);
			}else {Report.reportEvent("App Info alert should Displayed in MBCorpoSText yellow", "App Info Alert is NOT Displayed in MBCorpoSText yellow", "fail", true);}
			WebController.jsClick(AppInfoAlert, "AppInfoAlert");
			if (WebController.isExist(AppAlertBox)) {
				Report.reportEvent("App Info alert popup should be opened", "App Info alert popup should is opened successfully", "pass", false);
			}else {Report.reportEvent("App Info alert popup should be opened", "App Info alert popup should is NOT opened successfully", "fail", true);}			
			if (WebController.isExist(CloseAlertBox)) {
			Report.reportEvent("App Info alert popup close button should be available", "App Info alert popup close button is available successfully", "pass", false);
			}else {Report.reportEvent("App Info alert popup close button should be available", "App Info alert popup close button is NOT available", "fail", true);}			
				
   	}catch(Exception e) 
		{Report.reportEvent("App Info alert should be validated", "Failed to validate App Info Alert", "fail", true);e.printStackTrace();}
   }
}
