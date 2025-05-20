package com.mbsp.pages;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

import com.mbsp.frameworkUtiles.SikullixHandler;
public class Ping {
	public static void pingId_Automate() {
		try {
			Thread.sleep(5000);
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_WINDOWS);
			robot.keyPress(KeyEvent.VK_S);
			robot.keyRelease(KeyEvent.VK_WINDOWS);
			robot.keyRelease(KeyEvent.VK_S);
			Thread.sleep(1000);
			setTextToClipBoard("PingID");
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(5000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(25000);
			
//			if(ORUtil.getConfigValue("UserName").equals("BHASHAS")) {
//				SikullixHandler.controlImage = new Pattern(
//						System.getProperty("user.dir") + "\\src\\test\\resources\\testArtifacts\\imageRepo\\Refresh_DE.PNG");
//				SikullixHandler.controlImage1 = new Pattern(
//						System.getProperty("user.dir") + "\\src\\test\\resources\\testArtifacts\\imageRepo\\Copy_DE.PNG");	
//			}else {
				SikullixHandler.controlImage = new Pattern(
						System.getProperty("user.dir") + "\\src\\test\\resources\\uploads\\Refresh.PNG");
				SikullixHandler.controlImage1 = new Pattern(
						System.getProperty("user.dir") + "\\src\\test\\resources\\uploads\\Copy.PNG");

//			}
			
			
					
			Thread.sleep(500);
			SikullixHandler.applicationScreen.click(SikullixHandler.controlImage);
			Thread.sleep(500);
			SikullixHandler.applicationScreen.click(SikullixHandler.controlImage1);
			Thread.sleep(500);
			robot.keyPress(KeyEvent.VK_ALT);
			robot.keyPress(KeyEvent.VK_F4);
			robot.keyRelease(KeyEvent.VK_F4);
			robot.keyRelease(KeyEvent.VK_ALT);
			Thread.sleep(500);
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			
			System.out.println("PingId is been entered with text successfully");
			
//			Report.reportEvent("PingId Should be entered with text successfully ", "PingId is been entered with text successfully ", "Pass", true);

	} catch (Exception e) {
		e.printStackTrace();
	}

	}

	public static void setTextToClipBoard(String aString){
	    StringSelection stringSelection = new StringSelection(aString);
	    Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
	    clipboard.setContents(stringSelection, null);
	  }
}
