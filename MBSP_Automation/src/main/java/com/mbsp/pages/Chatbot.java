package com.mbsp.pages;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class Chatbot {
	
	public static String chatboatIcon="xpath:=//div[@aria-label='open chat']";
	public static String chatWindow="xpath:=//div[@class='rcb-chat-window']";
	public static String mercedesIcon="xpath:=//div[@class='rcb-bot-avatar']";
	public static String titleWindow="xpath:=//div[text()='FAQ Bot']";
	public static String chatbotMsgEntry="xpath:=//div[@class='rcb-bot-message rcb-bot-message-entry']";
	public static String search="xpath:=//textarea[@placeholder='Type your message...']";
	public static String emojiIcon="xpath:=//span[@class='rcb-emoji-icon-enabled']";
	public static String sendButton="xpath:=//span[@class='rcb-send-icon']";
	public static String history="xpath:=//div[@class='rcb-view-history-button']";
	public static String helpOptions="xpath:=(//div[@class='rcb-options-container '])[2]/div";
	public static String SnowTicket="xpath:=//div[text()='Raise SNOW ticket']";
	public static String snowTicketMsg="xpath:=//div[contains(text(),'Our support')]";
	public static String linkOfThePage="xpath:=//div[@class='chat-link MuiBox-root css-eg2c7k']";
	
	
	public static void  validating_Chatbot() {
		
		 String originalWindow = WebController._controller.getWindowHandle();
	     Set<String> oldWindowsSet =WebController._controller.getWindowHandles();
	     
		WebController.validateElementExistence(chatboatIcon, "Chatboat Icon");
		WebController.webClick(chatboatIcon, "Open chat window");
		WebController.waitForElementTovisible(chatWindow, 2);
		WebElement window=WebController.getWebElement(chatWindow);
		if(window.isDisplayed()) {
			Report.reportEvent("Chat window should open", "Chat window is opened successfully.", "pass", false);
		}else {
			Report.reportEvent("Chat window should open", "Chat window is not opened successfully.", "fail", true);
		}
		//validating the attributes of the window
		WebController.validateElementExistence(mercedesIcon, "Mercedes Icon");
		WebController.validateElementExistence(titleWindow, "Title of the chatboat");
	//	WebController.validateElementExistence(history, "Load Chat History");
		WebController.validateElementExistence(chatbotMsgEntry, "Welcome message of the chatboat");
		
		WebController.validateElementExistence(search, "Search field");
		WebController.validateElementExistence(emojiIcon, "Emoji Icon");
		WebController.validateElementExistence(sendButton, "Send button");
		
		//Search
		WebController.enterText(search, "Hi", "Chat input field");
		WebController.webClick(sendButton, "Send message");
		WebController.waitForElementTovisible(ReUsableObjects.chatbotButtons("Pages"), 2);
		WebController.webClick(ReUsableObjects.chatbotButtons("Pages"), "Pages");
		WebController.validateElementExistence(chatbotMsgEntry, "Entry");
		WebController.enterText(search, "Collaboration", "Collaboration page");
		WebController.webClick(sendButton, "Send message");
		WebController.waitForElementToClickable(linkOfThePage, 3);
		Set<String> newWindowsSet = WebController._controller.getWindowHandles();
		WebController.webClick(linkOfThePage, "Page link");
		 if (newWindowsSet.size() > oldWindowsSet.size()) {
			  System.out.println("A new tab has opened.");
	            newWindowsSet.removeAll(oldWindowsSet);
	            String newTabHandle = newWindowsSet.iterator().next();
	            WebController._controller.switchTo().window(newTabHandle);
	            System.out.println("New Tab Title: " + WebController._controller.getTitle());
	            Report.reportEvent("Collaboration page should be open in new tab", "Collaboration page is opened in new tab", "Pass", false);
		 } else {
        	 Report.reportEvent("Collaboration page should be open in new tab", "Collaboration page is not opened in new tab", "Fail", true);
        }
		 WebController._controller.switchTo().window(originalWindow);
		
		
		
		WebController.enterText(search, "Hi", "Chat input field");
		WebController.webClick(sendButton, "Send message");
		WebController.wait(3);
		WebController.validateElementExistence(chatbotMsgEntry, "Entry");
		WebController.waitForElementTovisible(ReUsableObjects.chatbotButtons("Documents"), 2);
		WebController.webClick(ReUsableObjects.chatbotButtons("Documents"), "Document");
		WebController.validateElementExistence(chatbotMsgEntry, "Entry");
		WebController.enterText(search, "3305", "3305 document");
		WebController.webClick(sendButton, "Send message");
		WebController.waitForElementToClickable(linkOfThePage, 3);
		WebController.webClick(linkOfThePage, "Document link");
		
		WebController.enterText(search, "Hi", "Chat input field");
		WebController.webClick(sendButton, "Send message");
		WebController.waitForElementTovisible(ReUsableObjects.chatbotButtons("Help"), 2);
		WebController.webClick(ReUsableObjects.chatbotButtons("Help"), "Help");
		WebController.validateElementExistence(chatbotMsgEntry, "Entry");
		getHelpOptions("Missing portal Manager");
		WebController.webClick(SnowTicket, "Snow Ticket");
		WebController.enterText(search, "mounika", "Name of the user");
		WebController.webClick(sendButton, "Send message");
		WebController.enterText(search, "mounika@123", "Email of the user");
		WebController.webClick(sendButton, "Send message");
		WebController.enterText(search, "12345678", "Supplier Id");
		WebController.webClick(sendButton, "Send message");
		WebController.enterText(search, "For my supplier id i need portal managers", "Ticket description");
		WebController.webClick(sendButton, "Send message");
		WebController.validateElementExistence(snowTicketMsg, "Snow ticket success message");
		
		
		
		
	}
	public static void getHelpOptions(String field_text) {
		List<WebElement> options=WebController.getWebElementList(helpOptions);
		 boolean matchFound = false;
		for(WebElement option: options) {
			String opText=option.getText().trim();
			if(opText.equalsIgnoreCase(field_text)) {
				option.click();
				Report.reportEvent(opText+" should be clciked", opText+" is clciked","pass", false);
				matchFound=true;
				break;
			}
		}
		if (!matchFound) {
	        Report.reportEvent(field_text + " option should be present",
	                           field_text + " option was NOT found in help options",
	                           "fail", true);
	    }
		
	}

}
