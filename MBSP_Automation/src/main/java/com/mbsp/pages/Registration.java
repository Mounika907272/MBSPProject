package com.mbsp.pages;

import static org.testng.Assert.assertTrue;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class Registration {
	

	
	
	public static String next="xpath:=//button[text()=\"Next\"]";
	public static String errorMessage="xpath:=(//div[@class='MuiBox-root css-4j21g1'])[2]";
	public static String invalidCaptch="xpath:=(//div[@class='MuiBox-root css-4j21g1'])[1]";
	
	public static String register="xpath:=//button[text()='Register Here']";
	public static String registerAf="xpath:=//button[text()='Register']";
	public static String supplierNumber="xpath:=//input[@placeholder='12345678']";
	public static String name="xpath:=//input[@placeholder='Enter your name']";
	public static String surName="xpath:=//input[@placeholder='Enter your surname']";
	public static String title="xpath:=//div[@aria-haspopup='listbox']//em[text()='Select Title']";
	public static String Selectedtitle = "xpath:=//li[contains(text(),'Dr. Prof.')]";
	public static String TitleList= "//li[contains(text(), 'Dr.') or contains(text(), 'Prof.')]";
	public static String function="xpath:=//div[@class='MuiSelect-select MuiSelect-outlined MuiSelect-multiple Mui-error MuiInputBase-input MuiOutlinedInput-input css-qiwgdb']";
	public static String Selectedfunction = "xpath:=//li[contains(text(),'Sales Staff')]";	
	public static String email="xpath:=//input[@placeholder=\"Enter your email\"]";
	public static String telPhone="xpath:=(//input[@placeholder=\"Tel. +49\"])[1]";
	public static String phoneNumber="xpath:=(//input[@placeholder=\"Tel. +49\"])[2]";
	public static String preferedLan="xpath:=//div[@aria-labelledby='language-label']";
	public static String SelectedLan="xpath:=//li[contains(text(),'English')]";
	public static String SendButton="xpath:=//button[contains(text(), 'Send')]";
	public static String BackButton="xpath:=//button[contains(text(), 'Back')]";
	public static String NextButton="xpath:=//button[contains(text(), 'Next')]";
	public static String progressBarItems="xpath:=//div[@class='stepper-details MuiBox-root css-0']//p";
	public static String ProgressBar="xpath:=//div[@class='stepper MuiBox-root css-0']";
	public static String InvalidSupp="xpath:=//p[text()='The supplier number you entered does not appear to be valid.']";
	public static String ValueReq = "xpath:=//p[text()='This value is required']";
	public static String PersonalInfo = "xpath:=//h6[text()='Personal Information']";
	public static String ContactInfo = "xpath:=//h6[text()='Contact Information']";
	public static String SuccessMsg = "xpath:=//p[text()='Your registration request has been successfully submitted.']";
	
	public static String loginError="xpath:=//div[@class='login-container MuiBox-root css-0']";

	
	public static void  register() {
		WebController.webClick(register, "Register");
	}
	public static void supplierDetails() {
		WebController.webClick(registerAf, "Register");
		WebController.webClick(next, "Next");
		//WebController.scroll_to_an_element(supplierNumber);
	//	WebController.getWebElement(supplierNumber).sendKeys("4465890");
		
		//For captcha i need to develop the code
		//WebController.wait(30);
		//WebController.webClick(next, "Next");
		
	}
	public static void getErrorMessage() {
		WebController.scroll_to_an_element(errorMessage);
		WebController.validateElementExistence(errorMessage, "Error Message");
		WebController.validateElementExistence(invalidCaptch, "Invalid captch error");
		
	}
	/*public static void validateMandatoryfields() {
		try {
			int PIMandatoryFields = WebController.getWebElementList(regPIMandatoryInputBoxlist).size() ;
			if(PIMandatoryFields==7) {
				Report.reportEvent("7 Manadatory input fields should be available", PIMandatoryFields+" Mandatory input fields are available", "pass", false);
			}else {Report.reportEvent("7 Manadatory input fields should be available", PIMandatoryFields+" Mandatory input fields available", "fail", true);}
		}catch(Exception e) {e.printStackTrace();Report.reportEvent( "Mandatory input fileds should be validated","Mandatory input fields not validated", "fail", true);}
	}*/
	public static void  register1() {
		String windowID = WebController._controller.getWindowHandle();	
		 
		
		//step-1 Validate and click Register button

			if(WebController.waitForElementToClickable(register, 20)){
				WebController.webClick(register, "Register Button of Registration Page");
				}else {Report.reportEvent("Register Button should be clicked", "Register Button is not clicked", "fail", true);assertTrue(false);}
				WebController.wait(5);

		//Step-2 Validate Registration Progress Bar
				WebController.webClick(registerAf, "Register Button of Registration Page");
				WebController.waitForElementToDisplay(progressBarItems, 2);
				List<WebElement> regPageSteps = WebController.getWebElementList(progressBarItems);
				System.out.println(regPageSteps);
				if(regPageSteps.size()==4) {
					Report.reportEvent("Progress bar should Display in 4 steps", "Progress bar is Displayed 4 steps", "pass", false);
				}else{Report.reportEvent("Progress bar should Display in 4 steps", "Progress bar is not Displayed in 4 steps", "fail", true);}
//				WebController.validatePageColor(regPageSteps); // configure colors
				if(WebController.validateElementExistence(supplierNumber, "supplierNumberInputBox") && WebController.getElementAttributeValue(supplierNumber, "placeholder").contains("12345678")) {
					Report.reportEvent("Input field with placeholder Supplier Number should Display", "Input field with placeholder Supplier Number should Displayed", "pass", false);
				}else {Report.reportEvent("Input field with placeholder Supplier Number should Display", "Input field with placeholder Supplier Number NOT Displayed", "fail", true);}
				WebController.validateElementExistence(BackButton, "Registration Back Button");
				WebController.validateElementExistence(NextButton, "Registration Next Button");
		 
				
		//Step-3 Validate Supplier Number field,enter supplier number and Captcha
				WebController.webClick(supplierNumber, "Supplier Number Input Box");
				String s1 = WebController.getElementCSS(supplierNumber, "border-bottom");
				System.out.println(s1);		
				WebController.enterText(supplierNumber, "11901000", "Supplier Number Input Box");		
				if (WebController.waitForElementTovisible(InvalidSupp, 10) || WebController.waitForElementTovisible(ValueReq, 10)) {
				    Report.reportEvent("Invalid Supplier Number Error Message should not appear","Invalid Supplier Number Error Message appears", "fail", false);
				} else {
				    Report.reportEvent("Invalid Supplier Number Error Message should not appear","Invalid Supplier Number Error Message NOT appears", "pass", true);
				}	
				System.out.println("Please solve the CAPTCHA manually and press Enter to continue...");
				new Scanner(System.in).nextLine(); //pause for manual input	
				Report.reportEvent("Captcha should be entered", "Captcha is entered manually", "pass",true);
				WebController.webClick(NextButton, "Next Button");
				WebController.wait(10);
		//Step-4 Enter Profile Data///////////////////////////////////////////////////
				WebController.validateElementExistence(PersonalInfo, "Registration Page Personal Info Space");
				WebController.wait(2);
				WebController.validateElementExistence(ContactInfo, "Registration Contact Information Space");		
				//WebController.validateMandatoryfields();
				WebController.validateElementExistence(name, " Personal Info name input Box");
				WebController.validateElementExistence(surName, " Personal Info surname input Box");
				WebController.getWebElement(name).sendKeys("Tom");
				WebController.getWebElement(surName).sendKeys("Cruise");
				WebController.webClick(title, "Job Title Drop Down"); 
				WebController.wait(2);
				WebController.enterText(title, Keys.ENTER);
				 boolean dropdown = WebController.waitForElementToDisplay(TitleList, 10);
				 if (dropdown != false) {
				WebElement jobTitles = WebController._controller.findElement(By.xpath("//li[contains(text(), 'Dr.') or contains(text(), 'Prof.') or contains(text(), 'Dr.Prof.')]"));
				System.out.println(jobTitles);
				List <WebElement> jobTitleListOptions = jobTitles.findElements(By.xpath(".//ul/li"));
				System.out.println(jobTitleListOptions);
				String[] expected_titles = {"Dr.", "Prof.", "Dr.Prof."};
				System.out.println(expected_titles);
		        for (String title : expected_titles) {
		            boolean isTitlePresent = false;
		            for (WebElement option : jobTitleListOptions) {
		                if (option.getText().trim().equals(title)) {
		                    isTitlePresent = true;
		                    break;
		                }
		            }

		 
		            // Validate if the expected title is present
		            if (isTitlePresent) {
		            	Report.reportEvent(title+ " Job Title should be available", title+" Job Title is available", "pass", false);
		    		}else {Report.reportEvent(title+ " Job Title should be available", title+" Job Title is not available", "fail", true);}
		    	}
		        }
//				if(jobTitles.contains(jobTitle)) {
//					Report.reportEvent(jobTitle+ " Job Title should be available", jobTitle+" Job Title is available", "pass", false);
//				}else {Report.reportEvent(jobTitle+ " Job Title should be available", jobTitle+" Job Title is not available", "fail", true);}
//			}
//				String jobTitles = WebController.getElementText("xpath:=//li[contains(text(), 'Dr.') or contains(text(), 'Prof.') or contains(text(), 'Dr.Prof.')]");
////				System.out.println(jobTitles+"jobTitles");
//				String jobTitleListOptions[] = {"Dr.","Prof.","Dr.Prof."};
//				System.out.println(jobTitles);
//				for(String jobTitle:jobTitleListOptions) {
//				System.out.println(jobTitle);
//				System.out.println(jobTitleListOptions);
//					if(jobTitles.contains(jobTitle)) {
//						Report.reportEvent(jobTitle+ " Job Title should be available", jobTitle+" Job Title is available", "pass", false);
//					}else {Report.reportEvent(jobTitle+ " Job Title should be available", jobTitle+" Job Title is not available", "fail", true);}
//				}
//				WebController.webClick(Selectedtitle, "Selectedtitle");
//				WebController.wait(1);
//				WebController.webClick(Selectedfunction, "Sales Staff");
//				WebController.wait(1);
//				WebController.enterText(Selectedfunction, Keys.ESCAPE);
//				WebController.wait(1);
//				WebController.scroll_to_an_element(email);
//				WebController.getWebElement(email).sendKeys("TomCruise@gmail.com");
//				WebController.getWebElement(telPhone).sendKeys("+49 30 12345678");
//				WebController.getWebElement(phoneNumber).sendKeys("+49 30 12345678");
//				WebController.webClick(preferedLan, "Prefered Language");
//				WebController.enterText(preferedLan, Keys.ENTER);
//				WebController.webClick(SelectedLan,"English");
//				WebController.getWebElement(NextButton).click();
//				WebController.wait(1);
//				WebController.webClick(SendButton, "SendButton");
//				if(SuccessMsg.contains(SuccessMsg)) {
//					Report.reportEvent("Success message should be displayed","Registration is successful and success message is displayed", "pass", false);
//				}else {Report.reportEvent(" Success message should be displayed", "Success message is not displayed", "fail", true);}
			}
			//}

		
	}

