package com.mbsp.pages;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class EditProfile {
	public static String EditProfilebtn="xpath:=//button[contains(text(), 'Edit Profile')]";
	public static String FName = "xpath:=//input[@placeholder and @type='text' and @id=':r8v:']";
	public static String passwordChangeInfo="xpath:=//div[@class='password-change-info MuiBox-root css-0']";
	public static String hyperLink="xpath:=//a[text()='here']";
	public static String jobTitleDrDw="xpath:=//div[@class='popup-icon MuiBox-root css-0']";
	public static String dropdownList="xpath:=//ul[@role='listbox']/li";
	
	public static void ValidateEditProfileFields() {
		WebController.wait(5);
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Edit Profile"), "Edit Profile");
		WebController.webClick(ReUsableObjects.normalizeText("Edit Profile"), "Edit Profile");
		WebController.wait(1);
		WebController.waitForElementTovisible(EditProfilebtn,1);
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Preferences"), "Preferences");
		WebController.waitForElementTovisible(ReUsableObjects.normalizeText("Change Password"), 2);
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Change Password"), "Change Password");
		WebController.waitForElementTovisible(ReUsableObjects.normalizeText("Delete User"), 2);
		WebController.validateElementExistence(ReUsableObjects.normalizeText("General"), "General");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Supplier number:"), "Supplier number");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Company:"), "Company");
		WebElement Value = WebController.getWebElement(ReUsableObjects.objectByText("username:"));
		String DisUserName = WebController.getElementText(Value);
		System.out.print(DisUserName);
		Report.reportEvent("UserName", "UserName should be displayed as MANKOTA", DisUserName, false);
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Title:"), "Title");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Job Title:"), "JobTitle");
//		WebController.validateElementExistence(ReUsableObjects.normalizeText("Function at Mercedes-Benz:"), "Function at Mercedes-Benz");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("*First Name:"), "First Name");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("*Last Name:"), "Last Name");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("*Email:"), "Email");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Phone Number:"), "Phone Number");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Mobile Phone Number:"), "Mobile Phone Number");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Address:"), "Address Block");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Street:"), "Street");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("City:"), "City");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("State or Province:"), "State or Province");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Zip/Postal Code:"), "Zip/Postal Code");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Country:"), "Country");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Cancel"), "Cancel");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Save"), "Save");
	}

	public static void ValidateProfileFieldsInternalEmployee() {
		WebController.isElementDisable(ReUsableObjects.objectByText("Title:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("Job Title:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("*First Name:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("*Last Name:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("*Email:"));
//		WebController.validateElementExistence(ReUsableObjects.normalizeText("Function at Mercedes-Benz:"), "Function at Mercedes-Benz");
		WebController.isElementDisable(ReUsableObjects.objectByText("Phone Number:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("Mobile Phone Number:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("Address:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("Street:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("City:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("State or Province:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("Zip/Postal Code:"));
		WebController.isElementDisable(ReUsableObjects.objectByText("Country:"));
	}
	
	public static void ValidateProfileFieldsSupplier() {
		WebController.isElementEnable(ReUsableObjects.objectByText("Title:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("Job Title:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("*First Name:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("*Last Name:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("*Email:"));
	//	WebController.validateElementExistence(ReUsableObjects.normalizeText("Function at Mercedes-Benz:"), "Function at Mercedes-Benz");
		WebController.isElementEnable(ReUsableObjects.objectByText("Phone Number:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("Mobile Phone Number:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("Address:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("Street:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("City:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("State or Province:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("Zip/Postal Code:"));
		WebController.isElementEnable(ReUsableObjects.objectByText("Country:"));
	}
	public static void validateChangePassword() {
	    WebController.waitForElementTovisible(ReUsableObjects.normalizeText("Change Password"), 2);
	    WebController.validateElementExistence(ReUsableObjects.normalizeText("Change Password"), "Change Password");
	    WebController.webClick(ReUsableObjects.normalizeText("Change Password"), "Change Password");

	    WebController.validateElementExistence(passwordChangeInfo, "Password Change Info"); // Corrected variable name

	    String originalWindow = WebController._controller.getWindowHandle();
	    Set<String> oldWindows = WebController._controller.getWindowHandles();

	    WebController.validateElementExistence(hyperLink, "Here link");
	    WebController.webClick(hyperLink, "Here link");

	    WebController.wait(10); // Consider replacing with explicit wait if possible

	    Set<String> newWindows = WebController._controller.getWindowHandles();
	    newWindows.removeAll(oldWindows); // Get the new window only

	    String pageTitle="";

	    if (!newWindows.isEmpty()) {
	        String newTab = newWindows.iterator().next();
	        WebController._controller.switchTo().window(newTab);
	        WebController.wait(2);

	        Login.changepasswordLogin(); // Assuming this logs in
	        WebController.wait(3);
	        pageTitle = WebController.getPageTitle();

	        Report.reportEvent(
	            pageTitle + " page should be open in a new tab",
	            pageTitle + " page is opened in a new tab",
	            "Pass",
	            false
	        );
	    } else {
	        Report.reportEvent(
	            "Change Password page should be open in a new tab",
	            "Change Password page is not opened in a new tab",
	            "Fail",
	            true
	        );
	    }
	    WebController.switchbackWindow();
	}
	public static void validatingJobTitle() {
		//WebController.wait(2);
		//WebController.enterText(function, Keys.ENTER);
		WebController.webClick(jobTitleDrDw, "Job title drop down");
		WebController.wait(2);
		boolean dropdownFun = WebController.waitForElementToDisplay(dropdownList, 10);
		if(dropdownFun != false) {
		List <WebElement> functionListOptions=WebController.getWebElementList(dropdownList);
		System.out.println(functionListOptions);
		for(WebElement option: functionListOptions) {
			  String optionText = option.getText();
			  if(!optionText.contains("verso")) {
				  Report.reportEvent(optionText+" title should be visible", optionText+" title is visible", "Pass", false);
			  }
			  else{
				  Report.reportEvent(optionText+" title should be visible", optionText+" title is not visible", "Fail", true); 
			  }
		}
		//String[] expected_functions = {"", "Services","VerSO_Base_Access_VS3","DTDiag.Bus.Engineering.CeBid","VERSO_Central-Distribution Data Manager (DNM)","VERSO_Market-Distribution Data Manager (DNM)","VERSO_Central-Distribution Data Manager ViewOnly (DNM)","VERSO_Market-Distribution Data Manager ViewOnly (DNM)","VERSO_Central-Distribution Data Quality Manager (VDM)","VERSO_Market-Stock Manager (STM, STA, STS)","VERSO_Market-Distribution Data Quality Manager (VDM)","VERSO_Market-Distribution Manager (VDM)"};
		//System.out.println(expected_functions);
       /* for (String title : expected_functions) {
            boolean isFunctionPresent = false;
            for (WebElement option : functionListOptions) {
                if (option.getText().equalsIgnoreCase(title)) {
                    isFunctionPresent = true;
                    break;
                }
            }
            // Validate if the expected title is present
            if (isFunctionPresent) {
            	Report.reportEvent(title+ " function should be available", title+" function is available", "pass", false);
    		}else {Report.reportEvent(title+ " function should be available", title+" function is not available", "fail", true);}
    	}*/
        }
	}

}
