package com.mbsp.pages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class FilterPage {

	
	public static String dropdownList="xpath:=//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-ubifyk']/li";
	public static String dropdownBF="xpath:=//div[@class='select-render-container MuiBox-root css-0']/p";
	public static String dropdownAF="xpath:=(//div[@class='select-render-container MuiBox-root css-0'])[2]";
	//public static String AllMyFavourities="xpath:=//li[text()='All my favourites']";
	
	public static String favouritiesLineList="xpath:=//div[@class='MuiBox-root css-0']//*[name()='svg' and @aria-label]";
	public static String favouritiesTitleList="xpath:=//div[@class='MuiBox-root css-0' and @aria-label]//*[name()='svg']";
	public static String appList="xpath:=//h1[@class='MuiTypography-root MuiTypography-h1 ttl css-1x3016i']";
	public static String lineAppList="xpath:=(//p[@class='MuiTypography-root MuiTypography-body1 css-fyswvn'])[position() <=5]";
	public static String appListAfClick="xpath:=//div[@class='row items grid app-grid bg-image MuiBox-root css-1a6l9vn']";
	public static String moreDetailsList="xpath:=//button[text()='More Details']";
	public static String requestAccessList="xpath:=//button[text()='Request Access']";
	public static String waitingForConfirmationList="xpath:=//button[text()='Waiting for Confirmation']";
	public static String accessPopup="xpath:=(//div[@class='MuiDialogContent-root css-1nbx5hx'])[2]";
	public static String listOfportalManagers="xpath:=//strong[text()='List of your Portal Managers.']";
	public static String closePopupReq="xpath:=(//div[@class='dailog-title MuiBox-root css-0']//*[name()='svg'])[2]";
	public static String aliceErrorMsg="xpath:=//span[@class='MuiBox-root css-1n6ilbi']";
	
	
	public static void validatingDropDown(String optionsList,String locator,String area) {
		try {
			WebElement dropdown=WebController.getWebElement(locator);
	        // Check if the dropdown is already visible
	        if (!dropdown.isDisplayed()) {
	        	 WebController.webClick(locator, "DropDown");
	        } else {
	            System.out.println("Filter dropdown is already open.");
	        }
	        WebController.webClick(locator, "DropDown");
	        boolean isSelected=false;
	        ArrayList<WebElement> dropdownOptions= WebController.getWebElementList(optionsList);;
	        for (WebElement option : dropdownOptions) {
	        	if (option.getText().contains(area)) {
	        		option.click();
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
	/*public static void validatingRequestAccess() {
	    List<WebElement> requestAccess = WebController.getWebElementList(requestAccessList);

	    for (int i = 0; i < requestAccess.size(); i++) {

	        try {
	            List<WebElement> refreshReqAccess = WebController.getWebElementList(requestAccessList);

	            // CLICK
	            refreshReqAccess.get(i).click();

	           WebController.waitForElementTovisible(aliceErrorMsg, 1);

	            // --------------------------------------------------------------------
	            // 1️⃣ FIRST — Check if ERROR message becomes visible
	            // --------------------------------------------------------------------
	            try {
	                
	            	WebElement errorMsg = WebController.getWebElement(aliceErrorMsg);
	                String msg = errorMsg.getText();
	                System.out.println("Error appeared: " + msg);

	                if (msg.toLowerCase().contains("openid connect")) {
	                    Report.reportEvent("Critical error should not appear",
	                            "OpenID Connect error displayed: " + msg,
	                            "fail", true);
	                } else {
	                    Report.reportEvent(msg + " error should display",
	                            msg + " error is displayed",
	                            "pass", false);
	                }

	                continue;   // Skip popup logic since error occurred
	            }
	            catch (Exception noErrorFound) {
	                // No error → move to popup
	            }

	            // --------------------------------------------------------------------
	            // 2️⃣ SECOND — Check POPUP only if no error found
	            // --------------------------------------------------------------------

	           

	            // POPUP LOGIC (same as your old code)
	            WebController.validateElementExistence(accessPopup, "Request access popup");

	            String originalWindow = WebController._controller.getWindowHandle();
	            Set<String> oldWindows = WebController._controller.getWindowHandles();

	            WebElement portalManagers = WebController.getWebElement(listOfportalManagers);

	            if (portalManagers.isDisplayed()) {

	                WebController.validateElementExistence(listOfportalManagers, "List of portal Managers");
	                WebController.webClick(listOfportalManagers, "List of portal Managers");

	                Set<String> newWindows = WebController._controller.getWindowHandles();

	                if (newWindows.size() > oldWindows.size()) {

	                    newWindows.removeAll(oldWindows);
	                    String newTab = newWindows.iterator().next();

	                    WebController._controller.switchTo().window(newTab);
	                    WebController.wait(2);

	                    String pageTitle = WebController._controller.getTitle();
	                    Report.reportEvent(pageTitle + " tab should open",
	                            pageTitle + " tab is opened",
	                            "pass", true);

	                    WebController._controller.close();
	                    WebController._controller.switchTo().window(originalWindow);
	                }
	                
	                WebController.webClick(closePopupReq, "Close the popup for Request access");

	            } else {
	                Report.reportEvent("The request access popup should open",
                            "The rquest access popup is not open",
                            "fail", true);
	            }

	        } catch (Exception e) {
	           System.out.println(e.getMessage());
	        }
	        
	    }
	}*/
	public static void validatingRequestAccess() {

	    List<WebElement> requestAccessButtons = WebController.getWebElementList(requestAccessList);

	    for (int i = 0; i < requestAccessButtons.size(); i++) {

	        try {

	            // Refresh elements to avoid stale element exception
	            List<WebElement> refreshedButtons = WebController.getWebElementList(requestAccessList);
	            WebElement currentButton = refreshedButtons.get(i);

	            String appName = currentButton.getText();
	            currentButton.click();

	            // Wait for either error OR popup
	            WebController.wait(2);

	            // =====================================================
	            // 1️⃣ CHECK IF ERROR MESSAGE APPEARS
	            // =====================================================
	            try {
	                WebElement errorMsg = WebController.getWebElement(aliceErrorMsg);

	                if (errorMsg.isDisplayed()) {

	                    /*String message = errorMsg.getText();

	                    if (message.toLowerCase().contains("Entity not found")) {
	                        Report.reportEvent(
	                                "Entity not found error should NOT appear",
	                                "Entity not found error displayed: " + message,
	                                "fail", true);
	                    } else {
	                        Report.reportEvent(
	                                "Error message validation",
	                                "Error displayed: " + message,
	                                "pass", true);
	                    }*/
	                	Report.reportEvent(appName + " application the error message should not be appear", appName +" application the error message is displayed", "Fail", true);

	                    continue; // Skip further validation if error appears
	                }

	            } catch (Exception e) {
	                // No error found → continue to popup validation
	            }

	            // =====================================================
	            // 2️⃣ VALIDATE POPUP IS DISPLAYED
	            // =====================================================
	            WebElement popup = WebController.getWebElement(accessPopup);

	            if (popup.isDisplayed()) {

	                Report.reportEvent(
	                        "Request Access popup should appear",
	                        "Request Access popup is displayed",
	                        "pass", true);

	                // Close popup
	                WebController.webClick(closePopupReq, "Close Request Access Popup");

	                WebController.wait(5);

	                // =====================================================
	                // 3️⃣ VALIDATE BUTTON TEXT CHANGED
	                // =====================================================
	                List<WebElement> updatedButtons = WebController.getWebElementList(waitingForConfirmationList);
	                String updatedText = updatedButtons.get(i).getText();

	                if (updatedText.equalsIgnoreCase("Waiting for confirmation")) {

	                    Report.reportEvent(
	                            "Button text should change to Waiting for confirmation",
	                            "Button text successfully changed to: " + updatedText,
	                            "pass", true);

	                } else {

	                    Report.reportEvent(
	                            "Button text should change to Waiting for confirmation",
	                            "Button text did NOT change. Current text: " + updatedText,
	                            "fail", true);
	                }

	            } else {

	                Report.reportEvent(
	                        "Request Access popup should appear",
	                        "Request Access popup did NOT appear",
	                        "fail", true);
	            }

	        } catch (Exception e) {
	            System.out.println("Exception occurred: " + e.getMessage());
	        }
	    }
	}


	public static void validating_More_Details() {
	    List<WebElement> details = WebController.getWebElementList(moreDetailsList);

	    for (int i = 0; i < details.size(); i++) {
	        try {
	            List<WebElement> updatedDetails = WebController.getWebElementList(moreDetailsList);
	            WebElement currentLink = updatedDetails.get(i);

	            currentLink.click();
	            WebController.wait(2); // wait for page to load

	            // Validate the current page title or some other identifier
	            String pageTitle = WebController._controller.getTitle();
	            Report.reportEvent("More Details of the " + pageTitle + " page should be open",
	                               "More Details of the " + pageTitle + " page is opened", "pass", true);

	            // Navigate back to the original page to continue validation for other links
	            WebController._controller.navigate().back();
	            WebController.wait(2); // wait for the page to reload
	        } catch (Exception e) {
	            Report.reportEvent("More Details Validation", "Exception at index " + i + ": " + e.getMessage(), "fail", true);
	        }
	    }
	}

	
	/*public static void selectFavouriteFilter(String locator) {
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
    }*/
	public static void markUnmarkfavouriteAppTitleView(String appListLocator) {
		Set<String> processedApps = new HashSet<>();
		List<String> favouriteApps = new ArrayList<>();
		List<String> nonFavouriteApps = new ArrayList<>();

		while (true) {
		    // Re-fetch latest icon and app lists
		    WebController.waitForElementToClickable(favouritiesTitleList, 5);
		    List<WebElement> favouriteIcons = WebController.getWebElementList(favouritiesTitleList);
		    List<WebElement> appElements = WebController.getWebElementList(appListLocator);

		    boolean anyNewAppProcessed = false;

		    for (int i = 0; i < favouriteIcons.size(); i++) {
		        try {
		            WebElement favIcon = favouriteIcons.get(i);
		            WebElement appElement = appElements.get(i);
		            String appName = appElement.getText().trim();

		            // Skip if already processed
		            if (processedApps.contains(appName)) continue;

		            WebElement parentDiv = favIcon.findElement(By.xpath("ancestor::div[contains(@class,'MuiBox-root') and @aria-label]"));
		            String ariaLabel = parentDiv.getAttribute("aria-label");
		            
		            System.out.println("App: " + appName + ", Aria: " + ariaLabel);

		            if (ariaLabel != null && ariaLabel.contains("Remove from favourites")) {
		                favIcon.click();
		                nonFavouriteApps.add(appName);
		                Report.reportEvent(
		                    appName + " should be unmarked from favourite list",
		                    appName + " is unmarked from the favourite list",
		                    "Pass", false
		                );
		                String ariaColor=parentDiv.getCssValue("color");
		                System.out.println(ariaColor);
		                if (ariaColor.equals("rgba(255, 255, 255, 1)")) {
		                    Report.reportEvent(appName+" of favourite icon should be filled with white color.", appName+" of favourite icon is  filled with white color.", "Pass", false);
		                } else {
		                	 Report.reportEvent(appName+" of favourite icon should be filled with white color.", appName+" of favourite icon is not filled with white color.", "Fail", true);
		                }
		                
		            } else if (ariaLabel != null && ariaLabel.contains("Add to favourites")) {
		                favIcon.click();
		                favouriteApps.add(appName);
		                Report.reportEvent(
		                    appName + " should be marked as favourite",
		                    appName + " is marked as favourite",
		                    "Pass", false
		                );
		                String ariaColor1=parentDiv.getCssValue("color");
		                System.out.println(ariaColor1);
		                if (ariaColor1.equals("rgba(255, 255, 255, 1)")) {
		                    Report.reportEvent(appName+" of favourite icon should be filled with blue color.", appName+" of favourite icon is  filled with blue color.", "Pass", false);
		                } else {
		                	 Report.reportEvent(appName+" of favourite icon should be filled with blue color.", appName+" of favourite icon is not filled with blue color.", "Fail", true);
		                }
		            }

		            processedApps.add(appName);
		            anyNewAppProcessed = true;
		            WebController.wait(1);

		        } catch (Exception e) {
		            System.out.println("Error processing app at index " + i + ": " + e.getMessage());
		        }
		    }

		    // If no new apps were processed in this cycle, exit the loop
		    if (!anyNewAppProcessed) break;
		}
		 // 🆕 Refetch updated app list after all clicks
	    List<WebElement> updatedAppElements = WebController.getWebElementList(appListLocator);

	    // Build actual order
	    List<String> actualOrder = new ArrayList<>();
	    for (WebElement element : updatedAppElements) {
	        actualOrder.add(element.getText().trim());
	        System.out.println(actualOrder);	
	    }
	       
	    // Build expected order
	    List<String> expectedOrder = new ArrayList<>(favouriteApps);
	    List<String> sortedNonFavourites = new ArrayList<>(nonFavouriteApps);
	    Collections.sort(sortedNonFavourites, String.CASE_INSENSITIVE_ORDER);
	    expectedOrder.addAll(sortedNonFavourites);

	    // Compare and report
	    if (actualOrder.equals(expectedOrder)) {
	        Report.reportEvent(
	            "App order validation",
	            "Favourite apps are at top and remaining are sorted alphabetically",
	            "Pass", false
	        );
	    } else {
	        Report.reportEvent(
	            "App order validation",
	            "App order is incorrect.\nExpected: " + expectedOrder + "\nActual: " + actualOrder,
	            "Fail", true
	        );
	    }

	}
	public static void markUnmarkfavouriteAppLineView(String appListLocator) {
		Set<String> processedApps = new HashSet<>();
		List<String> favouriteApps = new ArrayList<>();
		List<String> nonFavouriteApps = new ArrayList<>();

		while (true) {
		    // Re-fetch latest icon and app lists
		    WebController.waitForElementToClickable(favouritiesLineList, 5);
		    List<WebElement> favouriteIcons = WebController.getWebElementList(favouritiesLineList);
		    List<WebElement> appElements = WebController.getWebElementList(appListLocator);

		    boolean anyNewAppProcessed = false;

		    for (int i = 0; i < favouriteIcons.size(); i++) {
		        try {
		            WebElement favIcon = favouriteIcons.get(i);
		            WebElement appElement = appElements.get(i);
		            String appName = appElement.getText().trim();

		            // Skip if already processed
		            if (processedApps.contains(appName)) continue;

		           // WebElement parentDiv = favIcon.findElement(By.xpath("ancestor::div[contains(@class,'MuiBox-root') and @aria-label]"));
		            String ariaLabel = favIcon.getAttribute("aria-label");

		            System.out.println("App: " + appName + ", Aria: " + ariaLabel);

		            if (ariaLabel != null && ariaLabel.contains("Remove from favourites")) {
		                favIcon.click();
		                nonFavouriteApps.add(appName);
		                Report.reportEvent(
		                    appName + " should be unmarked from favourite list",
		                    appName + " is unmarked from the favourite list",
		                    "Pass", false
		                );
		            } else if (ariaLabel != null && ariaLabel.contains("Add to favourites")) {
		                favIcon.click();
		                favouriteApps.add(appName);
		                Report.reportEvent(
		                    appName + " should be marked as favourite",
		                    appName + " is marked as favourite",
		                    "Pass", false
		                );
		            }

		            processedApps.add(appName);
		            anyNewAppProcessed = true;
		            WebController.wait(1);

		        } catch (Exception e) {
		            System.out.println("Error processing app at index " + i + ": " + e.getMessage());
		        }
		    }

		    // If no new apps were processed in this cycle, exit the loop
		    if (!anyNewAppProcessed) break;
		}
		 // 🆕 Refetch updated app list after all clicks
	    List<WebElement> updatedAppElements = WebController.getWebElementList(appListLocator);

	    // Build actual order
	    List<String> actualOrder = new ArrayList<>();
	    for (WebElement element : updatedAppElements) {
	        actualOrder.add(element.getText().trim());
	        System.out.println(actualOrder);	
	    }
	       
	    // Build expected order
	    List<String> expectedOrder = new ArrayList<>(favouriteApps);
	    List<String> sortedNonFavourites = new ArrayList<>(nonFavouriteApps);
	    Collections.sort(sortedNonFavourites, String.CASE_INSENSITIVE_ORDER);
	    expectedOrder.addAll(sortedNonFavourites);

	    // Compare and report
	    if (actualOrder.equals(expectedOrder)) {
	        Report.reportEvent(
	            "App order validation",
	            "Favourite apps are at top and remaining are sorted alphabetically",
	            "Pass", false
	        );
	    } else {
	        Report.reportEvent(
	            "App order validation",
	            "App order is incorrect.\nExpected: " + expectedOrder + "\nActual: " + actualOrder,
	            "Fail", true
	        );
	    }
	}
}
