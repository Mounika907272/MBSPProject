package com.mbsp.frameworkUtiles;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.google.common.base.Function;




public class WebController {

	public static WebDriver _controller;
	public static JavascriptExecutor _js;
	
	public static void launch(String url) {
		
		try {
			String browser=PropertiesFileUtil.getConfigValue("browser");
			if(browser.equalsIgnoreCase("chrome") || browser.equalsIgnoreCase("googlechrome")) {
				System.setProperty("webdriver.chrome.driver", Constants._chrome_Driver);
				_controller=new ChromeDriver();
			}else if (browser.equalsIgnoreCase("edge") || browser.equalsIgnoreCase("msedge")) {
				System.setProperty("webdriver.edge.driver", Constants._msedge_Driver);
				_controller = new EdgeDriver();
			} else if (browser.equalsIgnoreCase("mozilla") || browser.equalsIgnoreCase("mozilla firefox")
					|| browser.equalsIgnoreCase("firefox")) {
				System.setProperty("webdriver.gecko.driver", Constants._gecko_Driver);
				_controller = new FirefoxDriver();
			}else
				System.out.println("Please provid valide browser name");
			_js = (JavascriptExecutor) _controller;
			_controller.manage().window().maximize();
			_controller.navigate().to(PropertiesFileUtil.getConfigValue(url));
			_controller.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static void implicit_wait() {
		_controller.manage().timeouts().implicitlyWait(180, TimeUnit.SECONDS);
	}

	public static String getPageTitle() {
		try {
			return _controller.getTitle();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * @author HARISA
	 * @return image in base64 format
	 */
	public static String captureScreenshotAsBase64() {
		String screenshotBase64 = null;
		try {
			screenshotBase64 = ((TakesScreenshot) _controller).getScreenshotAs(OutputType.BASE64);
			screenshotBase64 = "data:image/gif;base64," + screenshotBase64;
			return screenshotBase64;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return screenshotBase64;
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @param fieldName
	 */
	public static void jsClick(String object_locator, String fieldName) {
		try {
			_js.executeScript("arguments[0].click();", getWebElement(object_locator));
			Report.reportEvent(fieldName + " Should be clicked", fieldName + " is Clicked", "Pass", false);

		} catch (Exception e) {
			Report.reportEvent(fieldName + " Should be clicked", "Failed to click on " + fieldName, "Fail", true);
			System.out.println("Failed click on a web element=" + object_locator);
		}
	}

	public static void click_Webelement(WebElement element, String element_name) {
		try {
			if (PropertiesFileUtil.getConfigValue("browser").equalsIgnoreCase("ie")) {
				_js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;');", element);
				_js.executeScript("arguments[0].click();", element);
				Report.reportEvent(element_name + " Should be clicked", element_name + " is Clicked", "Pass", false);
			} else {
				_js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;');", element);
				element.click();
				Report.reportEvent(element_name + " Should be clicked", element_name + " is Clicked", "Pass", false);
			}
		} catch (Exception e) {
			Report.reportEvent(element_name + " Should be clicked", "Failed to click on " + element_name, "Fail", true);
			System.out.println("Failed click on a web element=" + element);
		}
	}

	/**
	 * @author HARISA
	 * @param objectLocator
	 * @param fieldName
	 */
	public static void webClick(String objectLocator, String fieldName) {
		try {
			if (PropertiesFileUtil.getConfigValue("browser").equalsIgnoreCase("ie")) {
				if (waitForElementToDisplay(objectLocator, 5)) {
					scroll_to_an_element(objectLocator);
					_js.executeScript("arguments[0].click();", getWebElement(objectLocator));
					Report.reportEvent(fieldName + " Should be clicked", fieldName + " is Clicked", "Pass", false);
				} else {
					Report.reportEvent(fieldName + " Should be clicked", "Failed to click on " + fieldName, "Fail",
							true);
					System.out.println("Failed click on a web element=" + objectLocator);
				}
			} else {
				if (waitForElementToDisplay(objectLocator, 5)) {
					scroll_to_an_element(objectLocator);
					getWebElement(objectLocator).click();
					Report.reportEvent(fieldName + " Should be clicked", fieldName + " is Clicked", "Pass", false);
				} else {
					Report.reportEvent(fieldName + " Should be clicked", "Failed to click on " + fieldName, "Fail", true);
					System.out.println("Failed click on a web element=" + objectLocator);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @param text
	 * @param fieldName
	 */

	public static void enterText(String object_locator, String text, String fieldName) {
		try {
			if (waitForElementToDisplay(object_locator, 10)) {
				getWebElement(object_locator).clear();
				getWebElement(object_locator).sendKeys(text);
				Report.reportEvent(text + " should be entered into " + fieldName + " Text field",
						text + " is entered into " + fieldName + " Text field", "Pass", false);
			} else {
				Report.reportEvent(text + " should be entered into " + fieldName + " Text field",
						"Failed to Enter " + text + " into " + fieldName + " Text field", "Fail", true);
				System.out.println("Failed click on a web element=" + object_locator);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void enterDynamicText(String object_locator, String text, String fieldName) {
		try {
			if (waitForElementToClickable(object_locator, 10)) {
				getWebElement(object_locator).clear();
				getWebElement(object_locator).sendKeys(text);
				Report.reportEvent(text + " should be entered into " + fieldName + " Text field",
						text + " is entered into " + fieldName + " Text field", "Pass", false);
			} else {
				Report.reportEvent(text + " should be entered into " + fieldName + " Text field",
						"Failed to Enter " + text + " into " + fieldName + " Text field", "Fail", true);
				System.out.println("Failed click on a web element=" + object_locator);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 * @param Object_locator
	 * @param timeinSeconds
	 * @return
	 */
	public static boolean waitForElementToClickable(String Object_locator, int timeinSeconds) {
		try {
			WebDriverWait wait = new WebDriverWait(_controller, timeinSeconds);
			wait.until(ExpectedConditions.elementToBeClickable(getWebElement(Object_locator)));
			_js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;');",
					getWebElement(Object_locator));
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public static boolean waitForElementTovisible(String Object_locator, int timeinSeconds) {
		try {
			WebDriverWait wait = new WebDriverWait(_controller, timeinSeconds);
			wait.until(ExpectedConditions.visibilityOf(getWebElement(Object_locator)));
			_js.executeScript("arguments[0].setAttribute('style', 'border: 2px solid red;');",
					getWebElement(Object_locator));
			return true;
		} catch (Exception e) {
			return false;
		}
	}
	public static boolean switchToNewWindow(String parentHandle, int timeInSeconds) {
	    try {
	        WebDriverWait wait = new WebDriverWait(_controller, timeInSeconds);
	        wait.until(driver -> driver.getWindowHandles().size() > 1);

	        for (String handle : _controller.getWindowHandles()) {
	            if (!handle.equals(parentHandle)) {
	                _controller.switchTo().window(handle);
	                return true;
	            }
	        }
	        return false;
	    } catch (Exception e) {
	        return false;
	    }
	}
	/**
	 * @author HARISA
	 * @param object_locator
	 * @return
	 */
	public static WebElement getWebElement(String object_locator) {
		By bylocator = null;
		try {
			String locator[] = object_locator.split(":=");
			String locator_type = locator[0];
			String locator_value = locator[1];
			if (locator_type.equalsIgnoreCase("xpath"))
				bylocator = By.xpath(locator_value);
			else if (locator_type.equalsIgnoreCase("css"))
				bylocator = By.cssSelector(locator_value);
			else if (locator_type.equalsIgnoreCase("name"))
				bylocator = By.name(locator_value);
			else if (locator_type.equalsIgnoreCase("id"))
				bylocator = By.id(locator_value);
			else if (locator_type.equalsIgnoreCase("link"))
				bylocator = By.linkText(locator_value);
			else if (locator_type.equalsIgnoreCase("class"))
				bylocator = By.className(locator_value);
			else if (locator_type.equalsIgnoreCase("prtialLink"))
				bylocator = By.partialLinkText(locator_value);
			else if (locator_type.equalsIgnoreCase("tagname"))
				bylocator = By.tagName(locator_value);
			else
				Report.reportEvent("Locator type and locator value should be maintained properly",
						"Locator type=" + locator_type + " and locator value" + locator_value + " are not matching",
						"Fail", false);
			/*
			 * WebDriverWait wait=new WebDriverWait(_controller, 30);
			 * wait.until(ExpectedConditions.visibilityOf(_controller.findElement(bylocator)
			 * ));
			 */
			return _controller.findElement(bylocator);
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @return
	 */
	public static By getlocator(String object_locator) {
		try {
			String locator[] = object_locator.split(":=");
			String locator_type = locator[0];
			String locator_value = locator[1];
			if (locator_type.equalsIgnoreCase("xpath"))
				return By.xpath(locator_value);
			else if (locator_type.equalsIgnoreCase("css"))
				return By.cssSelector(locator_value);
			else if (locator_type.equalsIgnoreCase("name"))
				return By.name(locator_value);
			else if (locator_type.equalsIgnoreCase("id"))
				return By.id(locator_value);
			else if (locator_type.equalsIgnoreCase("link"))
				return By.linkText(locator_value);
			else if (locator_type.equalsIgnoreCase("class"))
				return By.className(locator_value);
			else if (locator_type.equalsIgnoreCase("prtialLink"))
				return By.partialLinkText(locator_value);
			else if (locator_type.equalsIgnoreCase("tagname"))
				return By.tagName(locator_value);
			else
				Report.reportEvent("Locator type and locator value should be maintained properly",
						"Locator type=" + locator_type + " and locator value" + locator_value + " are not matching",
						"Fail", false);
		} catch (Exception e) {
			return null;
		}
		return null;
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @return
	 */
	public static WebElement getDynamicElement(String byType, String locatorValue) {
		try {
			String locator = byType + ":=" + locatorValue;
			WebDriverWait wait = new WebDriverWait(_controller, 10);
			wait.until(ExpectedConditions.elementToBeClickable(getWebElement(locator)));
			return getWebElement(locator);
		} catch (Exception e) {
			return null;
		}
	}

	public static String getDynamicByLocatorByText(String locatorValue) {
		try {
			//locatorValue = "//*[text()='" + locatorValue + "']";
			locatorValue = "//a[@href='" + locatorValue + "']";
					
			String locator = "xpath" + ":=" + locatorValue;
			return locator;
		} catch (Exception e) {
			return null;
		}
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @param fieldName
	 */
	public static boolean validateElementExistence(String object_locator, String fieldName) {
		boolean flag = false;
		String field_Text = fieldName;
		try {
			waitForElementToDisplay(object_locator, 10);
			if (waitForElementTovisible(object_locator, 10)) {
				Report.reportEvent(field_Text + " Should be displayed on the UI",
						field_Text + " is displayed on the UI", "Pass", false);
				flag = true;
			} else {
				Report.reportEvent(field_Text + " Should be displayed on the UI",
						field_Text + " is not displayed on the UI", "Fail", true);
				flag = false;
			}
			return flag;

		} catch (Exception e) {
			Report.reportEvent(field_Text + " Should be displayed on the UI",
					field_Text + " is not displayed on the UI", "Fail", true);
			e.printStackTrace();
		}
		return flag;
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @param fieldName
	 */
	public static void validateElementExistence(WebElement object_locator, String fieldName) {
		String field_Text = fieldName;
		try {
			if (object_locator.isDisplayed()) {
				Report.reportEvent(field_Text + " Should be displayed on the UI",
						field_Text + " is displayed on the UI", "Pass", false);
			} else
				Report.reportEvent(field_Text + " Should be displayed on the UI",
						field_Text + " is not displayed on the UI", "Fail", true);

		} catch (Exception e) {
			Report.reportEvent(field_Text + " Should be displayed on the UI",
					field_Text + " is not displayed on the UI", "Fail", true);
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @return
	 */
	public static ArrayList<WebElement> getWebElementList(String object_locator) {
		try {
			waitForElementToClickable(object_locator, 10);
			return (ArrayList<WebElement>) _controller.findElements(getlocator(object_locator));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @param imagePath
	 * @param typeOfFile
	 */
	public static void attacheFile(String object_locator, String imagePath, String typeOfFile) {
		try {
			Thread.sleep(2000);
			getWebElement(object_locator).sendKeys(imagePath);
			Report.reportEvent("Given " + typeOfFile + " file must be attached",
					"Given " + typeOfFile + " file is attached", "Pass", false);
		} catch (Exception e) {
			Report.reportEvent("Given " + typeOfFile + " file must be attached",
					"Given " + typeOfFile + " file is not attached", "Fail", true);
			e.printStackTrace();
		}

	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @param string
	 */
	public static void enterText(String object_locator, Keys string) {
		try {
			getWebElement(object_locator).sendKeys(string);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void enterText(WebElement elelent, Keys keyboardKey) {
		try {
			elelent.sendKeys(keyboardKey);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 * @param String
	 */
	public static void setTextToClipBoard(String aString) {
		StringSelection stringSelection = new StringSelection(aString);
		Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		clipboard.setContents(stringSelection, null);
	}

	/**
	 * @author HARISA
	 */
	public static void enterTextFormClipBoard() {
		try {
			Robot rb = new Robot();
			rb.keyPress(KeyEvent.VK_CONTROL);
			rb.keyPress(KeyEvent.VK_V);
			rb.keyRelease(KeyEvent.VK_CONTROL);
			rb.keyRelease(KeyEvent.VK_V);
			Thread.sleep(1000);
			rb.keyPress(KeyEvent.VK_ENTER);
			rb.keyRelease(KeyEvent.VK_ENTER);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 * @param documentAbsPath
	 */
	public static void attachDocument(String documentAbsPath) {
		try {
			Thread.sleep(1000);
			setTextToClipBoard(documentAbsPath);
			enterTextFormClipBoard();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @param text
	 * @param fieldName
	 */
	
	/**
	 * @author HARISA
	 * @param frameElementObj
	 */
	public static void switchToFrame(String frameElementObj) {
		try {
			waitForElementToDisplay(frameElementObj, 20);
			_controller.switchTo().frame(getWebElement(frameElementObj));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 */
	public static void switchBackFromFrame() {
		try {
			_controller.switchTo().defaultContent();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 * @param obj
	 * @param seconds
	 * @return
	 */
	public static boolean waitForElementToDisplay(final String obj, int seconds) {
		try {
			FluentWait<WebDriver> wait = new FluentWait<WebDriver>(_controller);
			wait.pollingEvery(Duration.ofMillis(100));
			wait.withTimeout(Duration.ofSeconds(seconds));
			wait.ignoring(NoSuchElementException.class);
			WebElement element = wait.until(new Function<WebDriver, WebElement>() {
				public WebElement apply(WebDriver arg0) {
					WebElement ele = arg0.findElement(getlocator(obj));
					if (ele.isDisplayed()) {
						return ele;
					} else {
						return ele;
					}
				}
			});
			if (element.isDisplayed()) {
				return true;
			} else
				return false;

		} catch (Exception e) {
			// e.printStackTrace();
			return false;
		}
	}

	/**
	 * @author HARISA
	 * @param object_locatorSrc
	 * @param object_locatorDest
	 * @param elementText1
	 * @param elementText2
	 */
	public static void dragAndDropElements(String object_locatorSrc, String object_locatorDest, String elementText1,
			String elementText2) {
		try {
			Actions act = new Actions(_controller);
			act.dragAndDrop(getWebElement(object_locatorSrc), getWebElement(object_locatorDest)).build().perform();
			Report.reportEvent(elementText1 + " Should be draged and droped on " + elementText2,
					elementText1 + " is draged and droped on " + elementText2, "Pass", true);
		} catch (Exception e) {
			Report.reportEvent(elementText1 + " Should be draged and droped on " + elementText2,
					elementText1 + " is failed to draged and droped on " + elementText2, "Fail", true);
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 */
	public static void acceptAlert() {
		try {
			Alert alert = _controller.switchTo().alert();
			alert.accept();
			Report.reportEvent("OK/Accept button should be clicked", "OK/Accept button is clicked", "Pass", false);
		} catch (Exception e) {
			Report.reportEvent("OK/Accept button should be clicked", "Failed to select OK/Accept button", "Fail", true);
			e.printStackTrace();
		}
	}

	/**
	 * @author HARISA
	 * @param object_locator
	 * @param fieldName
	 */
	public static void validateBorderColor(String object_locator, String fieldName) {
		try {
			String borderColorBefore = getWebElement(object_locator).getCssValue("border-color");
			webClick(object_locator, fieldName);
			Thread.sleep(1000);
			String borderColorAfter = getWebElement(object_locator).getCssValue("border-color");
			if ((borderColorBefore != borderColorAfter) && borderColorAfter == "#000") {
				Report.reportEvent("Border color must be changed form Grey to Black",
						"Border color is changed form Grey to Black", "Pass", false);
			} else
				Report.reportEvent("Border color must be changed form Grey to Black",
						"Border color is not changed form Grey to Black", "Pass", false);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void wait(int time_in_seconds) {
		try {
			Thread.sleep(time_in_seconds * 1000);
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public static void quitBrowser() {
		try {
			_controller.quit();
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	public static void navigate_back() {
		try {
			_controller.navigate().back();
			wait(3);
		} catch (Exception e) {

		}
	}

	public static void navigate_to(String url) {
		try {
			_controller.get(url);
			wait(3);
			Report.reportEvent(url + " should be navigated", "Navigated to " + url, "pass", false);
			_controller.manage().timeouts().implicitlyWait(180, TimeUnit.SECONDS);
		} catch (Exception e) {
			Report.reportEvent(url + " should be navigated", "failed Navigate to " + url, "Fail", false);
		}
	}

	public static void navigate_forward() {
		try {
			_controller.navigate().forward();
			wait(3);
		} catch (Exception e) {

		}
	}

	public static void refresh_page() {
		try {
			_controller.navigate().refresh();
		} catch (Exception e) {

		}
	}

	public static void switchWindow() {
		try {
			String main_win = _controller.getWindowHandle();
			Set<String> win_set = new HashSet<String>();
			win_set = _controller.getWindowHandles();
			for (String win : win_set) {
				if (!win.equals(main_win)) {
					_controller.switchTo().window(win);
					System.out.println(_controller.getWindowHandle());
					_controller.manage().window().maximize();
					implicit_wait();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void switchbackWindow() {
		try {
			jsWaitForPageToLoad(120);
			String curr_win = _controller.getWindowHandle();
			Set<String> win_set = new HashSet<String>();
			win_set = _controller.getWindowHandles();
			for (String win : win_set) {
				if (curr_win.equals(win)) {
					_controller.switchTo().window(curr_win);
					_controller.close();
				}
			}
			win_set = _controller.getWindowHandles();
			for (String win : win_set) {
				_controller.switchTo().window(win);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static boolean isloadComplete() {
		return ((JavascriptExecutor) _controller).executeScript("return document.readyState").equals("loaded")
				|| ((JavascriptExecutor) _controller).executeScript("return document.readyState").equals("complete");
	}

	public static void jsWaitForPageToLoad(int timeOutInSeconds) {
		JavascriptExecutor js = (JavascriptExecutor) _controller;
		String jsCommand = "return document.readyState";
		if (js.executeScript(jsCommand).toString().equals("complete")) {
			return;
		}

		for (int i = 0; i < timeOutInSeconds; i++) {
			wait(3);
			if (js.executeScript(jsCommand).toString().equals("complete")) {
				break;
			}
		}
	}

	public static String getElementText(String object_locator) {
		try {
			return getWebElement(object_locator).getText();
		} catch (Exception e) {
			return null;
		}
	}

	public static String getElementText(WebElement element) {
		try {
			return element.getText();
		} catch (Exception e) {
			return null;
		}
	}

	public static String getElementAttributeValue(String object_locator, String attribute) {
		try {
			return getWebElement(object_locator).getAttribute(attribute);
		} catch (Exception e) {
			return null;
		}
	}

	public static void move_to_an_element(String object_locator) {
		try {
			Actions acton = new Actions(_controller);
			acton.moveToElement(getWebElement(object_locator)).build().perform();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void move_to_an_element(WebElement element) {
		try {
			Actions acton = new Actions(_controller);
			acton.moveToElement(element).build().perform();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void scroll_to_an_element(String object_locator) {
		try {
			((JavascriptExecutor) _controller).executeScript("arguments[0].scrollIntoView(true);",
					getWebElement(object_locator));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static boolean isExist(String object_locator) {
		try {
			getWebElement(object_locator).isDisplayed();
			return true;
		} catch (Exception e) {
			return false;
			// TODO: handle exception
		}
	}

	public static boolean waitforElementToInvisible(String object_locator, int timeInSeconds) {
		
			try {
				WebDriverWait wait = new WebDriverWait(_controller, timeInSeconds);
				wait.until(ExpectedConditions.invisibilityOfElementLocated(getlocator(object_locator)));
				return true;
			} catch (Exception e) {
				return false;
			}
		}
	

	
	public static void shadowRoot() {
		_js = (JavascriptExecutor)_controller;
		WebController.wait(2);
		WebElement ele = 
				(WebElement)_js.executeScript("return document.querySelector(\"#usercentrics-cmp-ui\").shadowRoot.querySelector('button[aria-label=\"Accept All\"]')\n"
						+ "");
		
		ele.click();	
	}
	public static void shadowRootForCookies() {
		_js = (JavascriptExecutor)_controller;
		WebController.wait(2);
		WebElement ele = 
				(WebElement)_js.executeScript("return document.querySelector(\"#usercentrics-cmp-ui\").shadowRoot.querySelector('div[aria-label=\"Close Layer\"]')\n"
						+ "");
		
		ele.click();	
	}
	
	public static String Getcurrenturl() {
		String s=_controller.getCurrentUrl();
		return s;
	}
	public static void Url_validation(String s1, String s2) {
		if(s1.equalsIgnoreCase(s2)) {
			Report.reportEvent(s1, s2+"Url should match", "pass", false);
			}else
			{
				Report.reportEvent(s1, s2+"Url not matched", "fail", false);
				
			}
	}
		
		
		public static String getElementCSS(String object_locator,String property_Name) {
			try {
				return getWebElement(object_locator).getCssValue(property_Name);
			}catch(Exception e) {return null;}

	}
		public static int getElementSize(String object_locator) {
			try {
				return WebController._controller.findElements(getlocator(object_locator)).size();
				}catch(Exception e) {return 0;}
		}
		public static void jsenterText(String object_locator,String value, String fieldName){
			try{
				_js.executeScript("var ele=arguments[0]; ele.innerHTML = '"+value+"';",getWebElement(object_locator));
				Report.reportEvent(value+" test data should be entered into ",fieldName+ value+" test data is entered into "+fieldName, "Pass", false);

			}catch(Exception e){
				Report.reportEvent(fieldName+" Should be clicked","Failed to click on "+fieldName, "Fail", true);
				System.out.println("Failed click on a web element="+object_locator);
			}
		}
	
	public static void selectCustomDropdown(By dropdownLocator, By optionLocator) {
		try {
			Actions actions = new Actions(_controller);
		    // Click on dropdown to expand options
		    WebElement dropdown = _controller.findElement(dropdownLocator);
		    actions.moveToElement(dropdown).click().perform();
		    // Wait for the dropdown options to appear (optional)
		    WebController.wait(5);
		    // Select the desired option
		    WebElement option = _controller.findElement(optionLocator);
		    actions.moveToElement(option).click().perform();
		    Report.reportEvent(optionLocator + "should be selectable", optionLocator + " is selected", "Pass", false);
		}catch(Exception e) {
			 Report.reportEvent(optionLocator + "should be selectable", optionLocator + " is not selected", "Fail", true);
		}
	}
	public static void isElementDisable(String locator) {
    	try {
    	if((!(WebController.getWebElement(locator).isEnabled())) || (!(WebController.getWebElement(locator).getAttribute("readonly") != null))) {
    		Report.reportEvent(locator.split("'")[1].trim() +  "should be disabled",locator.split("'")[1].trim() + "is disabled", "pass", false);
    	}else {Report.reportEvent(locator.split("'")[1].trim() + "should be disabled", locator.split("'")[1].trim() + "is not disabled", "fail", true);}
    	}catch(Exception e) {e.printStackTrace();}
     }
	public static void isElementEnable(String locator) {
    	try {
    	if(WebController.getWebElement(locator).isEnabled()) {
    		Report.reportEvent(locator.split("'")[1].trim() + "should be Enabled", locator.split("'")[1].trim() + "is Enabled", "pass", false);
    	}else {Report.reportEvent(locator.split("'")[1].trim() + "should be Enabled", locator.split("'")[1].trim() + "is not Enabled", "fail", true);};
     }catch(Exception e) {e.printStackTrace();}
   }
	public static boolean isElementPresent(String locator) {
		// TODO Auto-generated method stub
		 try {
		        WebElement element = getWebElement(locator);
		        return element != null && element.isDisplayed();
		    } catch (Exception e) {
		        System.out.println("Unexpected exception in isElementPresent: " + e.getMessage());
		        return false;
		    }
	}
		
		
}

	


