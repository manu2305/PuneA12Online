package com.crm.POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Admin {
@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
private WebElement add_admin;
@FindBy(xpath = "(//div[@class='oxd-select-text--after'])[1]")
private WebElement user_role;
@FindBy(xpath = "(//div[@class='oxd-select-text--after'])[2]")
private WebElement status;
@FindBy(xpath = "(//input[@type='password'])[1]")
private WebElement password;
@FindBy(xpath = "//input[@placeholder='Type for hints...']")
private WebElement employee_name;
@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
private WebElement username;
@FindBy(xpath = "(//input[@type='password'])[2]")
private WebElement confirm_password;
@FindBy(xpath = "//button[@type='submit']")
private WebElement save;

public Admin(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
public void addAdmin() {
	add_admin.click();
}
public WebElement userRole() {
	return user_role;
}
public WebElement status() {
	return status;
}
public void password(String data) {
	password.sendKeys(data);
}
public void employeeName(String data) {
	employee_name.sendKeys(data);
}
public void username(String data) {
	username.sendKeys(data);
}
public void confirmPassword(String data) {
	confirm_password.sendKeys(data);
}
public void save() {
	save.click();
}
}
