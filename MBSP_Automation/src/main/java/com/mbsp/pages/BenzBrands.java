package com.mbsp.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;



public class BenzBrands {
	
	public static String logo="xpath:=//a[@href=\"https://www.mercedes-benz.com/en/\"]";
	public static String logoText="xpath:=(//a[@href='https://www.mercedes-benz.com/en/'])[2]";
	public static String AMGLogo="xpath:=//img[@alt=\"Mercedes-AMG Logo\"]";
	public static String mayBach="xpath:=//a[@href=\"https://www.mercedes-benz.com/en/vehicles/mercedes-maybach/maybach-brand/\"]";
	public static String serviceLogo="xpath:=//img[@alt=\"Mercedes-Benz Financial Services Logo\"]";
	public static String bankLogo="xpath:=//img[@alt=\"Mercedes-Benz Bank Logo\"]";
	public static String athlonLogo="xpath:=//img[@alt=\"Athlon Logo\"]";
	
	public static String brandList="xpath:=//ul[@class='footer-brands']/li";
	
	public static void clickLogo(String element, String description) {
	    WebController.validateElementExistence(element, description);
	    WebController.webClick(element, description);
	}
	public static void clickAllLogos() {
	    clickLogo(logo, "Mercedes-Benz logo");
	    clickLogo(logoText, "Mercedes-Benz text");
	    clickLogo(AMGLogo, "AMG logo");
	    clickLogo(mayBach, "Maybach logo"); 
	    clickLogo(serviceLogo, "Mercedes-Benz Financial Services text");
	    clickLogo(bankLogo, "Mercedes-Benz Bank text");
	    clickLogo(athlonLogo, "ATHLON text");
	}
}
