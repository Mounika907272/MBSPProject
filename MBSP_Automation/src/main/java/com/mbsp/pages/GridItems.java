package com.mbsp.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class GridItems {
	
	public static String gridRow="xpath:=(//ul[@class='cols'])[3]/li";
	public static String image="xpath:=//div[@class='image MuiBox-root css-0']";
	public static String text="xpath:=//div[@class='content MuiBox-root css-0']";
	public static String largeImage="xpath:=(//div[contains(@class, 'image') and contains(@style, 'background-image')])[6]";
	public static String smallImage="xpath:=(//div[contains(@class, 'image') and contains(@style, 'background-image')])[1]";
	
	public static void smallImageTest() {
	        try {
	        	WebController.wait(2);
	        	WebController.scroll_to_an_element(image);
	        	
	        	 List<WebElement> gridRows=WebController.getWebElementList(gridRow);
	        	 WebController.wait(2);
	        //	WebController.validateElementExistence(gridRow, "Grid layout");
	        	 WebController.wait(3);
	        	 
	        	 for (int i = 1; i <gridRows.size(); i++) {
	                 WebElement row = gridRows.get(i);
	                 
	                 // Locate image and text elements within the row
	                 List<WebElement> images = row.findElements(By.xpath(image));
	                 List<WebElement> texts = row.findElements(By.xpath(text));
	                 
	                
	                 // Verify structure based on even/odd row index
	                 if (!images.isEmpty() && !texts.isEmpty()) {
	                	 if (i % 2 == 0) {  // Even row (Index starts from 0, so 0,2,4 are considered even)
	                		 Assert.assertTrue(texts.get(0).isDisplayed(), "Text should be displayed first in even rows");
	                		 WebController.validateElementExistence(gridRows.get(i), "Grid layout");
	                		 Assert.assertTrue(images.get(0).isDisplayed(), "Image should be displayed after text in even rows");
	                		 WebController.validateElementExistence(ReUsableObjects.gridTitle("Multi-factor authentication"), "Small image grid text");
	                		 WebController.validateElementExistence(ReUsableObjects.gridDescription("Click here to get to the article"), "Small image grid description");
	                	} else {  // Odd row
	                		Assert.assertTrue(images.get(0).isDisplayed(), "Image should be displayed first in odd rows");
	                		Assert.assertTrue(texts.get(0).isDisplayed(), "Text should be displayed after image in odd rows");
	                		WebController.validateElementExistence(ReUsableObjects.gridTitle("Whistleblower System BPO"), "Small image grid text");
		                	WebController.validateElementExistence(ReUsableObjects.gridDescription("Click here to get to the article"), "Small image grid description");
	                	}
	                 }else {
	                	 System.out.println("Skipping row " + (i) + " as elements were not found.");
	                 }

	                 System.out.println("Row " + (i) + " passed validation.");
	             }
	        	Report.reportEvent("Text should be displayed first in even rows and Image should be displayed after text in even rows", "Text is displayed first in even rows and Image is displayed after text in even rows", "Pass", false);
	        	Report.reportEvent("Image should be displayed first in odd rows and Text should be displayed after image in odd rows", "Image is displayed first in odd rows and Text is displayed after image in odd rows", "Pass", false);
	        } catch (Exception e) {
	            e.printStackTrace();
	            Report.reportEvent("Image and text should be displayed in proper way", "Image and text is not displayed in proper way", "Fail", true);
	        }
	    }
	public static void largeImageTest() {
		WebElement large=WebController.getWebElement(largeImage);
		int largeImageWidth = large.getSize().getWidth();
		
		WebElement small=WebController.getWebElement(smallImage);
		int smallImageWidth = small.getSize().getWidth();
		
		if (largeImageWidth == 2 * smallImageWidth) {
			WebController.validateElementExistence(largeImage, "LargeImage");
			 System.out.println("Large image is occupying two columns.");
			WebController.validateElementExistence(ReUsableObjects.gridTitle("Supplier-Workshop Wiring Harness"), "Name of the grid");
			WebController.validateElementExistence(ReUsableObjects.gridDescription("Click here to get to the article"), "Description of the grid");
		    Report.reportEvent("Image should be larger in size and occupied 2 column spaces (of small image)", "Image is larger in size and occupied 2 column spaces (of small image)", "Pass", false);
		} else {
		    System.out.println("Large image is NOT occupying two columns.");
		    Report.reportEvent("Image should be larger in size and occupied 2 column spaces (of small image)", "Image is not larger in size and occupied 2 column spaces (of small image)", "Fail", true);
		}
		
	}
}

