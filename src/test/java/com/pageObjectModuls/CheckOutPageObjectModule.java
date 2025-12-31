package com.pageObjectModuls;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

import interFaceElements.CheckOutPageInterFaceElement;

public class CheckOutPageObjectModule extends BaseClass implements CheckOutPageInterFaceElement{
	
	
	@FindBy(xpath = clickOnPlaceOrder_xpath)
	private WebElement placeOrder;
	
	@FindBy(css = enterNameTextField_css)
	private WebElement name;
	
	@FindBy(css = enterCountryTextField_css)
	private WebElement country;
	
	@FindBy(css = enterCityTextField_css)
	private WebElement city;
	
	@FindBy(css = enterCardTextField_css)
	private WebElement card;
	
	@FindBy(id = enterMonthTextField_id)
	private WebElement month;
	
	@FindBy(css = enterYearTextField_css)
	private WebElement year;
	
	@FindBy(xpath = clickOnPurchase_xpath)
	private WebElement purchase;
	
	@FindBy(xpath = checkOnMessageSuccessful_xpath)
	private WebElement message;
	
	
	public CheckOutPageObjectModule() {
		PageFactory.initElements(driver, this);
	}
	
	
	public void clickPlaceOrder() {
		click(placeOrder);
	}
	
	public void enterName() {
		sendKeys(name, "Dhanush Kumar");
	}
	
	public void  enterCountry() {
		sendKeys(country, "India");
	}
	
	public void enterCity() {
		sendKeys(city, "Chennai");
	}
	
	public void entercard() {
		sendKeys(card, "123456789");
	}
	
	public void enterMonth() {
		sendKeys(month, "January");
	}
	
	public void enterYear() {
		sendKeys(year, "1998");
	}
	
	public void clickOnPurchase() {
		click(purchase);
	}
	
	public void successfulMessage() {
		softAssertTextEquals(message, "Thank you for your purchase!", "Order is Not Placed:");
		softAssert.assertAll();
	}
	
	

}
