package com.mbsp.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class FooterPage {
	
	public static String OT="xpath:=//p[text()=\"Other Topics\"]";
	public static String otherTopics="xpath:=//p[contains(@class, 'topics-item') and ancestor::div[preceding-sibling::p[contains(text(), 'Other Topics')]]]";
	public static String application="xpath:=//p[text()='Applications']";
	public static String procurement="xpath:=//p[text()='Procurement']";
	public static String collaboration="xpath:=//p[text()='Collaboration']";
	public static String services="xpath:=//p[text()='Services']";
	public static String support="xpath:=//p[text()='Support']";
	public static String downloads="xpath:=//p[text()='Downloads']";
	public static String about="xpath:=//p[text()=\"About\"]";
	public static String aboutMessage="xpath:=(//p[@class='MuiTypography-root MuiTypography-body1 topics-item-desc css-9l3uo3'])[3]";
	public static String english="xpath:=//p[text()=\"English\"]";
	public static String providerInfo="xpath:=//p[text()=\"Provider\"]";
	public static String legalNotice="xpath:=//p[text()=\"Legal Notice\"]";
	public static String cookies="xpath:=//p[text()=\"Cookies\"]";
	public static String privacyState="xpath:=//p[text()=\"Privacy Statement\"]";
	public static String userCounts="xpath:=//p[text()=\"User Counts\"]";
	public static String registeredUsers="xpath:=//p[text()=\"Registered Users\"]";
	public static String activeUsers="xpath:=//p[text()=\"Active Users\"]";
	
	public static void getTopic() {
		WebController.validateElementExistence(OT, "Other Topics");
	}
	public static void app() {
		WebController.validateElementExistence(application, "Application");
		WebController.webClick(application, "Application");
	}
	public static void procure() {
		WebController.validateElementExistence(procurement, "Application");
		WebController.webClick(procurement, "Procurement");
	}
	public static void collab() {
		WebController.validateElementExistence(collaboration, "Collaboration");
		WebController.webClick(collaboration, "Collaboration");
	}
	public static  void getServices() {
		WebController.validateElementExistence(services, "Services");
	}
	public static void supp() {
		WebController.validateElementExistence(support, "Support");
		WebController.webClick(support, "Support");
	}
	public static void downloads() {
		WebController.validateElementExistence(downloads, "Downloads");
		WebController.webClick(downloads, "Downloads");
	}
	public static void about() {
		WebController.validateBorderColor(about, "About text");
		WebController.validateElementExistence(aboutMessage, "About Message");
		
	}
	public static void providerInfo() {
		WebController.validateElementExistence(providerInfo, "Provider");
	}
	public static void legalNotice() {
		WebController.validateElementExistence(legalNotice, "Legal Notice");
	}
	public static void cookies() {
		WebController.validateElementExistence(cookies, "Cookies");
	}
	public static void privacyStatement() {
		WebController.validateElementExistence(privacyState, "Privacy Statement");
	}
	public static void userCounts() {
		WebController.validateElementExistence(userCounts, "User Counts");
		WebController.validateElementExistence(registeredUsers, "Registered Users");
		WebController.validateElementExistence(activeUsers, "Active Users");
	
	}
	/*public static void vaidate_other_topics() {
		
			// WebController.validateElementExistence(OT, "Other Topics");
		      //  WebController.scroll_to_an_element(OT);
		        // Get the list size once to avoid stale element issues
		        int topicCount = WebController.getWebElementList(otherTopics).size();

		        if (topicCount > 0) {
		            for (int i = 0; i < topicCount; i++) {
		                // Re-locate the element in each loop iteration to avoid stale reference
		                WebElement topicElement = WebController.getWebElementList(otherTopics).get(i);
		                String elementText = topicElement.getText();
		                System.out.println(elementText);
		                // Click the element
		                WebController.click_Webelement(topicElement, elementText);

		                // Use explicit wait instead of hard-coded sleep
		                WebController.jsWaitForPageToLoad(10);

		                // Get the page title after clicking
		                String pageTitle = WebController.getPageTitle();

		                // Validate the page title
		                if (pageTitle.contains("Applications") || pageTitle.contains("Procurement") ||
		                    pageTitle.contains("Collaboration") || pageTitle.contains("supplier")) {
		                    Report.reportEvent(elementText + " page should be displayed", 
		                                       pageTitle + " page is displayed", 
		                                       "pass", false);
		                } else {
		                    Report.reportEvent(elementText + " page should be displayed", 
		                                       pageTitle + " page is not displayed", 
		                                       "fail", true);
		                }

		                // Navigate back to the original page
		                WebController.navigate_back();

		                // Add a small wait to ensure the page is loaded before proceeding
		                WebController.jsWaitForPageToLoad(5);
		            }
		        } else {
		            Report.reportEvent("Other Topics section should have elements", 
		                               "No elements found in Other Topics section", 
		                               "fail", true);
		        }   
		}    */
	
	
}

