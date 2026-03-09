package com.mbsp.pages;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebElement;
import com.mbsp.frameworkUtiles.Report;
import com.mbsp.frameworkUtiles.WebController;

public class FooterPage {
	
	public static String OT="xpath:=//p[text()=\"Other Topics\"]";
	public static String otherTopics="xpath:=//p[contains(text(), 'Other Topics')]/following-sibling::div[1]//p[contains(@class, 'topics-item')]";
	public static String application="xpath:=//p[text()='Applications']";
	public static String procurement="xpath:=//p[text()='Procurement']";
	public static String collaboration="xpath:=//p[text()='Collaboration']";
	public static String servicesText="xpath:=//p[text()='Services']";
	public static String servicesListGuest="xpath:=(//div[@class='MuiBox-root css-ymy7i7'])[2]//p[@class='MuiTypography-root MuiTypography-body1 topics-item css-fyswvn']";
	public static String servicesListLogin="xpath:=(//div[@class='MuiBox-root css-124zb1q'])[3]//p[@class='MuiTypography-root MuiTypography-body1 topics-item css-fyswvn']";
	public static String support="xpath:=//p[text()='Support']";
	public static String supportList="xpath:=//div[@class='support-popover__content MuiBox-root css-0']/div";
	public static String closeSupport_popUp="xpath:=//button[contains(@class,'support-popover')]";
	public static String downloads="xpath:=//p[text()='Downloads']";
	public static String about="xpath:=//p[text()=\"About\"]";
	public static String aboutMessage="xpath:=//p[contains(text(), 'The Mercedes-Benz Group')]";
	public static String english="xpath:=//p[text()=\"English\"]";
	public static String providerInfo="xpath:=//p[text()=\"Provider\"]";
	public static String legalNotice="xpath:=//p[text()=\"Legal Notice\"]";
	public static String cookies="xpath:=//p[text()=\"Cookies\"]";
	public static String privacyState="xpath:=//p[text()=\"Privacy Statement\"]";
	public static String userCounts="xpath:=//p[text()=\"User Counts\"]";
	public static String registeredUsers="xpath:=//p[text()=\"Registered Users\"]";
	public static String activeUsers="xpath:=//p[text()=\"Active Users\"]";
	 
	public static String socialLinksList="xpath:=//div[@class='footer-social MuiBox-root css-0']/a";
	public static String footerArea="xpath:=//div[@class='footer-container MuiBox-root css-12m0k8p']";
	public static String deutsch="xpath:=(//p[text()='Deutsch'])[1]";
	public static String footerLinks="xpath:=(//div[@class='footer-provider MuiBox-root css-0']/p)[position() > last() - 3]";
	
	
	
	
	
	
	/*public static void vaidate_services() {
		try {
			List<WebElement> _services=new ArrayList<WebElement>();
			_services=WebController.getWebElementList(services);
			if(_services.size()>1) {
				WebController.click_Webelement(_services.get(0), _services.get(0).getText());
				Report.reportEvent("Support Email id should be displyed", _services.get(1).getText()+" Displayed", "pass", false);
				Report.reportEvent("Contact number should be displyed", _services.get(2).getText()+" Displayed", "pass", false);
				Report.reportEvent("Global Toll Free Number should be displyed", _services.get(3).getText()+" Displayed", "pass", false);
				WebController.webClick(Home.closeSocial_popUp, "Close support pop up");
				WebController.wait(1);
				WebController.click_Webelement(_services.get(4), _services.get(4).getText());
				WebController.wait(5);
				System.out.println(WebController._controller.getCurrentUrl());
				Report.reportEvent("Downloads page should be displayed", WebController._controller.getCurrentUrl()+" is displayed", "pass", false);
				WebController.navigate_back();
			}else Report.reportEvent("Service links page should be validated", " Failed to validate services links", "fail", true);		
		}catch(Exception e) {
			Report.reportEvent("Service links page should be validated", " Failed to validate services links", "fail", true);
			e.printStackTrace();
		}
	}*/
	public static void validate_Services(String locator) {
		try {
			WebController.validateElementExistence(servicesText, "Services");
			List<WebElement> _services=new ArrayList<WebElement>();
			_services=WebController.getWebElementList(locator);
			int sizeSer=_services.size();
			System.out.println(sizeSer);
			if(_services.size()>1) {
				WebController.click_Webelement(_services.get(0), _services.get(0).getText());
				List<WebElement> _support=new ArrayList<WebElement>();
				_support=WebController.getWebElementList(supportList);
				if(_support.size()>1) {
					Report.reportEvent("Support Email id should be displyed", _support.get(0).getText()+" Displayed", "pass", false);
					Report.reportEvent("Contact number should be displyed", _support.get(1).getText()+" Displayed", "pass", false);
					Report.reportEvent("Global Toll Free Number should be displyed", _support.get(2).getText()+" Displayed", "pass", false);
				}
				WebController.webClick(closeSupport_popUp, "Close support pop up");
				WebController.wait(1);
				WebController.click_Webelement(_services.get(1), _services.get(1).getText());
				WebController.wait(5);
				System.out.println(WebController._controller.getCurrentUrl());
				Report.reportEvent("Downloads page should be displayed", WebController._controller.getCurrentUrl()+" is displayed", "pass", false);
				WebController.navigate_back();
			}
			
		}catch(Exception e) {
			Report.reportEvent("Service links page should be validated", " Failed to validate services links", "fail", true);
			e.printStackTrace();
		}
	}
	/*public static  void validateServicesSection(){
		WebController.scroll_to_an_element(servicesText);
		WebController.validateElementExistence(servicesText, "Services");
	}
	public static void validateSupportLink() {
		WebController.validateElementExistence(support, "Support");
		WebController.webClick(support, "Support");
		WebController.wait(4);
		WebController.navigate_back();
	}
	public static void validateDownloadsLink(){
		WebController.scroll_to_an_element(downloads);
		WebController.validateElementExistence(downloads, "Downloads");
		WebController.webClick(downloads, "Downloads");
	}*/
	
