package com.NSE.ui.pages;

import com.NSE.commons.DcpBasePage;
import com.NSE.commons.ExtentLogger;

public class HeaderFooterPage extends DcpBasePage {

	public HeaderFooterPage() {
		super("locatorsDefinition/HomePage.json");
	}

	public HeaderFooterPage acceptCookie() {
		acceptCookieIfPresent();
		return this;
	}

	public boolean isLogoVisible() {
		waitUntilElementVisible("Logo");
		boolean visible = checkElementIfVisible("Logo");
		if (visible) {
			ExtentLogger.pass("Site logo is visible in the header", false);
		} else {
			ExtentLogger.fail("Site logo is NOT visible in the header", true);
		}
		return visible;
	}

	public String getPageTitle() {
		String title = get_Title();
		ExtentLogger.info("Page title from header: " + title);
		return title;
	}
}
