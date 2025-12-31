package com.pageObjectModuls;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.asserts.SoftAssert;

import com.base.BaseClass;

import interFaceElements.OrderPlacedInterFaceElement;

public class OrderPlacedPageObjectModule extends BaseClass implements OrderPlacedInterFaceElement {

	@FindBy(xpath = confirmationMessage_xpath)
	private WebElement confirmationMessage;

	@FindBy(xpath = clickOnOkBtn_xpath)
	private WebElement clickOnBtn;

	public OrderPlacedPageObjectModule() {
		PageFactory.initElements(driver, this);
	}

	public void validateMessage() {
		softAssert = new SoftAssert();
		softAssertTextEquals(confirmationMessage, "Thank you for your purchase!", "Order is Not Placed");
		softAssert.assertAll();
	}

	public void clickOnOk() {
		click(clickOnBtn);
	}

}
