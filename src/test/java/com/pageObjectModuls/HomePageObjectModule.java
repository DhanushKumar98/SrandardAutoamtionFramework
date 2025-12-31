package com.pageObjectModuls;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

import interFaceElements.HomePageInterFaceElement;

public class HomePageObjectModule extends BaseClass implements HomePageInterFaceElement{
	
	
	@FindBy(xpath = laptops_xpath)
	private WebElement laptopLink;
	
	@FindBy(xpath = monitors_xpath)
	private WebElement monitorLink;
	
	@FindBy(xpath = appleMonitor_xpath)
	private WebElement appleMonitorProduct;
	
	
	public HomePageObjectModule() {
		PageFactory.initElements(driver, this);
	}
	
	
	public void clickOnLaptops() {
		implicitWait(3);
		click(laptopLink);
		
	}
	
	public void  clickOnMonitors() {
		implicitWait(3);
		click(monitorLink);
		
	}
	
	public void clickOnAppleMonitorProduct() {
		implicitWait(3);
		click(appleMonitorProduct);
		
	}
	
	
	
	
	
	
	

}
