package com.mbsp.pages;

import java.util.List;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class SocialMediaApps {

	public static String stayInfo="xpath:=//p[text()='Stay Informed']";
	public static String twitterIcon="xpath:=//a[@href=\"https://twitter.com/MercedesBenz\"]";
	public static String instaIcon="xpath:=//a[@href=\"https://www.instagram.com/mercedesbenz_careers\"]";
	public static String youIcon="xpath:=//a[@href=\"https://www.youtube.com/user/mercedesbenztv\"]";
	public static String linkIcon="xpath:=//a[@href=\"https://www.linkedin.com/company/mercedes-benz_ag\"]";
	public static String facebookIcon="xpath:=//a[@href=\"https://www.facebook.com/mercedesbenzcareers\"]";
	public static String xingIcon="xpath:=//a[@href=\"https://www.xing.com/pages/mercedes-benz-group\"]";
	public static String socialLinksList="xpath:=//div[@class='footer-social MuiBox-root css-0']/a";
	
	
	
	
	public static void getInfo() {
		WebController.validateElementExistence(stayInfo, "Stay Informed");
	}
	public static void clickScoialMedia(String element, String description) {
	    WebController.validateElementExistence(element, description);
	    WebController.webClick(element, description);
	}
	public static void clickAllScoialMedialLinks() {
	    clickScoialMedia(twitterIcon, "Twitter");
	    clickScoialMedia(instaIcon, "Instagram");
	    clickScoialMedia(youIcon, "Youtube");
	    clickScoialMedia(linkIcon,"Linked in");
	    clickScoialMedia(facebookIcon, "Facebook");
	    clickScoialMedia(xingIcon, "Xing");
	}
}
