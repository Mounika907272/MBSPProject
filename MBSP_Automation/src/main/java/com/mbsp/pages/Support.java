package com.mbsp.pages;


import com.mbsp.frameworkUtiles.ExcelUtil;
import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class Support {
	public static String support="xpath:=(//p[text()='Support'])[1]";
	public static String supportText="xpath:=//p[text()='Welcome to the support area']";
	public static String searchBar="xpath:=//input[@placeholder='Start typing...']";
	public static String searchActiveInput="xpath:=//div[@class='search-result-list MuiBox-root css-ft9ciy']";
	
	public static void ValidatingSupportPage() {
		WebController.validateElementExistence(support, "Support");
		WebController.webClick(support, "Support");
		WebController.validateElementExistence(supportText, "Support Text");
		WebController.enterText(searchBar, "support", "Search input");
		String fieldNameVal =  WebController.getWebElement(searchActiveInput).getAttribute("value");
		if(fieldNameVal.equalsIgnoreCase("support")){
			Report.reportEvent("Input field should be editable", "We are ABLE to enter text into the input field", "pass", false);
		}else{
			Report.reportEvent("Input field should be editable", "We are  NOT ABLE to enter text into the input field", "fail", true);
		}
	}
}
