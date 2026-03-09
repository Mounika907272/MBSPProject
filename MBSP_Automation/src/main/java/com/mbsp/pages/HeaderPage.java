package com.mbsp.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;


import com.mbsp.frameworkUtiles.ExcelUtil;
import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class HeaderPage {
	
	public static String  logo="xpath:=//div[@class='logo-image'][1]";
	//public static String  privacy="xpath:=//p[text()='Provider/Privacy']";
	//public static String closePrivacy="xpath:=//div[@class='dailog-title MuiBox-root css-0']//*[name()='svg']";
	public static String language="xpath:=(//div[@aria-haspopup=\"listbox\"])[1]";
	public static String  pageTitle="xpath:=//p[text()='Mercedes-Benz Supplier Portal']";
	public static String signIn="xpath:=//button[text()='Sign in']";
	public static String help="xpath:=//button[text()='Help and FAQ']";
	public static String register="xpath:=//button[text()='Register Here']";
	public static String sectionsList="xpath:=//div[@class='nav-header-left MuiBox-root css-0']//div[@class='MuiBox-root css-0']/p";
	public static String header="xpath:=//div[@class='header MuiBox-root css-0']";
	public static String footer="xpath:=//div[@class='footer-container MuiBox-root css-12m0k8p']";
	public static String siteNotFound="xpath:=//div[@class='site-not-found-banner MuiBox-root css-19uk1hj']";
	public static String notFoundText="xpath:=//div[@class='container-notfound MuiBox-root css-0']/h5";
	public static String notFoundText2="xpath:=//p[text()=' The page/document you have requested is either unavailable or you followed a broken link. ']";
	public static String homePageSNF="xpath:=//button[text()='Go to Homepage']";
	public static String back="xpath:=//button[text()='Back']";
	public static String menuOption="xpath:=//div[@class='nav-container MuiBox-root css-0']//div[@class='nav-header-left MuiBox-root css-0']//*[name()='svg']";
	public static String searchIcon="xpath:=//div[@class='nav-header-right MuiBox-root css-0']//*[name()='svg']";
	public static String searchInput="xpath:=//input[@placeholder='Hit Enter to see all Search Results']";	
	public static String searchResultslable="xpath:=//div[@class='results-content MuiBox-root css-0']";
	public static String searchResultList="xpath:=//div[@class='search-result-list MuiBox-root css-1e85qj8']//div[@class='card MuiBox-root css-0']";
	public static String searchResultsText="xpath:=//p[@class='MuiTypography-root MuiTypography-body1 results-count css-fyswvn']";
	public static String searchAfLog="xpath:=(//div[@class='icons-container MuiBox-root css-0']//*[name()='svg'])[2]";
	public static String bookMarks="xpath:=//button[text()='Bookmarks']";
	public static String bookMarksList="xpath:=//ul[@class='MuiList-root MuiList-padding css-12tocsb']/li";
	public static String showAllBookmarks="xpath:=//p[text()='Show all my bookmarks']";
	
	public static String harmBurgerAfLog="xpath:=//div[@class='nav-header-left MuiBox-root css-0']/*[name()='svg']";
	
	
	
	public static void validate_Nav_Bar_Sections() {
		try {
			List<WebElement> other_topics=new ArrayList<WebElement>();
			other_topics=WebController.getWebElementList(sectionsList);
			if(other_topics.size()>1) {
				for(int i=0;i<other_topics.size();i++) {
					other_topics=WebController.getWebElementList(sectionsList);
					String ele_text=other_topics.get(i).getText();
					WebController.click_Webelement(other_topics.get(i), other_topics.get(i).getText());
					WebController.wait(3);
					String title=WebController.getPageTitle();
					if(title.contains("Home")||title.contains("Procurement")||title.contains("Collaboration")||title.contains("Sustainability")||title.contains("Support")||title.contains("Mercedes-Benz Group")) {
						Report.reportEvent(ele_text+" page should be displyed", title+" page is displayed", "pass", false);
					}else Report.reportEvent(ele_text+" page should be displyed", title+" page is not displayed", "fail", true);
					WebController.navigate_back();
					
				}
			} 
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void  getPageTitle() {
		String expectedTitle="Mercedes-Benz Supplier Portal";
		String actualTitle=WebController.getElementText(pageTitle);
		if(expectedTitle.equals(actualTitle)) {
			WebController.validateElementExistence(pageTitle, expectedTitle);
			Report.reportEvent(expectedTitle + "should be avialable below Provider/Privacy& language section", actualTitle +" is avialable below Provider/Privacy& language section", "Pass", false);
		}else {
			Report.reportEvent(expectedTitle + "should be avialable below Provider/Privacy& language section", actualTitle +" is not avialable below Provider/Privacy& language section", "Fail", true);
		}
	}
	public static void navigateToBurgerMenuOption(String locator,String menu_option) {
		try {
			WebController.webClick(locator, "Burger Menu");
			WebController.wait(2);
			WebController.webClick(ReUsableObjects.burgerMenuOptions(menu_option), menu_option);
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void supplierIdNumber() {
		//
	}
	public static void validateLogin_Header() {
		String expectedTitle="Mercedes-Benz Supplier Portal";
		WebController.validateElementExistence(logo, "Logo");
		String actualTitle=WebController.getElementText(pageTitle);
		if(expectedTitle.equals(actualTitle)) {
			WebController.validateElementExistence(pageTitle, expectedTitle);
			Report.reportEvent(expectedTitle + "should be avialable below Provider/Privacy& language section", actualTitle +" is avialable below Provider/Privacy& language section", "Pass", true);
		}else {
			Report.reportEvent(expectedTitle + "should be avialable below Provider/Privacy& language section", actualTitle +" is not avialable below Provider/Privacy& language section", "Fail", true);
		}
		validate_Nav_Bar_Sections();
		search_data(searchAfLog,"Procurement");
		Login.validatePrivacyLink();
		LanguageSwitch.languageSwitch();
		navigateToBurgerMenuOption(harmBurgerAfLog,"After Sales");
		WebController.validateElementExistence(Login.userShortId, WebController.getWebElement(Login.userShortId).getText());
		WebController.validateElementExistence(Login.supplierId, WebController.getWebElement(Login.supplierId).getText());	
	}
	public static void validateHome_Header_Page() {
		try {
			String expectedTitle="Mercedes-Benz Supplier Portal";
			WebController.validateElementExistence(logo, "Logo");
			Login.validatePrivacyLink();
			LanguageSwitch.languageSwitch();
			WebController.wait(3);
			String actualTitle=WebController.getElementText(pageTitle);
			if(expectedTitle.equals(actualTitle)) {
				WebController.validateElementExistence(pageTitle, expectedTitle);
				Report.reportEvent(expectedTitle + "should be avialable below Provider/Privacy& language section", actualTitle +" is avialable below Provider/Privacy& language section", "Pass", true);
			}else {
				Report.reportEvent(expectedTitle + "should be avialable below Provider/Privacy& language section", actualTitle +" is not avialable below Provider/Privacy& language section", "Fail", true);
			}
			WebController.wait(1);
			WebController.validateElementExistence(signIn, "Sign in");
			WebController.webClick(signIn, "Sign in");
			WebController.wait(2);
			String pageTitle=WebController.getPageTitle();
			System.out.println(pageTitle);
			if(pageTitle.contains("Mercedes-Benz")) {
				Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page displayed", "Pass", false);
			}else Report.reportEvent(pageTitle+" Sign in page should be displayed", pageTitle+" page is not displayed", "Fail", true);
			WebController.wait(1);
			WebController.navigate_back();
			WebController.navigate_back();
			search_data(searchIcon,"Procurement");
			validate_Nav_Bar_Sections();
			WebController.navigate_back();
			navigateToBurgerMenuOption(menuOption,"After Sales");
			WebController.navigate_back();
			WebController.navigate_back();
			WebController.validateElementExistence(help, "Help And FAQ");
			WebController.wait(2);
			WebController.webClick(help, "Help And FAQ");
			WebController.wait(2);
			pageTitle=WebController.getPageTitle();
			System.out.println(pageTitle);
			if(pageTitle.contains("Public")) {
				Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page displayed", "Pass", false);
			}else Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page is not displayed", "Fail", true);
			WebController.navigate_back();
			WebController.validateElementExistence(register, "Register");
			WebController.webClick(register, "Register");
			WebController.wait(2);
			pageTitle=WebController.getPageTitle();
			if(pageTitle.contains("Registration")) {
				Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page displayed", "Pass", false);
			}else Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page is not displayed", "Fail", true);
			WebController.navigate_back();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void validateSiteNotFoundPage() {
		try {
		WebController.validateElementExistence(header, "Header Page");
		WebController.validateElementExistence(footer, "Footer Page");
		WebController.validateElementExistence(siteNotFound, "Site not found page");
		WebController.validateElementExistence(notFoundText, WebController.getWebElement(notFoundText).getText());
		WebController.validateElementExistence(notFoundText2, WebController.getWebElement(notFoundText2).getText());
		WebController.validateElementExistence(homePageSNF, "Home Page");
		WebController.validateElementExistence(back, "Back");
		}catch(Exception e){
			Report.reportEvent("The element should be present", "The element is not presented","Fail", true);
		}
		
	}
	public static void search_data(String locator,String search_value) {
		try {
			WebController.waitForElementTovisible(locator, 60);
			WebController.validateElementExistence(locator, "Search Icon");
			WebController.webClick(locator, "Search Icon");
			WebController.waitForElementToDisplay(searchInput, 10);
			WebController.getWebElement(searchInput).sendKeys(search_value);
			WebController.wait(2);
			WebController.enterText(searchInput, Keys.ENTER);
			WebController.validateElementExistence(searchResultslable, "Result of the search");
			WebController.wait(1);	
			WebController.navigate_back();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void validate_bookMarks() {
		List<WebElement> bookMarks=WebController.getWebElementList(bookMarksList);
		for(int i=0;i<bookMarks.size();i++) {
			WebController.validateElementExistence(bookMarks.get(i),bookMarks.get(i).getText());
		}
		WebController.validateElementExistence(showAllBookmarks, "Show all my bookmarks");
		WebController.webClick(showAllBookmarks, "Show all my bookmarks");
		WebController.wait(2);
		String pageTitle=WebController.getPageTitle();
		if(pageTitle.contains("Bookmarks")) {
			Report.reportEvent(pageTitle+"should be displayed", pageTitle+" page is displayed", "Pass", false);
		}else Report.reportEvent(pageTitle+"should be displayed", pageTitle+" page is not displayed", "Fail", true);
	}
	
}