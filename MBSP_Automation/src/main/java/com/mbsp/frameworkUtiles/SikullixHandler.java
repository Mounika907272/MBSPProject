package com.mbsp.frameworkUtiles;

import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;
import org.testng.Assert;

public class SikullixHandler {
public static String workingDir=System.getProperty("user.dir");
	
	public static Screen applicationScreen = new Screen();
	public static Pattern controlImage = null;
	public static Pattern controlImage1 = null;
	public static Pattern controlImage2 = null;
	static String currDir = System.getProperty("user.dir");
	static String imageRepoLocation = "\\src\\test\\resources\\testArtifacts\\imageRepo\\";
	public static String fileName=currDir+imageRepoLocation+"File_name.PNG";
	public static String open=currDir+imageRepoLocation+"open.PNG";
	public static String attachLocatioFile=currDir+"\\src\\test\\resources\\testData\\"+"Attachment.txt";
	public static void main(String[] args) throws FindFailed {
//		winClick("windowsLogo");
		//controlImage = new Pattern("C:\\99 Training\\workspaceluna\\SeFramework\\src\\test\\resources\\testArtifacts\\imageRepo\\firefoxLaunch.PNG");
		controlImage = new Pattern(workingDir+"\\src\\test\\resources\\uploads\\Refresh.PNG");
		controlImage = new Pattern(workingDir+"\\src\\test\\resources\\uploads\\Copy.PNG");
		applicationScreen.click(controlImage);
	}
	
	
	
	 
	/*public static void winClick(String imageLocationInRepository){
		try{
			String actualImageLocation = ORUtil.getImageLocationValue(imageLocationInRepository);
			checkImageValueExistsForKey(actualImageLocation);
			actualImageLocation = currDir + imageRepoLocation + actualImageLocation + ".PNG";
//			Thread.sleep(2000);
//			applicationScreen.click("C:\\99 Training\\workspaceluna\\SeFramework\\src\\test\\resources\\testArtifacts\\imageRepo\\imageWindowsLogo.PNG");
//			CommonWebActions.msgbox(actualImageLocation);
			controlImage = new Pattern(actualImageLocation);
			applicationScreen.click(controlImage);
			CommonWebActions.msgbox("click done");
			ReportUtil.reporterEvent("info", "Clicked on [ " + imageLocationInRepository + " ]");
		}catch(Exception e){
			ReportUtil.reporterEvent("fail", "Image/Control [ " + imageLocationInRepository + " ] NOT FOUND on UI" + CommonWebActions.captureScreenshotAsBase64());
		}
	}

	
	
	public static void winSet(String imageLocationInRepository, String textToEnter){
		try{
			String actualImageLocation = ORUtil.getImageLocationValue(imageLocationInRepository);
			checkImageValueExistsForKey(actualImageLocation);
			actualImageLocation = currDir + actualImageLocation;
			controlImage = new Pattern(actualImageLocation);
			applicationScreen.type(textToEnter);
			ReportUtil.reporterEvent("info", "Text [ " + textToEnter + " ] entered in the web element [ " + imageLocationInRepository + " ]" );
		}catch(Exception e){
			ReportUtil.reporterEvent("fail", "Text box [ " + imageLocationInRepository + " ] NOT FOUND on UI" + CommonWebActions.captureScreenshotAsBase64());
		}
	}
	
	
	public static void checkImageValueExistsForKey(String imageKeyValue){
		if (imageKeyValue.equals("IMAGELOCATIONNOTFOUND")) {
			ReportUtil.reporterEvent("fail","Image's logical name [ " + imageKeyValue + " ] not found in Image Repository. Please check...");
			Assert.assertEquals(imageKeyValue.equals("IMAGELOCATIONNOTFOUND"), false);
		}		
	}
   
	public static void fileAttachment(String browse,String fileName,String open,String filePath) throws FindFailed, InterruptedException
	{
		Pattern pbrowse=new Pattern(browse);
		Pattern pfileName=new Pattern(fileName);
		Pattern popen=new Pattern(open);
		
		Screen scr=new Screen();
		scr.setAutoWaitTimeout(50);
		scr.click(pbrowse);
		Thread.sleep(2000);
		scr.click(pfileName);
		scr.type(pfileName, filePath);
		Thread.sleep(2000);
		scr.click(popen);
		ReportUtil.reporterEvent("info", "File is attached");
		
	}
	public static void fileAttachmentBPIM(String fileName,String open,String filePath) throws FindFailed, InterruptedException
	{
		Thread.sleep(4000);
		Pattern pfileName=new Pattern(fileName);
		Pattern popen=new Pattern(open);
		Screen scr=new Screen();
		scr.setAutoWaitTimeout(50);
		Thread.sleep(2000);
		scr.click(pfileName);
		scr.type(pfileName, filePath);
		Thread.sleep(2000);
		scr.click(popen);
	}*/
	public static void click(String filedName) throws FindFailed {
		Pattern pbrowse=new Pattern(filedName);
		Screen scr=new Screen();
		scr.click(pbrowse);
	} 

}
