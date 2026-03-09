package com.mbsp.pages;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class SignOut {
	public static String avatarIconSNF="xpath:=//a[@aria-label=\"User Menu\"]";
	public static String signOutSNF="xpath:=//span[text()='Sign Out']";
	public static String fieldsList="xpath:=//ul[@class='MuiList-root MuiList-padding menu-item css-1wduhak']";

	public static void signOut() {
		WebController.validateElementExistence(ReUsableObjects.personIcon(), "Person Icon");
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
		WebController.wait(1);
		WebController.webClick(ReUsableObjects.signOut("Sign Out"), "Sign out");
	}
	public static void SNFSignOut() {
		WebController.validateElementExistence(avatarIconSNF,"Avatar Icon");
		WebController.webClick(avatarIconSNF,"Avatar Icon");
		WebController.wait(1);
		WebController.webClick(signOutSNF, "Sign out");
	}
	public static void validatingPersonIconPopUpAsAdmin() {
		String[] expectedEngFields= {"My Portal Manager","Edit Profile","Preferences","Followed Spaces/Content","Bookmarks"
				,"FAQ","Help","News","Manage Alerts","Manage Apps","Manage Outdated Content","Display Terms & Conditions","Portal Manager Tool"};
		
		String[] expectedGermanFields= {"Meine Portal Manager","Profil bearbeiten","Einstellungen","Gefolgte Seiten/Inhalte","Lesezeichen",
										"FAQ","Hilfe","News","Alerts Verwalten","Apps Verwalten","Outdated Content Verwalten","Display Terms & Conditions","Portal Manager Tool"};
		List<String> expectedFieldList;

			String pageTitle=WebController.getPageTitle();
			if(pageTitle.contains("Home")) {
			expectedFieldList = Arrays.asList(expectedEngFields);
			}else {
			expectedFieldList=Arrays.asList(expectedGermanFields);
			}
	    // Get actual field elements from popup
	    List<WebElement> fields = WebController.getWebElementList(fieldsList);
	    WebController.scroll_to_an_element(fieldsList);
	    for (WebElement field : fields) {
	    	
	        String actualText = field.getText().trim();
	        if (expectedFieldList.contains(actualText)) {
	            WebController.validateElementExistence(field, actualText);
	        } else {
	        	 Report.reportEvent(actualText+" field should be displayed", actualText+" field is not displayed ", "Fail", true);
	        }
	    }
	}
	public static void validatingPersonIconPopUpAsSupplier() {
		String[] expectedFields= {"My Portal Manager","Edit Profile","Preferences","Followed Spaces/Content","Bookmarks"
				,"FAQ","Help","News","Apply as Portal Manager"};
		
		String[] expectedGermanFields= {"Meine Portal Manager","Profil bearbeiten","Einstellungen","Gefolgte Seiten/Inhalte","Lesezeichen",
										"FAQ","Hilfe","News","Portal Manager Bewerbung"};
		List<String> expectedFieldList;

			String pageTitle=WebController.getPageTitle();
			if(pageTitle.contains("Home")) {
			expectedFieldList = Arrays.asList(expectedFields);
			}else {
			expectedFieldList=Arrays.asList(expectedGermanFields);
			}
	    // Get actual field elements from popup
	    List<WebElement> fields = WebController.getWebElementList(fieldsList);

	    for (WebElement field : fields) {
	        String actualText = field.getText().trim();
	        if (expectedFieldList.contains(actualText)) {
	            WebController.validateElementExistence(field, actualText);
	        } else {
	        	 Report.reportEvent(actualText+" field should be displayed", actualText+" field is not displayed ", "Fail", true);
	        }
	    }
	}
	public static void validatingPersonIconAsSupplierWithPortalManager() {
		String[] expectedFields= {"My Portal Manager","Edit Profile","Preferences","Followed Spaces/Content","Bookmarks"
				,"FAQ","Help","News","Display Terms & Conditions","Portal Manager Tool"};
		
		String[] expectedGermanFields= {"Meine Portal Manager","Profil bearbeiten","Einstellungen","Gefolgte Seiten/Inhalte","Lesezeichen",
										"FAQ","Hilfe","News","Display Terms & Conditions","Portal Manager Tool"};
		List<String> expectedFieldList;

			String pageTitle=WebController.getPageTitle();
			if(pageTitle.contains("Home")) {
			expectedFieldList = Arrays.asList(expectedFields);
			}else {
			expectedFieldList=Arrays.asList(expectedGermanFields);
			}
	    // Get actual field elements from popup
	    List<WebElement> fields = WebController.getWebElementList(fieldsList);

	    for (WebElement field : fields) {
	        String actualText = field.getText().trim();
	        if (expectedFieldList.contains(actualText)) {
	            WebController.validateElementExistence(field, actualText);
	        } else {
	        	 Report.reportEvent(actualText+" field should be displayed", actualText+" field is not displayed ", "Fail", true);
	        }
	    }
	}
}
