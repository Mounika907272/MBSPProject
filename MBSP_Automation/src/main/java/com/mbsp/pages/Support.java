package com.mbsp.pages;

import com.mbsp.frameworkUtiles.WebController;

public class Support {

	public static String support="xpath:=(//p[text()='Support'])[1]";
	public static String supportText="xpath:=//p[text()='Welcome to the support area']";
	public static String searchBar="xpath:=//input[@placeholder='Start typing...']";
	
	
	public static void ValidatingSupportPage() {
		WebController.validateElementExistence(support, "Support");
		WebController.webClick(support, "Support");
		WebController.validateElementExistence(supportText, "Support Text");
		
	}
}
