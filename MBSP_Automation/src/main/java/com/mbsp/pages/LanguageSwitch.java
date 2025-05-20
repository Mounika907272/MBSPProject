package com.mbsp.pages;

import org.openqa.selenium.Keys;

import com.mbsp.frameworkUtiles.Report;

/*import com.mbsp.frameworkUtiles.WebController;

public class LanguageSwitch {

	public static String language="xpath:=//div[contains(text(), \"English\")]"
			+ "";
	
	public static void languageSwitch() {
		WebController.webClick(language, "Language");;
		WebController.wait(5);
		WebController.dropdownSelect(language,"English");	
	}
}*/


import com.mbsp.frameworkUtiles.WebController;

public class LanguageSwitch {

	public static String language_drp="xpath:=//div[contains(@class, 'language MuiBox-root')]/descendant::*[@role='combobox']";
	public static String language_link="xpath:=//li[@role='option' and @aria-selected='false']";
	public static String languageDE_Selected = "xpath:=//p[text()='Startseite']";
	public static String languageEN_Selected = "xpath:=//p[text()='Homepage']";
	public static String UrlDE_Selected="xpath:=(//p[text()='Einkauf'])[1]";
	public static String UrlEN_Selected="xpath:=(//p[text()='Procurement'])[1]";
	public static String ENLan="xpath:=//div[text()='English']";

    public static void languageSwitch() {
    	WebController.waitForElementTovisible(language_drp, 3);
		WebController.validateElementExistence(language_drp, "Language Switch");
		WebController.wait(1);	
			try {
			WebController.validateElementExistence(language_drp, "Language dropdown");
			WebController.webClick(language_drp, "Language switch");
			//WebController.enterText(language_drp, Keys.ENTER);
			WebController.wait(1);
			if(WebController.getWebElement(ENLan).isDisplayed()) {
			Report.reportEvent("The English language should be validate", "The English language is validtaed", "Pass", false);
			}else
				Report.reportEvent("The English language should be validate", "The English language is not validtaed", "Fail", true);
			WebController.webClick(language_link, WebController.getElementText(language_link));
			WebController.wait(1);			
			if(languageEN_Selected.contains("Homepage")) {
				Report.reportEvent("Site language should be changed to Deutsch", "Site language is changed to Deutsch", "pass", false);
			}else Report.reportEvent("Site language should be changed to Deutsch", "Site language is not changed to Deutsch", "fail", true);
			WebController.wait(5);
			//WebController.validateElementExistence(UrlDE_Selected, "Einkauf");
			WebController.webClick(UrlDE_Selected, "Einkauf");
			String currentURLDE = WebController.Getcurrenturl();
			System.out.println(currentURLDE);
			if(currentURLDE.contains("einkauf")) {
				Report.reportEvent("Site URL should be changed to Deutsch", "Site URL is: "+currentURLDE +" changed to Deutsch", "pass", false);
			}else Report.reportEvent("Site URL should be changed to Deutsch", "Site URL is: "+currentURLDE +" not changed to Deutsch", "fail", true);
			String pageTitleDE=WebController.getPageTitle();
			System.out.println(pageTitleDE);
			if(pageTitleDE.contains("Einkauf")) {
				Report.reportEvent("Site page title should be changed to Deutsch", "Site page title is: "+pageTitleDE +" changed to Deutsch", "pass", false);
			}else Report.reportEvent("Site page title should be changed to Deutsch", "Site page title is: "+pageTitleDE +" not changed to Deutsch", "fail", true);
			WebController.wait(2);
			WebController.webClick(language_drp, "Language switch");
		//	WebController.enterText(language_drp, Keys.ENTER);
			WebController.wait(2);
			WebController.webClick(language_link, WebController.getElementText(language_link));
			WebController.wait(2);
			if(languageDE_Selected.contains("Startseite")) {
				Report.reportEvent("Site language should be changed from Deutsch to English", "Site language is changed to English", "pass", false);
			}else Report.reportEvent("Site language should be changed Deutsch to English", "Site language is not changed to English", "fail", true);
			WebController.wait(2);
			WebController.webClick(UrlEN_Selected, "Procurement");
			String currentURLEN = WebController.Getcurrenturl();
			if(currentURLEN.contains("procurement")) {
				Report.reportEvent("Site URL should be changed from Deutsch to English", "Site URL is: "+currentURLEN +" changed to English", "pass", false);
			}else Report.reportEvent("Site URL should be changed to Deutsch", "Site URL is: "+currentURLEN+"  not changed to English", "fail", true);
			String pageTitleEN=WebController.getPageTitle();
			if(pageTitleEN.contains("Procurement")) {
				Report.reportEvent("Site page title should be changed from Deutsch to English", "Site page title is: "+ pageTitleEN+" changed to English", "pass", false);
			}else Report.reportEvent("Site page title should be changed to Deutsch", "Site page title is: "+ pageTitleEN+" not changed to English", "fail", true);
			WebController.navigate_back();
	}catch(Exception e) {
 
		}
    
    }
}

