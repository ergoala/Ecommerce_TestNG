package com.NSE.ui.pages;

import com.NSE.commons.DcpBasePage;
import com.NSE.commons.ExtentLogger;

public class HomePage extends DcpBasePage {

	public HomePage() {
		super("locatorsDefinition/HomePage.json");
	}

	public HomePage acceptCookiesIfPresent() {
		try {
			acceptCookieIfPresent();
			ExtentLogger.pass("Cookie banner accepted if present", false);
		} catch (Exception e) {
			ExtentLogger.info("Cookie banner not present or already accepted");
		}
		return this;
	}

	public HomePage validateLogoVisible() {
		waitUntilElementVisible("Logo");
		boolean isVisible = checkElementIfVisible("Logo");
		if (isVisible) {
			ExtentLogger.pass("Liverpool logo is visible on the home page", true);
		} else {
			ExtentLogger.fail("Liverpool logo is NOT visible on the home page", true);
		}
		return this;
	}

	public HomePage searchProduct(String term) {
		waitUntilElementVisible("SearchInput");
		sendKeysTotheElement("SearchInput", term);
		pressEnterKey("SearchInput");
		waitForPageLoad();
		ExtentLogger.pass("Searched for product: " + term, true);
		return this;
	}

	public HomePage openHamburgerMenu() {
		try {
			if (checkElementIfVisible("HamburgerMenu")) {
				clickOnElement("HamburgerMenu");
				ExtentLogger.pass("Hamburger menu opened successfully", true);
			} else {
				clickOnElement("DesktopCategoriesMenu");
				ExtentLogger.pass("Desktop categories menu opened", true);
			}
		} catch (Exception e) {
			clickOnElement("DesktopCategoriesMenu");
			ExtentLogger.pass("Desktop categories menu opened", true);
		}
		return this;
	}

	public HomePage openCategory(String category) {
		String xpath = String.format("//a[text()='%s']", category);
		try {
			driver.findElement(org.openqa.selenium.By.xpath(xpath)).click();
			ExtentLogger.pass("Category opened: " + category, true);
		} catch (Exception e) {
			ExtentLogger.fail("Failed to open category: " + category, true);
		}
		return this;
	}

	public int getResultsCount() {
		waitUntilElementVisible("SearchResultsGrid");
		int count = getSizeOfElement("SearchResultsGrid");
		ExtentLogger.info("Number of search results found: " + count);
		return count;
	}

	public String getPageTitle() {
		String title = get_Title();
		ExtentLogger.info("Page title: " + title);
		return title;
	}

	public boolean isUrlContains(String fragment) {
		String currentUrl = driver.getCurrentUrl().toLowerCase();
		boolean contains = currentUrl.contains(fragment.toLowerCase());
		if (contains) {
			ExtentLogger.pass("URL contains expected fragment: " + fragment, false);
		} else {
			ExtentLogger.fail("URL does not contain fragment: " + fragment + ". Actual URL: " + currentUrl, true);
		}
		return contains;
	}
}
