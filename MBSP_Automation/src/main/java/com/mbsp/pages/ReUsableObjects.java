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
		return "xpath:=//button[@type='button']//*[name()='svg'][@data-testid='PersonIcon']";
	}
	public static String avatarIconFields(String text) {
		return "xpath:=//span[text()='"+text+"']";
	}
	public static String normalizeText(String text) {
		return "xpath:=//*[normalize-space(text())='"+text+"']";
	}
	public static String objectByText(String text) {
		return "xpath:=//*[text()='"+text+"']";
	}
	public static String objectByvalue(String value) {
		return "css:=[value='"+value+"']";
	}
	public static String objectByFieldName(String text) {
		return "xpath://input[@placeholder='"+text+"']";				 
	}
	public static String SelectValuefromdropdown(String text) {
		return "xpath://ul/li[text()='"+text+"']";				 
	}
	
}
