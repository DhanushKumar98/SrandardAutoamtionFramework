package com.pageObjectManager;

import com.pageObjectModuls.AddTCartPageObjectModule;
import com.pageObjectModuls.CheckOutPageObjectModule;
import com.pageObjectModuls.HomePageObjectModule;
import com.pageObjectModuls.LoginPageObjectModule;
import com.pageObjectModuls.OrderPlacedPageObjectModule;

import com.utility.FileReaderManager;

public class PageObjectManager {

	private LoginPageObjectModule loginPage;
	private HomePageObjectModule homePage;
	private CheckOutPageObjectModule checkOutPage;
	private AddTCartPageObjectModule addToCartPage;
	private OrderPlacedPageObjectModule orderPlacedPage;
	private FileReaderManager fileReaderManager;

	public LoginPageObjectModule getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPageObjectModule();
		}
		return loginPage;
	}

	public HomePageObjectModule getHomePage() {
		if (homePage == null) {
			homePage = new HomePageObjectModule();
		}
		return homePage;
	}

	public CheckOutPageObjectModule getCheckOutPage() {
		if (checkOutPage == null) {
			checkOutPage = new CheckOutPageObjectModule();
		}
		return checkOutPage;
	}

	public AddTCartPageObjectModule getAddToCartPage() {
		if (addToCartPage == null) {
			addToCartPage = new AddTCartPageObjectModule();
		}
		return addToCartPage;
	}

	public OrderPlacedPageObjectModule getOrderPlacedPage() {
		if (orderPlacedPage == null) {
			orderPlacedPage = new OrderPlacedPageObjectModule();
		}
		return orderPlacedPage;
	}

	public FileReaderManager getFileReaderManager() {
		if (fileReaderManager == null) {
			fileReaderManager = new FileReaderManager();
		}
		return fileReaderManager;
	}

}
