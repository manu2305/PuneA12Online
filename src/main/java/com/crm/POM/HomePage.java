package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
@FindBy(xpath = "//span[text()='Admin']")
private WebElement admin;
@FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
private WebElement profile_icon;
@FindBy(xpath = "//a[text()='Logout']")
private WebElement logout;

public HomePage(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
public void admin() {
	admin.click();
}
public void profileIcon() {
	profile_icon.click();
}
public void logout() {
	logout.click();
}
}
