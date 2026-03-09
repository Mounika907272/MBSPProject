package com.mbsp.pages;

import java.util.Set;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class PortalManager {
public static String EditProfilebtn="xpath:=//button[contains(text(), 'Edit Profile')]";
public static String pageTitle="xpath:=//p[text()='Terms & Conditions']";
public static String Termstitle="xpath:=//p[text()='TERMS OF USE MERCEDES-BENZ SUPPLIER PORTAL']";
public static String portalManagetTitle="xpath:=//p[text()='Apply as Portal Manager']";
public static String descOfManager="xpath:=(//p[@class='MuiTypography-root MuiTypography-body1 css-fyswvn'])[2]";
public static String supplierNumber="xpath:=//p[text()='Supplier Number:']";
public static String supplierField="xpath:=//input[@value='S-99999999']";
public static String applyButton="xpath:=//button[text()='Apply']";
	
	public static void ValidatePortalManagerTool() {
		WebController.wait(5);
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Portal Manager Tool"), "Portal Manager Tool");
		
		WebController.wait(1);
		//On clicking Portal Manager Tool Alice to open in a new tab is yet to be configured
		 String originalWindow = WebController._controller.getWindowHandle();
	     Set<String> oldWindowsSet =WebController._controller.getWindowHandles();
	     WebController.webClick(ReUsableObjects.normalizeText("Portal Manager Tool"), "Portal Manager Tool");
		Set<String> newWindowsSet = WebController._controller.getWindowHandles();

        if (newWindowsSet.size() > oldWindowsSet.size()) {
            System.out.println("A new tab has opened.");
            newWindowsSet.removeAll(oldWindowsSet);
            String newTabHandle = newWindowsSet.iterator().next();
            WebController._controller.switchTo().window(newTabHandle);
            System.out.println("New Tab Title: " + WebController._controller.getTitle());
            Report.reportEvent("Portal Manager information should be open in new tab", "Portal Manager information is opened in new tab", "Pass", false);
        } else {
        	 Report.reportEvent("Portal Manager information should be open in new tab", "Portal Manager information is not opened in new tab", "Fail", true);
        }
    WebController._controller.switchTo().window(originalWindow);
	}
}
