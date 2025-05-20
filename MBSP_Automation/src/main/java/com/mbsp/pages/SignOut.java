package com.mbsp.pages;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class SignOut {
	
	public static String popUpListOfItems="xpath:=//div[@class='menu-section MuiBox-root css-0']/ul";
	
	public static String personIconSNF="id:=j-satNav";
	public static String signOutSNF="xpath:=//span[text()='Sign Out']";
	

	public static void signOut() {
		WebController.validateElementExistence(ReUsableObjects.personIcon(), "Person Icon");
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
		WebController.wait(1);
		WebController.validateElementExistence(ReUsableObjects.signOut("Sign Out"), "Sign out");
		WebController.webClick(ReUsableObjects.signOut("Sign Out"), "Sign out");
	}
	public static void SNFSignOut() {
		WebController.validateElementExistence(personIconSNF, "Person Icon");
		WebController.webClick(personIconSNF, "Person Icon");
		WebController.validateElementExistence(signOutSNF, "Sign out");
		WebController.webClick(signOutSNF, "Sign out");
	}

	public static void validatingPersonIconPopUpAsInternal() {
		
		try {
		List<String> expectedFields=Arrays.asList("My Portal Manager", "Edit Profile", "Followed Spaces/Content","Bookmarks",
				"FAQ","Help","News","Moderation","Manage Alerts","Apply as Portal Manager","Manage Outdated Content","Manage Modals");
		List<WebElement> actualFieldElements=WebController.getWebElementList(popUpListOfItems);
		
		List<String> actualFields=new ArrayList<>();
		for(WebElement field:actualFieldElements) {
			actualFields.add(field.getText().trim());
		}
		Collections.sort(expectedFields);
		Collections.sort(actualFields);
		
		if (!actualFields.equals(expectedFields)) {
	       Report.reportEvent("Internal User should has all the attached fields and it should be validate", "Internal User should not has all the attached fields and it's not validated", "fail", true);
	    }
		else
			 Report.reportEvent("Internal User should has all the attached fields and it should be validate", "Internal User has all the attached fields and is validated successfully", "pass", false);
		}catch(Exception e) {
			
		}
		
	}
	public static void validatingPersonIconPopUpAsSupplier() {
		List<String> expectedFields=Arrays.asList("My Portal Manager", "Edit Profile", "Preferences","Followed Spaces/Content","Bookmarks",
				"FAQ","Help","News","Apply as Portal Manager");
		List<WebElement> actualFieldElements=WebController.getWebElementList(popUpListOfItems);
		
		List<String> actualFields=new ArrayList<>();
		for(WebElement field:actualFieldElements) {
			actualFields.add(field.getText().trim());
		}
		Collections.sort(expectedFields);
		Collections.sort(actualFields);
		
		if (!actualFields.equals(expectedFields)) {
	       Report.reportEvent("Internal User should has all the attached fields and it should be validate", "Internal User should not has all the attached fields and it's not validated", "fail", true);
	    }
		else
			Report.reportEvent("Internal User should has all the attached fields and it should be validate", "Internal User has all the attached fields and is validated successfully", "pass", false);

	}
	public static void validatingPersonIconAsSupplierWithPortalManager() {
		List<String> expectedFields=Arrays.asList("My Portal Manager", "Edit Profile", "Preferences","Followed Spaces/Content","Bookmarks",
				"FAQ","Help","News","Display Terms & Conditions","Portal Manager Tool");
		List<WebElement> actualFieldElements=WebController.getWebElementList(popUpListOfItems);
		
		List<String> actualFields=new ArrayList<>();
		for(WebElement field:actualFieldElements) {
			actualFields.add(field.getText().trim());
		}
		Collections.sort(expectedFields);
		Collections.sort(actualFields);
		
		if (!actualFields.equals(expectedFields)) {
	       Report.reportEvent("Internal User should has all the attached fields and it should be validate", "Internal User should not has all the attached fields and it's not validated", "fail", true);
	    }
		else
			Report.reportEvent("Internal User should has all the attached fields and it should be validate", "Internal User has all the attached fields and is validated successfully", "pass", false);

	}
}
