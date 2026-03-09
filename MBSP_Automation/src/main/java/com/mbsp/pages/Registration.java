package com.mbsp.pages;

import static org.testng.Assert.assertTrue;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class Registration {
	

	
	
	public static String next="xpath:=//button[text()=\"Next\"]";
	public static String errorMessage="xpath:=//div[@class='alert-box MuiBox-root css-1fjtzvx']";
	public static String invalidCaptch="xpath:=//div[@class='snackBar-details MuiBox-root css-0']";
	
	public static String register="xpath:=//button[text()='Register Here']";
	public static String regis="xpath:=//button[text()='Register']";
	public static String supplierNumber="xpath:=//input[@placeholder='12345678']";
	public static String name="xpath:=//input[@placeholder='Enter your name']";
	public static String surName="xpath:=//input[@placeholder='Enter your surname']";
	public static String title="xpath:=(//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium css-mfslm7'])[1]";
	public static String Selectedtitle = "xpath:=//li[contains(text(),'Dr. Prof.')]";
	public static String TitleList= "xpath:=//li[contains(text(), 'Dr.') or contains(text(), 'Prof.') or contains(text(), 'Dr. Prof.')]";
	public static String function="xpath:=//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium MuiAutocomplete-popupIndicator css-amwtx2']";
	//public static String Selectedfunction = "xpath:=//li[contains(text(),'Sales Staff')]";
	public static String functionList="xpath:=//ul[@role='listbox']/li";
	public static String email="xpath:=//input[@placeholder=\"Enter your email\"]";
	public static String telPhone="xpath:=(//input[@placeholder=\"Tel. +49\"])[1]";
	public static String phoneNumber="xpath:=(//input[@placeholder=\"Tel. +49\"])[2]";
	public static String preferedLan="xpath:=(//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium css-mfslm7'])[2]";
	public static String languageList="xpath:=//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-ubifyk']/li";
	public static String SendButton="xpath:=//button[contains(text(), 'Send')]";
	public static String personalData="xpath:=//a[text()='here']";
	public static String BackButton="xpath:=//button[contains(text(), 'Back')]";
	public static String NextButton="xpath:=//button[contains(text(), 'Next')]";
	public static String progressBarItems="xpath:=//div[@class='stepper-details MuiBox-root css-0']//p";
	public static String ProgressBar="xpath:=//div[@class='stepper MuiBox-root css-0']";
	public static String InvalidSupp="xpath:=//p[text()='The supplier number you entered does not appear to be valid.']";
	public static String ValueReq = "xpath:=//p[text()='This value is required']";
	public static String PersonalInfo = "xpath:=//h6[text()='Personal Information']";
	public static String ContactInfo = "xpath:=//h6[text()='Contact Information']";
	public static String SuccessMsg ="xpath:=//div[@class='confirmation-header MuiBox-root css-0']/p";
	public static String overViewElements="xpath:=//input[@class='MuiInputBase-input MuiOutlinedInput-input Mui-disabled css-1pk1fka']";
	public static String bkToHomePage="xpath:=//button[text()='Back to home page']";
	public static String portalManagerTitle="xpath:=//h6[text()='Portal Manager']";
	public static String portalManagerList="xpath:=//div[@class='MuiGrid-root MuiGrid-container MuiGrid-direction-xs-row list-info css-3bxk']";
	

	
	public static void validatingErrorMessages(String supNum) {
		WebController.validateElementExistence(register, "Register Here");
	    if (WebController.waitForElementToClickable(register, 20)) {
	        WebController.webClick(register, "Register Button of Registration Page");
	    } else {
	        Report.reportEvent("Register Button should be clicked", "Register Button is not clicked", "Fail", true);
	        assertTrue(false);
	    }
	    WebController.wait(3);

	    // Step 2: Click "Register"
	    WebController.validateElementExistence(regis, "Register");
	    WebController.webClick(regis, "Register Button of Registration Page");

	    // Step 3: Enter Supplier Number
	    WebController.webClick(supplierNumber, "Supplier Number Input Box");
	    WebController.enterText(supplierNumber, supNum, "Supplier Number Input Box");

	    // Step 4: Validate supplier error message
	    if (WebController.waitForElementTovisible(InvalidSupp, 10) || WebController.waitForElementTovisible(ValueReq, 10)) {
	        Report.reportEvent("Invalid Supplier Number Error Message should not appear", "Invalid Supplier Number Error Message appears", "Fail", false);
	    } else {
	        Report.reportEvent("Invalid Supplier Number Error Message should not appear", "Invalid Supplier Number Error Message does NOT appear", "Pass", true);
	    }

	    // Step 5: Pause for CAPTCHA
	    System.out.println("Please solve the CAPTCHA manually and press Enter to continue...");
	    new Scanner(System.in).nextLine();
	    Report.reportEvent("Captcha should be entered", "Captcha is entered manually", "Pass", true);

	    // Step 6: Click Next
	    WebController.webClick(NextButton, "Next Button");
	    WebController.wait(3);
	    
	    if(WebController.isElementPresent(errorMessage)){
	    	    String error = WebController.getWebElement(errorMessage).getText();
	    		WebController.validateElementExistence(errorMessage, error);
		        System.out.println("Error: " + error);
		        if (error.contains("Supplier number not yet registered for the Supplier Portal.")) {
		            Report.reportEvent(error+" error should be displayed", error+" error is displayed", "Pass", false);
		        } else if(error.contains("Supplier number Invalid")) {
		        	 Report.reportEvent(error+" error should be displayed", error+" error is displayed", "Pass", false);
		        }else if(error.contains("The provided CAPTCHA is not valid")) {
		        	 Report.reportEvent(error+" error should be displayed", error+" error is displayed", "Pass", false);
		        }
		        else {
		        	Report.reportEvent(error+" error should be displayed", error+" error is not displayed", "Fail", true);
		        }
	    }
	    else {
	    	Report.reportEvent("Error message is should be display", "Error message is not displayed", "Fail", true);
	    }
	}
	
	public static void  validating_registration() {
				WebController.validateElementExistence(register, "Register Here");
				//WebController.webClick(register, "Register Button of Registration Page");
		
		//step-1 Validate and click Register button

			if(WebController.waitForElementToClickable(register, 20)){
				WebController.webClick(register, "Register Button of Registration Page");
				}else {Report.reportEvent("Register Button should be clicked", "Register Button is not clicked", "fail", true);assertTrue(false);}
				WebController.wait(5);

		//Step-2 Validate Registration Progress Bar
				WebController.validateElementExistence(regis, "Register");
				WebController.webClick(regis, "Register Button of Registration Page");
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
				WebController.validateElementExistence(name, " Personal Info name input Box");
				WebController.validateElementExistence(surName, " Personal Info surname input Box");
				WebController.getWebElement(name).sendKeys("Tom");
				WebController.getWebElement(surName).sendKeys("Cruise");
				
				WebController.webClick(title, "Job Title Drop Down"); WebController.wait(2);
				WebController.enterText(title, Keys.ENTER);
				boolean dropdown = WebController.waitForElementToDisplay(TitleList, 10);
				 if(dropdown != false) {
				WebElement jobTitles = WebController._controller.findElement(By.xpath("//li[contains(text(), 'Dr.') or contains(text(), 'Prof.') or contains(text(), 'Dr. Prof.')]"));
				System.out.println(jobTitles);
				List <WebElement> jobTitleListOptions = jobTitles.findElements(By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-ubifyk']/li"));
				System.out.println(jobTitleListOptions);
				String[] expected_titles = {"Dr.", "Prof.", "Dr. Prof."};
				System.out.println(expected_titles);
		        for (String title : expected_titles) {
		            boolean isTitlePresent = false;
		            for (WebElement option : jobTitleListOptions) {
		                if (option.getText().equalsIgnoreCase(title)) {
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
				FilterPage.validatingDropDown(TitleList,title, "Dr.");
				WebController.wait(2);
				
				WebController.webClick(function, "Function  Drop Down"); 
				WebController.enterText(functionList, Keys.ESCAPE);
				FilterPage.validatingDropDown(functionList,function,"IT");
				
				WebController.getWebElement(email).sendKeys("TomCruise@gmail.com");
				WebController.getWebElement(telPhone).sendKeys("+49 30 12345678");
				WebController.getWebElement(phoneNumber).sendKeys("+49 30 12345687");
				WebController.webClick(preferedLan, "Prefered Language Drop Down"); WebController.wait(2);
				WebController.enterText(preferedLan, Keys.ENTER);
				boolean dropdownLan = WebController.waitForElementToDisplay(languageList, 10);
				 if (dropdownLan != false) {
				WebElement languages = WebController._controller.findElement(By.xpath("//li[contains(text(), 'English') or contains(text(), 'German')]"));
				System.out.println(languages);
				List <WebElement> languageListOptions = languages.findElements(By.xpath("//ul[@class='MuiList-root MuiList-padding MuiMenu-list css-ubifyk']/li"));
				System.out.println(languageListOptions);
				String[] expected_titles = {"English", "German"};
				System.out.println(expected_titles);
		        for (String title : expected_titles) {
		            boolean isLanguagePresent = false;
		            for (WebElement option : languageListOptions) {
		                if (option.getText().trim().equals(title)) {
		                    isLanguagePresent = true;
		                    break;
		                }
		            }
		            // Validate if the expected title is present
		            if (isLanguagePresent) {
		            	Report.reportEvent(title+ " language should be available", title+" language is available", "pass", false);
		    		}else {Report.reportEvent(title+ " language should be available", title+" language is not available", "fail", true);}
		    	}
		        }
				FilterPage.validatingDropDown(languageList,preferedLan, "English");

				WebController.validateElementExistence(NextButton, "Next");
				WebController.validateElementExistence(BackButton, "Back");
				WebController.wait(1);
				WebController.webClick(NextButton, "Next");
				
				//overView Page Validation
				List<WebElement> fields=WebController.getWebElementList(overViewElements);
				for(int i=0;i<fields.size();i++) {
				String fieldName=fields.get(i).getAttribute("value");
				if(fieldName.contains("11901000")) {
					Report.reportEvent("The Supplier number field should be:11901000","The Supplier number field is: 11901000", "Pass", false);
				}else if(fieldName.contains("Tom")) {
					Report.reportEvent("The Name field should be:Tom","The name field is: Tom", "Pass", false);
				}else if(fieldName.contains("Cruise")) {
					Report.reportEvent("The Surname field should be:Cruise","The name field is: Cruise", "Pass", false);
				}
				else if(fieldName.contains("Dr.")) {
					Report.reportEvent("The Title field should be:Dr.","The Title field is: Dr.", "Pass", false);
				}
				else if(fieldName.contains("IT")) {
					Report.reportEvent("The Function field should be:IT","The Function field is:IT", "Pass", false);
				}
				else if(fieldName.equals("TomCruise@gmail.com")) {
					Report.reportEvent("The Email field should be:TomCruise@gmail.com","The email field is: TomCruise@gmail.com", "Pass", false);
				}
				else if(fieldName.contains("+49 30 12345678")) {
					Report.reportEvent("The Telephone number field should be:+49 30 12345678","The Telephone number field is: +49 30 12345678", "Pass", false);
				}
				else if(fieldName.contains("+49 30 12345687")) {
					Report.reportEvent("The Mobile number field should be:+49 30 12345634","The Mobile number field is: +49 30 12345634", "Pass", false);
				}
				else if(fieldName.contains("English")) {
					Report.reportEvent("The Preferred language field should be:English","The Preferred language field is: English", "Pass", false);
				}else {
					Report.reportEvent("Unexpected field value", "No match found for: " + fieldName, "Fail", true);
				}
				}
				WebController.validateElementExistence(personalData, "Information Document");
					 String originalWindow = WebController._controller.getWindowHandle();
				     Set<String> oldWindowsSet =WebController._controller.getWindowHandles();
					WebController.webClick(personalData, "Information Document");
					Set<String> newWindowsSet = WebController._controller.getWindowHandles();

			        if (newWindowsSet.size() > oldWindowsSet.size()) {
			            System.out.println("A new tab has opened.");
			            newWindowsSet.removeAll(oldWindowsSet);
			            String newTabHandle = newWindowsSet.iterator().next();
			            WebController._controller.switchTo().window(newTabHandle);
			            System.out.println("New Tab Title: " + WebController._controller.getTitle());
			            Report.reportEvent("Information document should be open in new tab", "Information document is opened in new tab", "Pass", false);
			        } else {
			        	 Report.reportEvent("Information document should be open in new tab", "Information document is not opened in new tab", "Fail", true);
			        }
			    WebController._controller.switchTo().window(originalWindow);
				WebController.validateElementExistence(BackButton, "Back button");
				WebController.validateElementExistence(SendButton,"Send Button");
				WebController.webClick(SendButton,"Send Button");
				WebController.validateElementExistence(SuccessMsg, "Success message");
				WebController.validateElementExistence(bkToHomePage, "Back to home page button");
				WebController.validateElementExistence(portalManagerTitle, "Portal Manager");
				
				List<WebElement> rows=WebController.getWebElementList(portalManagerList);
				 if (rows == null || rows.isEmpty()) {
				        Report.reportEvent("Portal Managers  should be present", "Portal Managers are not found", "Fail", true);
				        return;
				    }
				for(int i=0;i<rows.size();i++) {
					 WebElement row = rows.get(i);
					 try {
				            String actualUserId = row.findElement(By.xpath("//div[@class='MuiGrid-root MuiGrid-direction-xs-row MuiGrid-grid-xs-3 css-1dlpkjl']")).getText().trim();
				            String actualName = row.findElement(By.xpath("//div[@class='MuiGrid-root MuiGrid-direction-xs-row MuiGrid-grid-xs-4 css-fiq9q0']")).getText().trim();
				            String actualEmail = row.findElement(By.xpath("//div[@class='MuiGrid-root MuiGrid-direction-xs-row MuiGrid-grid-xs-5 css-1r7ztuo']")).getText().trim();
				           
				            Report.reportEvent("The portal manager of userId: "+actualUserId+" should be displayed", "The portal manager of userId: "+actualUserId+" is displayed", "Pass", false);
				            Report.reportEvent("The portal manager of name: "+actualName+" should be displayed", "The portal manager of name: "+actualName+" is displayed", "Pass", false);
				            Report.reportEvent("The portal manager of email: "+actualEmail+" should be displayed", "The portal manager of email: "+actualEmail+" is displayed", "Pass", false);
				        } catch (Exception e) {
				            Report.reportEvent("The portal manager fields should be displayed", "The portal manager fields are not displayed", "Fail", true);
				        }
				}
		}
			

		
	}

