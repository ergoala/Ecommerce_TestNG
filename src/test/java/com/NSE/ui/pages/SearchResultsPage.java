package com.NSE.ui.pages;

import com.NSE.commons.DcpBasePage;
import com.NSE.commons.ExtentLogger;

public class SearchResultsPage extends DcpBasePage {

	public SearchResultsPage() {
		super("locatorsDefinition/HomePage.json");
	}

	public boolean isResultsDisplayed() {
		waitUntilElementVisible("SearchResultsGrid");
		int count = getSizeOfElement("SearchResultsGrid");
		boolean hasResults = count > 0;
		if (hasResults) {
			ExtentLogger.pass("Search results are displayed with " + count + " products", true);
		} else {
			ExtentLogger.fail("No search results found", true);
		}
		return hasResults;
	}

	public SearchResultsPage clickOnFirstProduct() {
		waitUntilElementVisible("SearchResultsGrid");
		try {
			driver.findElements(
					org.openqa.selenium.By.xpath(getXpath("SearchResultsGrid")))
					.get(0).click();
			ExtentLogger.pass("Clicked on the first search result", true);
		} catch (Exception e) {
			ExtentLogger.fail("Could not click on the first search result: " + e.getMessage(), true);
		}
		return this;
	}

	public String getResultsTitle() {
		String title = getTextOfElement("SearchResultsTitle");
		ExtentLogger.info("Results page title: " + title);
		return title;
	}
}
