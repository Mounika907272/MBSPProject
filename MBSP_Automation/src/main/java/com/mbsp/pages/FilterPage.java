package com.mbsp.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class FilterPage {

	
	public static String dropdownList="xpath:=//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-r8u8y9']/li";
	public static String dropdownBF="xpath:=//div[@class='MuiBox-root css-0']//div[@class='MuiFormControl-root css-13sljp9']//p";
	public static String appListAfClick="xpath:=//div[@class='row items grid app-grid bg-image MuiBox-root css-1a6l9vn']";
	public static String dropdownAF="xpath:=(//div[@class='MuiBox-root css-0']//div[@class='MuiFormControl-root css-13sljp9']//p)[2]";
	public static String AllMyFavourities="xpath:=//li[text()='All my favourites']";
	public static String moreDetails="xpath:=(//button[text()='More Detials'])[1]";
	public static String favouritiesList="xpath:=//div[@class='content app MuiBox-root css-15jlpwh']//div[@class='MuiBox-root css-0']//*[name()='svg']";
	public static String otherApps="//div[@class='row items grid app-grid bg-image MuiBox-root css-1a6l9vn']/div/div";
	
	public static void validatingDropDown(String locator,String area) {
		try {
			
			WebController.webClick(locator, "DropDown");
	        boolean isSelected=false;
	        ArrayList<WebElement> dropdown=WebController.getWebElementList(dropdownList);
	        for (WebElement option : dropdown) {
	        	if (option.getText().contains(area)) {
                option.click();
               // WebController.enterText(dropdownList, Keys.ESCAPE);
                Report.reportEvent(area +" should be select", area +" is selected", "Pass", false);
                isSelected=true;
                break; 
	        	}
        }
	     if(!isSelected) {
	    	 Report.reportEvent(area +" should be select", area +" is not selected", "Fail", true);
	     }
		}catch(Exception e) {
			 e.printStackTrace();
		}
    }
	
	public static void selectFavouriteFilter(String locator) {
		try {
			WebElement favouriteCheckbox=WebController.getWebElement(AllMyFavourities);
	        // Check if the dropdown is already visible
	        if (!favouriteCheckbox.isDisplayed()) {
	        	 WebController.webClick(locator, "DropDown");
	        } else {
	            System.out.println("Filter dropdown is already open.");
	        }
	        WebController.validateElementExistence(locator, "All my favourities");
	        if (!favouriteCheckbox.isSelected()) {
	        	WebController.webClick(locator, "DropDown");
	        	favouriteCheckbox.click();
	        	Report.reportEvent("All my favourities option should be selectable", "All my favourities  option is selected", "Pass", false);
	        }
		}catch(Exception e) {
			Report.reportEvent("All my favourities option should be selectable", "All my favourities  option is not selected", "Fail", true);
			e.printStackTrace();
		}
    }
	
	public static void validating_More_Details() {
		WebController.validateElementExistence(moreDetails, "More details");
		WebController.webClick(moreDetails, "More details");
		//WebController.switchWindow();
	}
	public static void makingfavouriteApp() {
	//	WebController.webClick(NewApplication.titleView, "Title View");
		List<WebElement> favourite=WebController.getWebElementList(favouritiesList);
		for(WebElement fav:favourite) {
			if(fav.isEnabled()) {
				fav.click();
				Report.reportEvent("The favourite icon the app should be clickable", "The favourite icon the app is clickable", "Pass", false);
				validateFavouriteAppsAtTop();
			}else {
				WebController.wait(3);
				//fav.click();
				Report.reportEvent("The application should be unmarked from favourite list", "The application is unmarked from favourite list", "Pass", false);
			}
		}
	}
	public static void validateFavouriteAppsAtTop() {
	    List<WebElement> allApps = WebController.getWebElementList(otherApps); // your selector
	    boolean passed = true;

	    for (int i = 0; i < allApps.size(); i++) {
	        String appName = allApps.get(i).getText().trim();

	        // If app name starts with 'A' and there are favourite icons after it — FAIL
	        if (appName.toUpperCase().startsWith("A")) {
	            for (int j = i; j < allApps.size(); j++) {
	                WebElement app = allApps.get(j);
	                boolean isFavourite = !app.findElements(By.cssSelector(".favourite-icon")).isEmpty();
	                if (isFavourite) {
	                    Report.reportEvent("Favourite app should be above 'A'", "Found favourite app after 'A': " + app.getText(), "Fail", false);
	                    passed = false;
	                    break;
	                }
	            }
	            break;
	        }
	    }

	    if (passed) {
	        Report.reportEvent("Favourite apps should appear above 'A'", "All favourite apps are correctly listed at the top", "Pass", false);
	    }
	}
}
