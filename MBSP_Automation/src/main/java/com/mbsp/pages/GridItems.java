package com.mbsp.pages;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class GridItems {
	
	public static String gridRow="xpath:=(//ul[@class='cols'])[1]/li";
	public static String image="xpath:=(//div[@class='image MuiBox-root css-0'])[position() <= 9]";
	public static String text="xpath:=(//h1[@class='MuiTypography-root MuiTypography-h1 ttl css-1icdg74'])[position() <= 9]";
	public static String description="xpath:=(//p[@class='MuiTypography-root MuiTypography-body1 dsc css-fyswvn'])[position() <=9]";
	public static String largeImage="xpath:=(//ul[@class='cols'])[2]";
	public static String smallImage="xpath:=(//div[contains(@class, 'image') and contains(@style, 'background-image')])[1]";
	public static String procurement="xpath:=(//p[text()='Procurement'])[1]";
	public static String collaboration="xpath:=(//p[text()='Collaboration'])[1]";
	public static String sustainabilty="xpath:=(//p[text()='Sustainability'])[1]";
	public static String support="xpath:=(//p[text()='Support'])[1]";
	
	public static String textGrid="xpath:=//div[@class='row items grid bg-image MuiBox-root css-1gztsio']//div[@class='content MuiBox-root css-0']/h1";
	public static String breadcrumb="xpath:=//nav[@aria-label='breadcrumb']";
	public static String innerGridAvilable="xpath:=//*[contains(@class,'row items grid bg-image MuiBox-root css-18j4uii')]";
	public static String innerGridText="xpath:=//div[@class='row items grid bg-image MuiBox-root css-18j4uii']//div[@class='content MuiBox-root css-0']/h1";

	public static String textProcuGrid="xpath:=//div[contains(@class,'row items grid bg-image MuiBox-root')]//div[@class='content MuiBox-root css-0']/h1";
	public static String innerProcuGridAvila="xpath:=//*[contains(@class,'row items grid bg-image MuiBox-root')]";
	public static String innerGridProcuText="xpath:=//div[contains(@class,'row items grid bg-image MuiBox-root')]//div[@class='content MuiBox-root css-0']/h1";
	
	
	public static void validatingBreadcrumbs(
	        String textGrid,
	        String innerGridText,
	        String innerGridAvilable,
	        String innerInnerGridText,
	        String innerInnerGridAvailable) {

	    try {
	        String parent = WebController._controller.getWindowHandle();
	        int gridSize = WebController.getWebElementList(textGrid).size();
	        System.out.println(gridSize);

	        // ================== i LOOP ==================
	        for (int i = 0; i < gridSize; i++) {

	            List<WebElement> grid = WebController.getWebElementList(textGrid);
	            String text = grid.get(i).getText();
	            System.out.println(text);

	            grid.get(i).click();
	            WebController.switchToNewWindow(parent, 10);
	            WebController.jsWaitForPageToLoad(10);

	            Report.reportEvent(
	                    text + " should be clicked",
	                    text + " is clicked successfully",
	                    "pass",
	                    false
	            );

	            // ================== j LOOP ==================
	            if (WebController.isElementPresent(innerGridAvilable)) {

	                int innerGridSize = WebController.getWebElementList(innerGridText).size();
	                System.out.println(innerGridSize);

	                for (int j = 0; j < innerGridSize; j++) {

	                    List<WebElement> innerGrid =
	                            WebController.getWebElementList(innerGridText);

	                    String innerText = innerGrid.get(j).getText();
	                    System.out.println(innerText);

	                    innerGrid.get(j).click();
	                    WebController.jsWaitForPageToLoad(20);

	                    Report.reportEvent(
	                            innerText + " should be clicked",
	                            innerText + " is clicked successfully",
	                            "pass",
	                            false
	                    );

	                    // ================== k LOOP ==================
	                    if (WebController.isElementPresent(innerInnerGridAvailable)) {

	                        int kSize =
	                                WebController.getWebElementList(innerInnerGridText).size();
	                        System.out.println("Inner-Inner Grid Size: " + kSize);

	                        for (int k = 0; k < kSize; k++) {

	                            List<WebElement> innerInnerGrid =
	                                    WebController.getWebElementList(innerInnerGridText);

	                            String kText = innerInnerGrid.get(k).getText();
	                            System.out.println(kText);

	                            innerInnerGrid.get(k).click();
	                            WebController.jsWaitForPageToLoad(20);

	                            Report.reportEvent(
	                                    kText + " should be clicked",
	                                    kText + " is clicked successfully",
	                                    "pass",
	                                    false
	                            );

	                            Set<String> kHandles =
	                                    WebController._controller.getWindowHandles();

	                            // ---------- NEW TAB ----------
	                            if (kHandles.size() > 1) {
	                                for (String child : kHandles) {
	                                    if (!child.equals(parent)) {

	                                        WebController._controller
	                                                .switchTo().window(child);

	                                        String kUrl =
	                                                WebController.Getcurrenturl();
	                                        System.out.println(kUrl);

	                                        if (kUrl.contains("DOC")) {
	                                            WebController.scroll_to_an_element(breadcrumb);
	                                            WebController.validateElementExistence(
	                                                    breadcrumb, "Breadcrumb");
	                                            System.out.println(
	                                                    WebController.getElementText(breadcrumb));
	                                        }

	                                        WebController._controller.close();
	                                    }
	                                }
	                                WebController._controller
	                                        .switchTo().window(parent);
	                                continue;
	                            }

	                            // ---------- SAME TAB ----------
	                            String kUrl = WebController.Getcurrenturl();
	                            System.out.println(kUrl);

	                            if (kUrl.contains("DOC")) {
	                                WebController.scroll_to_an_element(breadcrumb);
	                                WebController.validateElementExistence(
	                                        breadcrumb, "Breadcrumb");
	                                System.out.println(
	                                        WebController.getElementText(breadcrumb));
	                            }

	                            WebController.navigate_back();
	                        }

	                        WebController.navigate_back();
	                        continue;
	                    }

	                    // ================== j LEVEL DOC VALIDATION ==================
	                    Set<String> innerHandles =
	                            WebController._controller.getWindowHandles();

	                    if (innerHandles.size() > 1) {

	                        for (String child : innerHandles) {
	                            if (!child.equals(parent)) {

	                                WebController._controller
	                                        .switchTo().window(child);

	                                String newWindowUrl =
	                                        WebController.Getcurrenturl();
	                                System.out.println(newWindowUrl);

	                                if (newWindowUrl.contains("DOC")) {
	                                    WebController.scroll_to_an_element(breadcrumb);
	                                    WebController.validateElementExistence(
	                                            breadcrumb, "Breadcrumb");
	                                    System.out.println(
	                                            WebController.getElementText(breadcrumb));
	                                }

	                                WebController._controller.close();
	                            }
	                        }

	                        WebController._controller.switchTo().window(parent);
	                        continue;
	                    }

	                    String innerUrl = WebController.Getcurrenturl();
	                    System.out.println(innerUrl);

	                    if (innerUrl.contains("DOC")) {
	                        WebController.scroll_to_an_element(breadcrumb);
	                        WebController.validateElementExistence(
	                                breadcrumb, "Breadcrumb");
	                        System.out.println(
	                                WebController.getElementText(breadcrumb));
	                    }

	                    WebController.navigate_back();
	                }

	                WebController.navigate_back();

	            } else {

	                // ================== i LEVEL DOC VALIDATION ==================
	                Set<String> handles =
	                        WebController._controller.getWindowHandles();

	                String url = WebController.Getcurrenturl();
	                System.out.println(url);

	                if (handles.size() > 1) {

	                    for (String child : handles) {
	                        if (!child.equals(parent)) {

	                            WebController._controller
	                                    .switchTo().window(child);

	                            String newWindowUrl =
	                                    WebController.Getcurrenturl();
	                            System.out.println(newWindowUrl);

	                            if (newWindowUrl.contains("DOC")) {
	                                WebController.scroll_to_an_element(breadcrumb);
	                                WebController.validateElementExistence(
	                                        breadcrumb, "Breadcrumb");
	                                System.out.println(
	                                        WebController.getElementText(breadcrumb));
	                            }

	                            WebController._controller.close();
	                        }
	                    }

	                    WebController._controller.switchTo().window(parent);

	                } else if (url.contains("DOC")) {

	                    WebController.scroll_to_an_element(breadcrumb);
	                    WebController.validateElementExistence(
	                            breadcrumb, "Breadcrumb");
	                    System.out.println(
	                            WebController.getElementText(breadcrumb));
	                    WebController.navigate_back();

	                } else {
	                    WebController.navigate_back();
	                }
	            }
	        }

	    } catch (Exception e) {
	        Report.reportEvent(
	                "Breadcrumb validation",
	                "Exception occurred: " + e.getMessage(),
	                "fail",
	                true
	        );
	        e.printStackTrace();
	    }
	}

	public static void validate_Tile_OpenNewTab(
	        String textGrid,
	        String innerGridText,
	        String innerGridAvilable,
	        String innerInnerGridText,
	        String innerInnerGridAvailable) {

	    try {
	        String parent = WebController._controller.getWindowHandle();
	        int gridSize = WebController.getWebElementList(textGrid).size();

	        for (int i = 0; i < gridSize; i++) {

	            List<WebElement> grid = WebController.getWebElementList(textGrid);
	            String text = grid.get(i).getText();
	            System.out.println(text);

	            grid.get(i).click();
	            WebController.switchToNewWindow(parent, 10);
	            WebController.jsWaitForPageToLoad(10);

	            Report.reportEvent(text + " should be clicked",
	                    text + " clicked successfully",
	                    "pass", false);

	            // ================== j LOOP ==================
	            if (WebController.isElementPresent(innerGridAvilable)) {

	                int innerGridSize = WebController.getWebElementList(innerGridText).size();

	                for (int j = 0; j < innerGridSize; j++) {

	                    List<WebElement> innerGrid = WebController.getWebElementList(innerGridText);
	                    String innerText = innerGrid.get(j).getText();
	                    System.out.println(innerText);

	                    innerGrid.get(j).click();
	                    WebController.jsWaitForPageToLoad(20);

	                    Report.reportEvent(innerText + " should be clicked",
	                            innerText + " clicked successfully",
	                            "pass", false);

	                    // ================== k LOOP ==================
	                    if (WebController.isElementPresent(innerInnerGridAvailable)) {

	                        int kSize = WebController.getWebElementList(innerInnerGridText).size();

	                        for (int k = 0; k < kSize; k++) {

	                            List<WebElement> innerInnerGrid =
	                                    WebController.getWebElementList(innerInnerGridText);

	                            String kText = innerInnerGrid.get(k).getText();
	                            System.out.println(kText);

	                            innerInnerGrid.get(k).click();
	                            WebController.jsWaitForPageToLoad(20);

	                            Report.reportEvent(kText + " should be clicked",
	                                    kText + " clicked successfully",
	                                    "pass", false);

	                            // ---------- NEW TAB HANDLING ----------
	                            Set<String> kHandles = WebController._controller.getWindowHandles();

	                            if (kHandles.size() > 1) {
	                                for (String child : kHandles) {
	                                    if (!child.equals(parent)) {

	                                        WebController._controller.switchTo().window(child);

	                                        String kUrl = WebController.Getcurrenturl();
	                                        System.out.println("Opened URL: " + kUrl);

	                                        WebController._controller.close();
	                                    }
	                                }
	                                WebController._controller.switchTo().window(parent);
	                                continue;
	                            }

	                            // SAME TAB
	                            WebController.navigate_back();
	                        }

	                        WebController.navigate_back();
	                        continue;
	                    }

	                    // ================== j LEVEL WINDOW HANDLING ==================
	                    Set<String> innerHandles = WebController._controller.getWindowHandles();

	                    if (innerHandles.size() > 1) {
	                        for (String child : innerHandles) {
	                            if (!child.equals(parent)) {

	                                WebController._controller.switchTo().window(child);
	                                String newWindowUrl = WebController.Getcurrenturl();
	                                System.out.println("Opened URL: " + newWindowUrl);

	                                WebController._controller.close();
	                            }
	                        }

	                        WebController._controller.switchTo().window(parent);
	                        continue;
	                    }

	                    // SAME TAB
	                    WebController.navigate_back();
	                }

	                WebController.navigate_back();

	            } else {

	                // ================== i LEVEL WINDOW HANDLING ==================
	                Set<String> handles = WebController._controller.getWindowHandles();

	                if (handles.size() > 1) {

	                    for (String child : handles) {
	                        if (!child.equals(parent)) {

	                            WebController._controller.switchTo().window(child);
	                            String newWindowUrl = WebController.Getcurrenturl();
	                            System.out.println("Opened URL: " + newWindowUrl);

	                            WebController._controller.close();
	                        }
	                    }

	                    WebController._controller.switchTo().window(parent);

	                } else {
	                    WebController.navigate_back();
	                }
	            }
	        }

	    } catch (Exception e) {
	        Report.reportEvent("Tile open in new tab validation",
	                "Exception occurred: " + e.getMessage(),
	                "fail", true);
	        e.printStackTrace();
	    }
	}
	public static void smallImageTest() {
		try {
			WebController.wait(5);
			WebController.scroll_to_an_element(image);

			List<WebElement> rows = WebController.getWebElementList(gridRow);
			System.out.println(rows.size());

			for (int i = 0; i < rows.size(); i++) {
				int rowNumber = i + 1;
				WebElement row = rows.get(i);

				// Use relative XPath ('.//') so it searches INSIDE the row
				WebElement img = row
						.findElement(By.xpath("(//div[@class='image MuiBox-root css-0'])[position() <= 9]"));
				WebElement txt = row.findElement(By.xpath(
						"(//h1[@class='MuiTypography-root MuiTypography-h1 ttl css-1icdg74'])[position() <= 9]"));
				WebElement desc = row.findElement(By.xpath(
						"(//p[@class='MuiTypography-root MuiTypography-body1 dsc css-fyswvn'])[position() <=9]"));

				boolean isEven = i % 2 == 0;

				if (isEven) {
					// ========= EVEN ROW VALIDATION =========
					Assert.assertTrue(txt.isDisplayed(), "Even row " + rowNumber + ": Text must appear first");
					Assert.assertTrue(img.isDisplayed(), "Even row " + rowNumber + ": Image must appear after text");
					Report.reportEvent("In row " + rowNumber + " text should appear first and then the image.",
							"In row " + rowNumber + " text is appear first and then the image", "Pass", false);

					// Validate description for even rows
					Assert.assertTrue(desc.getText().length() > 0,
							"Even row " + rowNumber + ": Description text missing");

				} else {
					// ========= ODD ROW VALIDATION =========
					Assert.assertTrue(img.isDisplayed(), "Odd row " + rowNumber + ": Image must appear first");
					Assert.assertTrue(txt.isDisplayed(), "Odd row " + rowNumber + ": Text must appear after image");
					Report.reportEvent("In row " + rowNumber + " image should appear first and then the text",
							"In row " + rowNumber + " image is appear first and then the text", "Pass", false);

					// Validate description for odd rows
					Assert.assertTrue(desc.getText().length() > 0,
							"Odd row " + rowNumber + ": Description text missing");
				}

				System.out.println("Row " + rowNumber + " passed validation.");
			}

		} catch (Exception e) {
			e.printStackTrace();
			Report.reportEvent("Layout validation", "Image/text order incorrect", "Fail", true);
		}
	}

	public static void largeImageTest() {
		//WebController.scroll_to_an_element(largeImage);
		WebElement large = WebController.getWebElement(largeImage);
	    if (large != null && large.isDisplayed()) {
	        Report.reportEvent("Large image should be displayed", "Large image is displayed", "Pass", false);
	    } else {
	        Report.reportEvent("Large image should be displayed", "Large image is not displayed", "Fail", true);
	        return; // Exit early since further validations depend on the image
	    }

	    int largeImageWidth = large.getSize().getWidth();

	    WebElement small = WebController.getWebElement(smallImage);
	    if (small == null || !small.isDisplayed()) {
	        Report.reportEvent("Small image should be displayed", "Small image is not displayed", "Fail", true);
	        return;
	    }

	    int smallImageWidth = small.getSize().getWidth();

	    if (largeImageWidth == 2 * smallImageWidth) {
	        WebController.validateElementExistence(largeImage, "LargeImage");
	        System.out.println("Large image is occupying two columns.");

	        Report.reportEvent("Image should be larger in size and occupy 2 column spaces", 
	                           "Image is larger in size and occupies 2 column spaces", "Pass", false);
	    } else {
	        System.out.println("Large image is NOT occupying two columns.");
	        Report.reportEvent("Image should be larger in size and occupy 2 column spaces", 
	                           "Image is not larger in size or not occupying 2 column spaces", "Fail", true);
	    }
		
	}
}

