package com.pageObjectModuls;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.base.BaseClass;

import interFaceElements.AddToCartPageInterFaceElement;

public class AddTCartPageObjectModule extends BaseClass implements AddToCartPageInterFaceElement {

	@FindBy(xpath = clickOnAddToCartBtn_xpath)
	private WebElement addToCart;

	@FindBy(css = clickOnCart_css)
	private WebElement cart;

	public AddTCartPageObjectModule() {
		PageFactory.initElements(driver, this);
	}

	public void clickOnAddToCart() {
		click(addToCart);
	}

	public void clickCart() {
		click(cart);
	}

}
