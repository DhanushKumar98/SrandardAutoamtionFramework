package com.pageObjectModuls;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;
import com.pageObjectManager.PageObjectManager;

import interFaceElements.LoginPageInterFaceElement;

public class LoginPageObjectModule extends BaseClass implements LoginPageInterFaceElement{
	
	PageObjectManager pbm = new PageObjectManager();
	
	@FindBy(css = clickOnLogin_css)
	private WebElement clickOnLoginBtn;
	
	@FindBy(id = username_id )
	private WebElement username;
	
	@FindBy(id = password_id)
	private WebElement password;
	
	@FindBy(xpath = loginBtn_xpath)
	private WebElement loginBtn;
	
	
	public LoginPageObjectModule() {
		PageFactory.initElements(driver, this);
	}
	
	public void clickOnLoginMethod() {
		click(clickOnLoginBtn);
		
	}
	
	public void setUsername() {
		implicitWait(5);
		typeJS(username,pbm.getFileReaderManager().getDataProperty("username"));
	}
	
	public void setPassword() {
		implicitWait(5);
		typeJS(password,pbm.getFileReaderManager().getDataProperty("password"));
	}
	
	public void clickOnLoginButton() {
		implicitWait(5);
		click(loginBtn);
	}
	
	
	
	
	
	
	
	
	

}
