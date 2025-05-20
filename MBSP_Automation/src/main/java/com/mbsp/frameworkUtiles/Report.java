package com.mbsp.frameworkUtiles;

import java.io.File;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.apache.commons.io.FileUtils;
import org.testng.Assert;


public class Report {
	static Random rand = new Random();
	public static String appUrl;//=PropertiesFileUtil.getConfigValue("url");
	public static String jiveUrl;
	static String fileNameWithPath;
	public static int stepNo;
	public static Writer writer=null;
	static long startTime;
	static long endTime;
	static long start=0;
	static long end=0;
	static long dur=0;
	public static int failStepCount;
	public static String totalTime="";
	public static String actualFileName="";
	public static void WriteToFile(String fileContent, String fileName) throws IOException {
		String projectPath = System.getProperty("user.dir");
		String tempFile = projectPath + File.separator+fileName;
		File file = new File(tempFile);
		// if file does exists, then delete and create a new file
		if (file.exists()) {
			try {
				File newFileName = new File(projectPath + File.separator+ "backup_"+fileName);
				file.renameTo(newFileName);
				file.createNewFile();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		//write to file with OutputStreamWriter
		OutputStream outputStream = new FileOutputStream(file.getAbsoluteFile());
		Writer writer=new OutputStreamWriter(outputStream);
		writer.write(fileContent);
		writer.close();
	}
	public static String getTimeAsString() {
		java.util.Date date = new java.util.Date();
		SimpleDateFormat timeStamp=new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
		return timeStamp.format(date).toString();
	}
	public static void createHTMLfile(String fileName) throws IOException{
		try {
			String environment;
			String browserType;
			if(appUrl.contains("dev")){
				environment="DEV";
			}else environment="UAT";
			browserType=PropertiesFileUtil.getConfigValue("browser").toUpperCase();
			stepNo=0;
			failStepCount=0;
			//CommonWebActions.onlyTestCaseName=fileName;
			String projectPath = System.getProperty("user.dir");
			actualFileName=fileName+"__"+getTimeAsString()+".html";
			File file1 = new File(projectPath+"\\Reports");
			if(!file1.exists())file1.mkdir();
			fileNameWithPath = projectPath +"\\Reports\\"+actualFileName;
			System.out.println(fileNameWithPath);
			File file = new File(fileNameWithPath);
			if(file.exists()){
				try{
					File newFileName = new File(projectPath + File.separator+ "backup_"+fileName+getTimeAsString()+".html");
					System.out.println(newFileName);
					file.renameTo(newFileName);
					file.createNewFile();
				}catch(IOException i){
					i.printStackTrace();
				}}
			OutputStream outputStream = new FileOutputStream(file.getAbsoluteFile());
			writer=new OutputStreamWriter(outputStream);
			StringBuffer htmlStringBuilder=new StringBuffer();
			startTime=System.currentTimeMillis();
			System.out.println(startTime);
			htmlStringBuilder.append("<html><head><script src=\"https://ajax.googleapis.com/ajax/libs/jquery/3.3.1/jquery.min.js\"></script><script>\r\n" + 
					"$(document).ready(function(){\r\n" + 
					"    $(\"a\").click(function(){\r\n" + 
					"        $(\"img\").toggle();\r\n" + 
					"    });\r\n" + 
					"});\r\n" + 
					"</script><title>Daimler Suppier Portal Test Execution Report </title></head>");
			htmlStringBuilder.append("<body style='background-color:#F8FBFB' onload=\"$('img').hide()\">");
			htmlStringBuilder.append("<br>");
			htmlStringBuilder.append("<br>");
			htmlStringBuilder.append("<br>");
			htmlStringBuilder.append("<table border=\"0.01\" bordercolor=\"#000000\" style=\"width:100%\" align=\"center\">");
			htmlStringBuilder.append("<tr><th style='background-color:#3EA7E9'><b>Test Case Name</b></th><th style='background-color:#3EA7E9'><b>Environment</b></th><th style='background-color:#3EA7E9'><b>Browser Type</b></th><th style='background-color:#3EA7E9'><b>URL</b></th><th style='background-color:#3EA7E9'><b>Duration</b></th></tr>");
			htmlStringBuilder.append("<tr style='background-color:#C3D8E5'><td align='left' width='40%'>"+fileName+ "</td><td align='center' width='10%'>"+environment+"</td><td align='center' width='10%'>"+browserType+ "</td><td align='center' width='30%'>"+appUrl+"<a href = "+appUrl+ "></a></td><td align='center' width='10%'>totalTime</td></tr></table><br><br>");
			htmlStringBuilder.append("<table border=\"0.01\" bordercolor=\"#000000\" style=\"width:100%\" align=\"center\">");
			htmlStringBuilder.append("<tr style='background-color:#3EA7E9'><th><b>Step No</b></th><th><b>Expected Result</b></th><th><b>Actual Result</b></th><th><b>Step Status</b></th></tr>");
			writer.write(htmlStringBuilder.toString());
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void reportEvent(String ExpectedResult,String actualResult,String status,boolean screenShot){
		try {
			stepNo++;
			StringBuffer htmlStringBuilder=new StringBuffer();
			if(screenShot) {
				if(status.equalsIgnoreCase("pass")){
					int  num = rand.nextInt(1000) + 1;
					String imId="ImagePic"+num;
					htmlStringBuilder.append("<tr style='background-color:#C3D8E5'><td align='center' width='10%'>"+stepNo+"</td><td>"+ExpectedResult+"</td><td>"+actualResult+"</td><td align='center' width='10%'><a ref='#"+imId+"'><font color='Blue'>PASS</font></a> <img onclick=\"show('"+imId+"')\"src='"+WebController.captureScreenshotAsBase64()+"'/></td></tr>");
					writer.write(htmlStringBuilder.toString());
				}
			}else {
				if(status.equalsIgnoreCase("pass")){
					htmlStringBuilder.append("<tr style='background-color:#C3D8E5'><td align='center' width='10%'>"+stepNo+"</td><td>"+ExpectedResult+"</td><td>"+actualResult+"</td><td align='center' width='10%'><font color='green'>"+status.toUpperCase()+"</font></td></tr>");
					writer.write(htmlStringBuilder.toString());
				}
			} if(status.equalsIgnoreCase("fail")){
				int  num = rand.nextInt(1000) + 1;
				String imId="ImagePic"+num;
				htmlStringBuilder.append("<tr style='background-color:#C3D8E5'><td align='center' width='10%'>"+stepNo+"</td><td>"+ExpectedResult+"</td><td>"+actualResult+"</td><td align='center' width='10%'><a ref='#"+imId+"'><font color='red'>FAIL</font></a> <img onclick=\"show('"+imId+"')\"src='"+WebController.captureScreenshotAsBase64()+"'/></td></tr>");
				failStepCount++;
				System.out.println("Failed at step Num"+stepNo);
				writer.write(htmlStringBuilder.toString());
				if(failStepCount>0) {
					//	Assert.assertTrue(false);
				}
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@SuppressWarnings("deprecation")
	public static void closeHtmlReport() throws IOException, InterruptedException{
		endTime = System.currentTimeMillis() - startTime;
		long milliSeconds=endTime;
		String hms = String.format("%02d:%02d:%02d", TimeUnit.MILLISECONDS.toHours(milliSeconds),
				TimeUnit.MILLISECONDS.toMinutes(milliSeconds) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(milliSeconds)),
				TimeUnit.MILLISECONDS.toSeconds(milliSeconds) - TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(milliSeconds)));
		System.out.println(hms);
		totalTime=hms;
		StringBuffer htmlStringBuilder=new StringBuffer();
		htmlStringBuilder.append("</table></body></html>");
		writer.write(htmlStringBuilder.toString());
		writer.close();
		File htmlTemplateFile = new File(fileNameWithPath);
		String htmlString = FileUtils.readFileToString(htmlTemplateFile);
		htmlString = htmlString.replace("totalTime", totalTime);
		FileUtils.writeStringToFile(htmlTemplateFile, htmlString);
		Thread.sleep(2000);
		if(failStepCount>0) {
			try {
				File newfile =new File(System.getProperty("user.dir") +"/Reports/"+"FAIL_"+actualFileName);
				htmlTemplateFile.renameTo(newfile);
				System.out.println(newfile);
				Assert.assertTrue(false);
			}catch(Exception e) {
				System.out.print("Failed to update file name");
				e.printStackTrace();
			}
		}	
	}
}
