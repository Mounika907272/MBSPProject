package com.mbsp.pages;

public class ReUsableObjects {
	
	public static String gridTitle(String text) {
		return "xpath:=//h1[text()='"+text+"']";
	}
	public static String gridDescription(String text) {
		return "xpath:=//p[text()='"+text+"']";
	}
	public static String legalNotice(String text) {
		return "xpath:=(//p[text()='"+text+"'])[3]";
	}
	public static String cookies(String text) {
		return "xpath:=(//p[text()='"+text+"'])[3]";
	}
	public static String privacyStatement(String text) {
		return "xpath:=(//p[text()='"+text+"'])[3]";
	}
	public static String searchResult(String text) {
		return "xpath:=//li[text()='"+text+"']";
	}
	public static String signOut(String text) {
		return "xpath:=//p[text()='"+text+"']";
	}
	public static String personIcon() {
		return "xpath:=(//button[@type='button']//*[name()='svg'][@class='MuiSvgIcon-root MuiSvgIcon-fontSizeMedium css-p2bco6'])[1]";
	}
	public static String subsidiaryLinks(String subsidiary_Name) {
		return "xpath:=//img[@alt='"+subsidiary_Name+"']";
	}
	public static String normalizeText(String text) {
		return "xpath:=//*[normalize-space(text())='"+text+"']";
	}
	public static String objectByText(String text) {
		return "xpath:=//*[text()='"+text+"']";
	}
	public static String ClickField(String text) {
		return "xpath:=//em[text()='"+text+"']";
	}
	public static String activeAlert3Dot() {
		return "xpath:=//div[@class='MuiBox-root css-18jnd76']//div[@class='MuiBox-root css-0']//*[name()='svg']";
	}
	public static String alertdrpEdit(String text) {
		return "xpath:=//span[contains (text(),'"+text+"')]";
	}
	public static String avatarIconFields(String text) {
		return "xpath:=//span[text()='"+text+"']";
	}
	public static String burgerMenuOptions(String menu_option) {
		return "xpath:=//*[@class='menu-header MuiBox-root css-0']//*[text()='"+menu_option+"']";
	}
	public static String chatbotButtons(String options) {
		return "xpath:=//div[contains(text(),'"+options+"')]";
	}
}
