package com.mbsp.pages;

import org.openqa.selenium.WebElement;

import com.mbsp.frameworkUtiles.ExcelUtil;
import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class PortalManager {
public static String EditProfilebtn="xpath:=//button[contains(text(), 'Edit Profile')]";
	
	public static void ValidatePortalManagerTool() {
		WebController.wait(5);
		
		WebController.webClick(ReUsableObjects.personIcon(), "Person Icon");
		WebController.validateElementExistence(ReUsableObjects.normalizeText("Portal Manager Tool"), "Portal Manager Tool");
		WebController.webClick(ReUsableObjects.normalizeText("Portal Manager Tool"), "Portal Manager Tool");
		WebController.wait(1);
		//On clicking Portal Manager Tool Alice to open in a new tab is yet to be configured
		
	}
}
