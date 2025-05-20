package com.mbsp.pages;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.ExcelUtil;
import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class EditProfile {
	public static String EditProfilebtn="xpath:=//button[contains(text(), 'Edit Profile')]";
	public static String FName = "xpath:=//input[@placeholder and @type='text' and @id=':r8v:']";
	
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
}