	public static void validateAboutSection() {
		WebController.scroll_to_an_element(about);
		WebController.validateElementExistence(about, "About text");
		WebController.validateElementExistence(aboutMessage, "About Message");
		
	}
	public static void userCounts() {
		WebController.validateElementExistence(userCounts, "User Counts");
		WebController.validateElementExistence(registeredUsers, "Registered Users");
		WebController.validateElementExistence(activeUsers, "Active Users");
	
	}
	public static void validate_all_subsidiaries() {
		try {
			WebController.wait(1);
			validate_subsidiarie("Mercedes-Benz Stern Logo", "Mercedes-Benz Stern");
			validate_subsidiarie("Mercedes-Benz Wortmarke Logo", "Mercedes-Benz Wortmarke");
			validate_subsidiarie("Mercedes-AMG Logo", "Mercedes-AMG");
			validate_subsidiarie("Mercedes-Maybach Logo", "Mercedes-Maybach");
			validate_subsidiarie("Mercedes-Benz Financial Services Logo", "Mercedes-Benz Financial");
			validate_subsidiarie("Mercedes-Benz Bank Logo", "Mercedes-Benz Bank");
			validate_subsidiarie("Athlon Logo", "Athlon Logotype");
			
		}catch (Exception e) {
			e.printStackTrace();
		}

	}
	public static void validate_subsidiarie(String subsidiary,String subsidiaryName) {
		try {
			String page_title=WebController.getPageTitle();
			WebController.waitForElementToClickable(ReUsableObjects.subsidiaryLinks(subsidiary), 20);
			WebController.webClick(ReUsableObjects.subsidiaryLinks(subsidiary), subsidiaryName);
			WebController.wait(3);
			WebController.switchWindow();
			WebController.jsWaitForPageToLoad(10);
			if(!page_title.equalsIgnoreCase(WebController.getPageTitle())) {
				Report.reportEvent(subsidiaryName+ " Page should be displyed", WebController.getPageTitle()+" page displayed", "pass", false);
				WebController.switchbackWindow();
			}else {
				Report.reportEvent(subsidiaryName+ " Page should be displyed", "Insted "+WebController.getPageTitle()+" page displayed", "fail", true);
				if(WebController._controller.getWindowHandles().size()>1)WebController.switchbackWindow();
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}

	}
	public static void validate_all_socialLinks() {
			try {
				WebController.wait(1);
				validate_socialLink("Twitter", "https://twitter.com/MercedesBenz");
				validate_socialLink("Instagram", "https://www.instagram.com/mercedesbenz_careers");
				validate_socialLink("Youtube", "https://www.youtube.com/user/mercedesbenztv");
				validate_socialLink("LinkedIn", "https://www.linkedin.com/company/mercedes-benz_ag");
				validate_socialLink("Facebook", "https://www.facebook.com/mercedesbenzcareers");
				validate_socialLink("Xing", "https://www.xing.com/pages/mercedes-benz-group");
			}catch (Exception e) {
				e.printStackTrace();
			}
	
		}
	
	public static void validate_socialLink(String link_name,String link_url) {
		try {
			WebController.wait(1);
			List<WebElement> sub_links = WebController.getWebElementList(socialLinksList);
			boolean found = false;

			if (sub_links.size() >= 1) {
				for (WebElement element : sub_links) {
					String href = element.getAttribute("href");
					if (href != null && href.toLowerCase().contains(link_url.toLowerCase())) {
						found = true;

						WebController.click_Webelement(element, link_name);
						WebController.wait(4);

						Set<String> win_set = WebController._controller.getWindowHandles();
						if (win_set.size() > 1) {
							WebController.switchWindow();
							String openedLink = WebController._controller.getCurrentUrl();
							boolean isValidLink = false;

							if (link_name.equalsIgnoreCase("Twitter")) {
							    isValidLink = openedLink.toLowerCase().contains("x.com") || openedLink.toLowerCase().contains("twitter.com");
							} else if (link_name.equalsIgnoreCase("Instagram")) {
							    isValidLink = openedLink.toLowerCase().contains("instagram.com");
							} else {
							    isValidLink = openedLink.toLowerCase().contains(link_url.toLowerCase());
							}

							if (isValidLink) {
							    Report.reportEvent(link_url + " link should be opened",
							                       openedLink + " link displayed", "Pass", false);
							} else {
							    Report.reportEvent(link_url + " link should be opened",
							                       openedLink + " opened but mismatched", "Fail", true);
							}

							WebController.implicit_wait();
							WebController.isloadComplete();
							WebController.switchbackWindow();
						} else {
							Report.reportEvent(link_url + " link should open in new window", "No new window opened",
									"Fail", true);
						}

						break;

					}
				}
				if (!found) {
					Report.reportEvent(link_url + " should be present in social links", "No matching link found",
							"Fail", true);
				}

			} else {
				Report.reportEvent("Sub links should be displayed under " + link_name,
						"No links displayed under " + link_name, "Fail", true);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	public static void vaidate_other_topics() {
		try {
			WebController.validateElementExistence(OT, "Other Topics");
			List<WebElement> other_topics=new ArrayList<WebElement>();
			other_topics=WebController.getWebElementList(otherTopics);
			if(other_topics.size()>1) {
				for(int i=0;i<other_topics.size();i++) {
					other_topics=WebController.getWebElementList(otherTopics);
					String ele_text=other_topics.get(i).getText();
					WebController.click_Webelement(other_topics.get(i), other_topics.get(i).getText());
					WebController.wait(3);
					String title=WebController.getPageTitle();
					if(title.contains("Home")||title.contains("Procurement")||title.contains("Collaboration")) {
						Report.reportEvent(ele_text+" page should be displyed", title+" page is displayed", "pass", false);
					}else Report.reportEvent(ele_text+" page should be displyed", title+" page is not displayed", "fail", true);
					WebController.navigate_back();
				}
			} 
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	public static void vaidate_footer_links() {
		try {
			List<WebElement> _services=new ArrayList<WebElement>();
			WebController.waitForElementToClickable(deutsch, 120);
			WebController.webClick(deutsch, "Deutsch");
			WebController.wait(2);
			if(WebController.getPageTitle().contains("Startseite"))Report.reportEvent(WebController.getPageTitle()+" should be displyed", WebController.getPageTitle()+" is displyed", "pass", false);
			else Report.reportEvent("Startseite should be displyed", WebController.getPageTitle()+" is displyed", "fail", true);
			WebController.jsWaitForPageToLoad(120);
			WebController.waitForElementToClickable(english, 120);
			WebController.webClick(english, "English");
			WebController.wait(2);
			Login.validatePrivacyLink();
			_services=WebController.getWebElementList(footerLinks);
			if(_services.size()>1) {
				for(WebElement element:_services) {
					String ele_text=element.getText();
					System.out.println(ele_text);
					 if (ele_text.equalsIgnoreCase("Cookies")) {
					        //Report.reportEvent("Skipping Cookies link", "Cookies link is not developed", "info", false);
						 WebController.click_Webelement(element, ele_text);
							WebController.shadowRootForCookies();
					        continue;
					  }
					WebController.click_Webelement(element, ele_text);
					WebController.switchWindow();
					WebController.wait(3);
					String pageTitle=WebController.getPageTitle();
					System.out.println(pageTitle);
					if(pageTitle.contains(ele_text)) {
					Report.reportEvent(pageTitle+" page should be displyed", pageTitle+" page is displayed", "pass", false);
					}else {
						Report.reportEvent(pageTitle+" page should be displyed", pageTitle+" page is not displayed", "Fail", true);
					}
					WebController.switchbackWindow();
				} 
			}else Report.reportEvent("footer links page should be validated", " Failed to validate footer links", "fail", true);		
		}catch(Exception e) {
			Report.reportEvent("footer links page should be validated", " Failed to validate footer links", "fail", true);
			e.printStackTrace();
		}
	}
}



