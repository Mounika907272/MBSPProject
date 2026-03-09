package com.mbsp.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class AvatarIconFields {
	public static String manageAppTitle="xpath:=//h5[text()='Manage Apps']";
	public static String createApp="xpath:=//button[text()='Create App']";
	public static String appPopup="xpath:=//div[@class='create-app-form MuiBox-root css-79elbk']";
	public static String nameField="xpath:=//input[@placeholder='Enter App Name']";
	public static String category="xpath:=(//button[@type='button']//*[name()='svg'][@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium css-1v256c4'])[1]";
	public static String categoryList="xpath:=//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-ubifyk']/li";
	public static String checkBox1="xpath:=(//div[@class='create-app-form MuiBox-root css-79elbk']//*[name()='svg'])[3]";
	public static String security="xpath:=(//button[@type='button']//*[name()='svg'][@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium css-1v256c4'])[2]";
	public static String securityList="xpath:=//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-ubifyk']/li";
	public static String DescripDE="xpath:=//textarea[@placeholder='Enter german App Description']";
	public static String DescripEN="xpath:=//textarea[@placeholder='Enter english App Description']";
	public static String appURL="xpath:=//input[@placeholder='Enter App URL']";
	public static String roleID="xpath:=//input[@placeholder='Enter App Role ID']";
	public static String checkBox2="xpath:=(//div[@class='create-app-form MuiBox-root css-79elbk']//*[name()='svg'])[3]";
	public static String appPermission="xpath:=//input[@placeholder='Enter App Permission Group']";
	public static String save="xpath:=//button[text()='Save']";
	public static String cancel="xpath:=//button[text()='Cancel']";
	public static String closeCreateAppPop="xpath:=(//div[@class='create-app-form MuiBox-root css-79elbk']//*[name()='svg'])[1]";
	
	public static String portalManagerTitle="xpath:=//p[text()='My Portal Managers']";
	public static String portalManagerRows="xpath:=//tbody[@class='MuiTableBody-root table-content css-y6j1my']/tr";
	public static String manageAppsList="xpath:=//tr[@class='MuiTableRow-root table-row css-1rz7w7v']";
	//public static String manageAppsList="xpath:=//tbody[@class='MuiTableBody-root css-y6j1my']/tr";
	
	public static String checkBoxForTC="xpath:=//span[contains(@class,'MuiCheckbox-root')]";
	public static String accept="xpath:=//button[text()='Accept']";

	
	public static void validate_ManageApps() {
		WebController.wait(2);
		String pageTitle=WebController.getPageTitle();
		System.out.println(pageTitle);
		if(pageTitle.contains("Manage apps | MBSP 2.0")) {
			Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page is displayed", "Pass", false);
		}else Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page is not displayed", "Fail", true);
		WebController.validateElementExistence(manageAppTitle, "Manage Apps");
		WebController.validateElementExistence(createApp, "Create App");
		WebController.webClick(createApp, "Create App");
		WebController.validateElementExistence(appPopup, "Create App Popup");
		WebController.validateElementExistence(nameField, "Name");
		WebController.getWebElement(nameField).sendKeys("Google");
		
		WebController.webClick(category, "Category Drop Down"); WebController.wait(2);
		 boolean dropdown = WebController.waitForElementToDisplay(categoryList, 10);
		 if (dropdown != false) {
		WebElement categoryTitles = WebController._controller.findElement(By.xpath("//li[contains(text(), 'Development') or contains(text(), 'Global') or contains(text(), 'Logistics') or contains(text(), 'Marketing')or contains(text(), 'Procurement') or contains(text(), 'Quality')]"));
		System.out.println(categoryTitles);
		List <WebElement> categoryTitleListOptions = categoryTitles.findElements(By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-ubifyk']/li"));
		System.out.println(categoryTitleListOptions);
		String[] expected_titles = {"Development", "Global", "Logistics","Procurement","Marketing","Quality"};
        for (String title : expected_titles) {
            boolean isTitlePresent = false;
            for (WebElement option : categoryTitleListOptions) {
                if (option.getText().trim().equals(title)) {
                    isTitlePresent = true;
                    break;
                }
            }
            // Validate if the expected title is present
            if (isTitlePresent) {
            	Report.reportEvent(title+ " Category Title should be available", title+" Category Title is available", "pass", false);
    		}else {Report.reportEvent(title+ " Category Title should be available", title+" Category Title is not available", "fail", true);}
    	}
        }
		FilterPage.validatingDropDown(categoryList,category, "Development");
		
		WebController.validateElementExistence(checkBox1, "Ignore category Banner");
		
		WebController.webClick(security, "Category Drop Down"); WebController.wait(2);
		 boolean dropdownSecu = WebController.waitForElementToDisplay(securityList, 10);
		 if (dropdownSecu != false) {
		WebElement securityTitles = WebController._controller.findElement(By.xpath("//li[contains(text(), 'SL1') or contains(text(), 'SL2') or contains(text(), 'SL3')]"));
		List <WebElement> securityTitleListOptions = securityTitles.findElements(By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-ubifyk']/li"));
		System.out.println(securityTitleListOptions);
		String[] expected_titles = {"SL1", "SL2", "SL3"};
		System.out.println(expected_titles);
       for (String title : expected_titles) {
           boolean isTitlePresent = false;
           for (WebElement option : securityTitleListOptions) {
               if (option.getText().trim().equals(title)) {
                   isTitlePresent = true;
                   break;
               }
           }
           // Validate if the expected title is present
           if (isTitlePresent) {
           	Report.reportEvent(title+ " Security Title should be available", title+" Security Title is available", "pass", false);
   			}else {Report.reportEvent(title+ " Security Title should be available", title+" Security Title is not available", "fail", true);}
       		}
		 }
		 FilterPage.validatingDropDown(securityList,security, "SL1");
		WebController.validateElementExistence(DescripDE, "Description DE");
		WebController.getWebElement(DescripDE).sendKeys("");
		WebController.validateElementExistence(DescripEN, "Description EN");
		WebController.getWebElement(DescripEN).sendKeys("");
		WebController.validateElementExistence(appURL, "APP URL");
		WebController.getWebElement(appURL).sendKeys("");
		WebController.validateElementExistence(roleID, "Role ID");
		WebController.getWebElement(roleID).sendKeys("");
		WebController.validateElementExistence(checkBox2, "Show more details");
		WebController.validateElementExistence(appPermission, "Permission Group");
		WebController.getWebElement(appPermission).sendKeys("");
		WebController.validateElementExistence(save, "Save");
		WebController.validateElementExistence(cancel, "Cancel");
		WebController.webClick(closeCreateAppPop, "Close popup of create app");
	}
	public static void validatingPortalManagerFields() {
		String pageTitle=WebController.getPageTitle();
		if(pageTitle.contains("My Portal Manager")) {
			Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page is displayed", "Pass", false);
		}else Report.reportEvent(pageTitle+" page should be displayed", pageTitle+" page is not displayed", "Fail", true);
		WebController.validateElementExistence(portalManagerTitle, "My Portal Managers");
		
		List<WebElement> rows = WebController.getWebElementList(portalManagerRows);
	    if (rows == null || rows.isEmpty()) {
	        Report.reportEvent("Portal Managers  should be present", "Portal Managers are not found", "Fail", true);
	        return;
	    }
	    for (int i = 0; i < rows.size(); i++) {
	        WebElement row = rows.get(i);
	        try {
	            String actualUserId = row.findElement(By.xpath(".//td[1]")).getText().trim();
	            String actualName = row.findElement(By.xpath(".//td[2]")).getText().trim();
	            String actualEmail = row.findElement(By.xpath(".//td[3]")).getText().trim();
	            String actualSendMessage = row.findElement(By.xpath(".//td[4]")).getText().trim();
	            Report.reportEvent("The portal manager of userId: "+actualUserId+" should be displayed", "The portal manager of userId: "+actualUserId+" is displayed", "Pass", false);
	            Report.reportEvent("The portal manager of name: "+actualName+" should be displayed", "The portal manager of name: "+actualName+" is displayed", "Pass", false);
	            Report.reportEvent("The portal manager of email: "+actualEmail+" should be displayed", "The portal manager of email: "+actualEmail+" is displayed", "Pass", false);
	            Report.reportEvent("The portal manager of "+actualSendMessage+" should be displayed", "The portal manager of "+actualSendMessage+" is displayed", "Pass", false);
	        } catch (Exception e) {
	            Report.reportEvent("The portal manager fields should be displayed", "The portal manager fields are not displayed", "Fail", true);
	        }
	    }
	}
	public static void validatingManageAppsList() {
		WebController.refresh_page();
		List<WebElement> rows=WebController.getWebElementList(manageAppsList);
		if(rows==null || rows.isEmpty()) {
			Report.reportEvent("Manage app headers should be present", "Manage app headers are not found", "Fail", true);
	        return;
		}
		for(int i=0;i<rows.size();i++) {
			WebElement row=rows.get(i);
			try {
				String actualName = row.findElement(By.xpath(".//td[1]")).getText().trim();
	            String actualCategory = row.findElement(By.xpath(".//td[2]")).getText().trim();
	            String actualSecurityLevel = row.findElement(By.xpath(".//td[3]")).getText().trim();
	            String actualRoles = row.findElement(By.xpath(".//td[4]")).getText().trim();
	            String actualDelete = row.findElement(By.xpath(".//td[5]")).getText().trim();
	            Report.reportEvent("The app "+actualName+" should be present", "The app "+actualName+" is present", "Pass", false);
	            Report.reportEvent("The app "+actualCategory+" should be present", "The app "+actualCategory+"is present", "Pass", false);
	            Report.reportEvent("The app "+actualSecurityLevel+" should be present", "The app "+actualSecurityLevel+" is present", "Pass", false);
	            Report.reportEvent("The app "+actualRoles+" should be present", "The app "+actualRoles+" is present", "Pass", false);
	            Report.reportEvent("The delete symbol should be present", "The delete syambol is present", "Pass", false);
			}catch(Exception e) {
				Report.reportEvent("The manage apps of all fields should be displayed", "The manage apps of all fields are not displayed", "Fail", true);
			}
		}
		
	}
	public static void acceptTermsAndConditions() {
	    WebController.wait(2);

	    // Check if checkbox exists (FIRST LOGIN CASE)
	    WebElement checkbox = WebController.getWebElement(checkBoxForTC);

	    boolean firstTimeLogin = checkbox != null && checkbox.isDisplayed();

	    if (firstTimeLogin) {
	        WebController.webClick(checkBoxForTC, "Check box of terms and conditions");
	        WebController.webClick(accept, "Accept");
	        Report.reportEvent(
	            "T&C should be shown only on first login",
	            "T&C appeared and was accepted for the first time",
	            "Pass", false
	        );

	        // Give time for the popup to close
	        WebController.wait(3);

	    } else {
	        Report.reportEvent(
	            "T&C should be shown only on first login",
	            "T&C did NOT appear — user is not logging in for the first time",
	            "Pass", false
	        );
	    }

	    // RE-CHECK if T&C appeared again (should NOT happen)
	    WebElement checkboxAgain = WebController.getWebElement(checkBoxForTC);

	    if (firstTimeLogin && checkboxAgain != null && checkboxAgain.isDisplayed()) {

	        Report.reportEvent(
	            "T&C should not be displayed again after acceptance",
	            "T&C checkbox appeared AGAIN — this is a failure",
	            "Fail", true
	        );

	    } else {

	        Report.reportEvent(
	            "T&C should not be displayed again after acceptance",
	            "T&C did not reappear — correct behavior",
	            "Pass", false
	        );
	    }

	    // After validation, open avatar and manually display T&C page
	    WebController.validateElementExistence(ReUsableObjects.personIcon(), "Avatar Icon");
	    WebController.webClick(ReUsableObjects.personIcon(), "Avatar Icon");

	    WebController.validateElementExistence(
	        ReUsableObjects.avatarIconFields("Display Terms & Conditions"),
	        "Display Terms & Conditions"
	    );
	    WebController.webClick(
	        ReUsableObjects.avatarIconFields("Display Terms & Conditions"),
	        "Display Terms & Conditions"
	    );

	    WebController.validateElementExistence(PortalManager.pageTitle, "Terms & Conditions");
	    WebController.validateElementExistence(
	        PortalManager.Termstitle,
	        "Terms of Use Mercedes-Benz Supplier Portal"
	    );
	}

	
}
