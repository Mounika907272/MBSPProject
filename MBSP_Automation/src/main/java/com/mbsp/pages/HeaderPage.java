package com.mbsp.pages;

import java.util.List;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class HeaderPage {
	public static String  logo="xpath:=//img[@class='logo-image']";
	public static String  privacy="xpath:=//p[text()='Provider/Privacy']";
	public static String closePrivacy="xpath:=//div[@class='dailog-title MuiBox-root css-0']//*[name()='svg']";
	public static String language="xpath:=(//div[@aria-haspopup=\"listbox\"])[1]";
	public static String  pageTitle="xpath:=//p[text()='Mercedes-Benz Supplier Portal']";
	public static String signIn="xpath:=//button[text()='Sign in']";
	public static String help="xpath:=//button[text()='Help and FAQ']";
	public static String register="xpath:=//button[text()='Register Here']";
	public static String homepage="xpath:=//p[text()='Homepage']";
	public static String procurement="xpath:=//p[text()='Procurement']";
	public static String collaboration="xpath:=//p[text()='Collaboration']";
	public static String sustainability="xpath:=//p[text()='Sustainability']";
	public static String support="xpath:=//p[text()='Support']";
	public static String header="id:=j-header-wrap";
	public static String footer="xpath:=//div[@class='footer-container MuiBox-root css-0']";
	public static String siteNotFound="xpath:=//div[text()=\"Site not found...\"]";
	public static String notFoundText="xpath:=//div[@class=\"j-404-content\"]/h1";
	public static String notFoundText1="xpath:=//*[@id=\"jive-body\"]/div[2]/span";
	public static String homePageSNF="xpath:=//a[text()=\"Go to Homepage\"]";
	public static String back="xpath:=//a[text()=\" Back \"]";
	public static String harmBurger="xpath:=//div[@class='nav-container MuiBox-root css-0']//div[@class='nav-header-left MuiBox-root css-0']//*[name()='svg']";
	public static String harmBurgerAfLog="xpath:=//div[@class='user-nav-container MuiBox-root css-0']//div[@class='nav-header-left MuiBox-root css-0']//*[name()='svg']";
	public static String searchIcon="xpath:=//div[@class='nav-header-right MuiBox-root css-0']//*[name()='svg']";
	public static String searchAfLog="xpath:=//div[@class='icons-container MuiBox-root css-0']/button[3]";
	public static String searchResult="xpath:=//input[@placeholder='Hit Enter to see all Search Results']";
	public static String textFieldSearch="xpath:=//input[@placeholder='Hit Enter to see all Search Results']";	
	
	public static String supplierId="xpath:=//div[@class='user-info MuiBox-root css-0']/p[1]";
	public static String supplierNumber="xpath:=//div[@class='user-info MuiBox-root css-0']/p[2]";
	public static String supplierList="xpath:=//div[@class='user-info MuiBox-root css-0']/p";
	
	public static void isLogoPresent() {
			WebController.validateElementExistence(logo, "Logo");
	}
	public static void  privacy() {
		WebController.validateElementExistence(privacy, "Provider/Privacy");
		WebController.webClick(privacy, "Provider/Privacy");
	}
	public static void language() {
		WebController.validateElementExistence(language, "Language");
		WebController.webClick(language, "Language");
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
	public static void harmBurgerSign() {
		WebController.validateElementExistence(harmBurgerAfLog, "HarmBurger");
		WebController.webClick(harmBurgerAfLog, "HarmBurger");
	}
	public static void searchIcon() {
		WebController.validateElementExistence(searchAfLog, "SearchIcon");
		WebController.webClick(searchAfLog, "searchIcon");
		WebController.wait(2);
		WebController.getWebElement(textFieldSearch).sendKeys("PRocurement");
		WebController.enterText(textFieldSearch, Keys.ENTER);
		WebController.navigate_back();
	}
	public static void  signIn() {
		WebController.validateElementExistence(signIn, "Sign in");
		WebController.webClick(signIn, "Sign in");
		WebController.navigate_back();
	}
	public static void  help() {
		WebController.validateElementExistence(help, "Help");
		WebController.webClick(help, "Help");
		WebController.navigate_back();
	}
	public static void  register() {
		WebController.validateElementExistence(register, "Register");
		WebController.webClick(register, "Register");
		WebController.navigate_back();
		
	}
	public static void sections() {
		WebController.validateElementExistence(homepage, "Homepage");
		WebController.validateElementExistence(procurement, "Procurement");
		WebController.validateElementExistence(collaboration, "Collaboration");
		WebController.validateElementExistence(sustainability, "Sustainability");
		WebController.validateElementExistence(support, "support");
	}
	public static void profileMenu() {
		WebController.validateElementExistence(ReUsableObjects.personIcon(), "Person Icon");
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
	}
	public static void supplierIdNumber() {
		//WebController.validateElementExistence(supplierId, "Supplier Id");
		//WebController.validateElementExistence(supplierNumber, "Supplier Number");
		List<WebElement> supplier=WebController.getWebElementList(supplierList);
		for(int i=0;i<supplier.size();i++ ) {
			WebController.validateElementExistence(supplier.get(i), WebController.getElementText(supplier.get(i)));
		}
		
	}
	public static void validateHome_Header_Page() {
		try {
			String expectedTitle="Mercedes-Benz Supplier Portal";
			WebController.validateElementExistence(logo, "Logo");
			Login.validatePrivacyLink();
			LanguageSwitch.languageSwitch();
			WebController.wait(2);
			String actualTitle=WebController.getElementText(pageTitle);
			if(expectedTitle.equals(actualTitle)) {
				WebController.validateElementExistence(pageTitle, expectedTitle);
				Report.reportEvent(expectedTitle + "should be avialable below Provider/Privacy& language section", actualTitle +" is avialable below Provider/Privacy& language section", "Pass", true);
			}else {
				Report.reportEvent(expectedTitle + "should be avialable below Provider/Privacy& language section", actualTitle +" is not avialable below Provider/Privacy& language section", "Fail", true);
			}
			WebController.validateElementExistence(signIn, "Sign in");
			WebController.webClick(signIn, "Sign in");
			WebController.wait(1);
			WebController.navigate_back();
			WebController.wait(1);
			WebController.validateElementExistence(harmBurger, "HarmBurger");
			WebController.waitForElementToDisplay(harmBurger, 1);
			WebController.webClick(harmBurger, "HarmBurger");
			WebController.validateElementExistence(searchIcon, "SearchIcon");
			WebController.webClick(searchIcon, "searchIcon");
			WebController.wait(2);
			WebController.getWebElement(textFieldSearch).sendKeys("PRocurement");
			WebController.enterText(textFieldSearch, Keys.ENTER);
			WebController.navigate_back();
			sections();
			WebController.validateElementExistence(help, "Help And FAQ");
			WebController.webClick(help, "Help And FAQ");
			WebController.navigate_back();
			WebController.validateElementExistence(register, "Register");
			WebController.webClick(register, "Register");
			WebController.navigate_back();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void validateSiteNotFoundPage() {
		WebController.validateElementExistence(header, "Header Page");
		WebController.scroll_to_an_element(footer);
		WebController.validateElementExistence(footer, "Footer Page");
		WebController.scroll_to_an_element(siteNotFound);
		WebController.validateElementExistence(siteNotFound, "Site not found image");
		String text=WebController.getWebElement(notFoundText).getText();
		WebController.validateElementExistence(notFoundText, text);
		String text1=WebController.getWebElement(notFoundText1).getText();
		WebController.validateElementExistence(notFoundText, text1);
		WebController.webClick(homePageSNF, "Home Page");
		WebController.navigate_back();
		WebController.webClick(back, "Back");
		WebController.navigate_forward();
		
	}
	
}