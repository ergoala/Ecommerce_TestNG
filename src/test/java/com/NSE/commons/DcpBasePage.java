package com.NSE.commons;

import java.time.Duration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DcpBasePage {

	public WebDriver driver = BaseClass.getDriver();

	private String oldJsonPath = "";

	public DcpBasePage(String jsonPath) {
		if (!oldJsonPath.equals(jsonPath)) {
			BaseClass.loadJson(jsonPath);
			oldJsonPath = jsonPath;
		}
	}

	protected static String getLocator(String locatorKey, String locatorType) {
		Object locatorObject;
		locatorObject = ((HashMap) ((HashMap) BaseClass.getJsonMap().get(locatorKey))
				.get(BaseClass.platformType)).get(locatorType);
		return locatorObject.toString();
	}

	protected static Set getLocatorType(String locatorKey) {
		HashMap locatorObject;
		try {
			locatorObject = (HashMap) ((HashMap) BaseClass.getJsonMap().get(locatorKey))
					.get(BaseClass.platformType);
		} catch (NullPointerException e) {
			BaseClass.log.error("Locator object for key '" + locatorKey + "' not found.");
			throw new RuntimeException("Locator object for key '" + locatorKey + "' not found.", e);
		}
		return locatorObject.keySet();
	}

	protected static String getXpath(String locatorKey) {
		return getLocator(locatorKey, "xpath");
	}

	protected static String getId(String locatorKey) {
		return getLocator(locatorKey, "id");
	}

	protected static String getCss(String locatorKey) {
		return getLocator(locatorKey, "css");
	}

	protected static String getName(String locatorKey) {
		return getLocator(locatorKey, "name");
	}

	protected static String getClassName(String locatorKey) {
		return getLocator(locatorKey, "class");
	}

	protected static String getPartialTextLink(String locatorKey) {
		return getLocator(locatorKey, "partialText");
	}

	public WebElement getElementByXpath(String locator) {
		String locatorId = getLocator(locator, "xpath");
		return driver.findElement(By.xpath(locatorId));
	}

	protected WebElement getElementById(String locatorKey) {
		String locatorId = getLocator(locatorKey, "id");
		return driver.findElement(By.id(locatorId));
	}

	protected WebElement getElementByName(String locatorKey) {
		String locatorId = getLocator(locatorKey, "name");
		return driver.findElement(By.name(locatorId));
	}

	protected WebElement getElementByCSS(String locatorKey) {
		String locatorId = getLocator(locatorKey, "css");
		return driver.findElement(By.cssSelector(locatorId));
	}

	protected WebElement getElementByClassName(String locatorKey) {
		String locatorId = getLocator(locatorKey, "class");
		return driver.findElement(By.className(locatorId));
	}

	public void clickUsingJavascriptByWebElement(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click()", ele);
	}

	public void clickOnElement(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			if (locatorVal.equalsIgnoreCase("id")) {
				waitUntilVisible(locatorKey, "id", 45);
				waitUntilElementClickable(locatorKey, "id", 45);
				scrollToElement(getElementById(locatorKey));
				getElementById(locatorKey).click();
				break;
			} else if (locatorVal.equalsIgnoreCase("css")) {
				waitUntilVisible(locatorKey, "css", 45);
				waitUntilElementClickable(locatorKey, "css", 45);
				scrollToElement(getElementByCSS(locatorKey));
				getElementByCSS(locatorKey).click();
				break;
			} else if (locatorVal.equalsIgnoreCase("name")) {
				waitUntilVisible(locatorKey, "name", 45);
				waitUntilElementClickable(locatorKey, "name", 45);
				scrollToElement(getElementByName(locatorKey));
				getElementByName(locatorKey).click();
				break;
			} else if (locatorVal.equalsIgnoreCase("class")) {
				waitUntilVisible(locatorKey, "class", 45);
				waitUntilElementClickable(locatorKey, "class", 45);
				scrollToElement(getElementByClassName(locatorKey));
				getElementByClassName(locatorKey).click();
				break;
			} else {
				waitUntilVisible(locatorKey, "xpath", 45);
				waitUntilElementClickable(locatorKey, "xpath", 45);
				scrollToElement(getElementByXpath(locatorKey));
				getElementByXpath(locatorKey).click();
				break;
			}
		}
	}

	public void sendKeysTotheElement(String locaterKey, String text) {
		Set locatorType = getLocatorType(locaterKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			if (locatorVal.equalsIgnoreCase("id")) {
				waitUntilVisible(locaterKey, "id", 45);
				waitUntilElementClickable(locaterKey, "id", 45);
				scrollToElement(getElementById(locaterKey));
				getElementById(locaterKey).sendKeys(text);
				break;
			} else if (locatorVal.equalsIgnoreCase("css")) {
				waitUntilVisible(locaterKey, "css", 45);
				waitUntilElementClickable(locaterKey, "css", 45);
				scrollToElement(getElementByCSS(locaterKey));
				getElementByCSS(locaterKey).sendKeys(text);
				break;
			} else if (locatorVal.equalsIgnoreCase("name")) {
				waitUntilVisible(locaterKey, "name", 45);
				waitUntilElementClickable(locaterKey, "name", 45);
				scrollToElement(getElementByName(locaterKey));
				getElementByName(locaterKey).sendKeys(text);
				break;
			} else if (locatorVal.equalsIgnoreCase("class")) {
				waitUntilVisible(locaterKey, "class", 45);
				waitUntilElementClickable(locaterKey, "class", 45);
				scrollToElement(getElementByClassName(locaterKey));
				getElementByClassName(locaterKey).sendKeys(text);
				break;
			} else {
				waitUntilVisible(locaterKey, "xpath", 45);
				waitUntilElementClickable(locaterKey, "xpath", 45);
				scrollToElement(getElementByXpath(locaterKey));
				getElementByXpath(locaterKey).sendKeys(text);
				break;
			}
		}
	}

	public void selectValueInDropdown(String locatorKey, String text) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			WebElement element = null;
			if (locatorVal.equalsIgnoreCase("id")) {
				element = getElementById(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("css")) {
				element = getElementByCSS(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("name")) {
				element = getElementByName(locatorKey);
			} else {
				element = getElementByXpath(locatorKey);
			}
			waitUntilVisibleByElement(element, 45);
			Select se = new Select(element);
			se.selectByValue(text);
			break;
		}
	}

	public void selectValueInDropdown_Visibletext(String locatorKey, String text) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			WebElement element = null;
			if (locatorVal.equalsIgnoreCase("id")) {
				element = getElementById(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("css")) {
				element = getElementByCSS(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("name")) {
				element = getElementByName(locatorKey);
			} else {
				element = getElementByXpath(locatorKey);
			}
			waitUntilVisibleByElement(element, 45);
			Select se = new Select(element);
			se.selectByVisibleText(text);
			break;
		}
	}

	public String getTextOfElement(String locatorKey) {
		String text = null;
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			if (locatorVal.equalsIgnoreCase("id")) {
				scrollToElement(getElementById(locatorKey));
				text = getElementById(locatorKey).getText();
				break;
			} else if (locatorVal.equalsIgnoreCase("css")) {
				scrollToElement(getElementByCSS(locatorKey));
				text = getElementByCSS(locatorKey).getText();
				break;
			} else if (locatorVal.equalsIgnoreCase("name")) {
				scrollToElement(getElementByName(locatorKey));
				text = getElementByName(locatorKey).getText();
				break;
			} else if (locatorVal.equalsIgnoreCase("xpath")) {
				scrollToElement(getElementByXpath(locatorKey));
				text = getElementByXpath(locatorKey).getText();
				break;
			}
		}
		return text;
	}

	public String get_Title() {
		waitForPageLoad();
		String title = "";
		try {
			title = driver.getTitle();
		} catch (Exception error) {
			BaseClass.log.info("Error occurred while fetching title of webpage " + error);
		}
		return title;
	}

	public void waitForPageLoad() {
		ExpectedCondition<Boolean> expectation = driver -> ((JavascriptExecutor) driver)
				.executeScript("return document.readyState").toString().matches("loaded|complete");
		try {
			Thread.sleep(2000);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(45));
			wait.until(expectation);
		} catch (Throwable error) {
			BaseClass.log.error("Timeout waiting for Page Load Request to complete.");
		}
	}

	public void waitUntilElementClickable(String locator, String locatorType, int maxWaitSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxWaitSeconds));
		if (locatorType.equalsIgnoreCase("xpath")) {
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath(getXpath(locator))));
		} else if (locatorType.equalsIgnoreCase("id")) {
			wait.until(ExpectedConditions.elementToBeClickable(By.id(getId(locator))));
		} else if (locatorType.equalsIgnoreCase("css")) {
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(getCss(locator))));
		} else if (locatorType.equalsIgnoreCase("name")) {
			wait.until(ExpectedConditions.elementToBeClickable(By.name(getName(locator))));
		} else if (locatorType.equalsIgnoreCase("class")) {
			wait.until(ExpectedConditions.elementToBeClickable(By.className(getClassName(locator))));
		}
	}

	public void waitUntilVisible(String locator, String locatorType, int maxWaitSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxWaitSeconds));
		if (locatorType.equalsIgnoreCase("xpath")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(getXpath(locator))));
		} else if (locatorType.equalsIgnoreCase("id")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(getId(locator))));
		} else if (locatorType.equalsIgnoreCase("css")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(getCss(locator))));
		} else if (locatorType.equalsIgnoreCase("name")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(getName(locator))));
		} else if (locatorType.equalsIgnoreCase("class")) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(getClassName(locator))));
		}
	}

	public void waitUntilVisibleByElement(WebElement element, int maxWaitSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxWaitSeconds));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public boolean waitUntilElementNotVisible(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			if (locatorVal.equalsIgnoreCase("id")) {
				waitUntilNotVisible(locatorKey, "id", 45);
				break;
			} else if (locatorVal.equalsIgnoreCase("css")) {
				waitUntilNotVisible(locatorKey, "css", 45);
				break;
			} else if (locatorVal.equalsIgnoreCase("name")) {
				waitUntilNotVisible(locatorKey, "name", 45);
				break;
			} else if (locatorVal.equalsIgnoreCase("class")) {
				waitUntilNotVisible(locatorKey, "class", 45);
				break;
			} else {
				waitUntilNotVisible(locatorKey, "xpath", 45);
				break;
			}
		}
		return false;
	}

	public boolean waitUntilNotVisible(String locator, String locatorType, int maxWaitSeconds) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxWaitSeconds));
		boolean notFound = false;
		if (locatorType.equalsIgnoreCase("xpath")) {
			notFound = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(getXpath(locator))));
		} else if (locatorType.equalsIgnoreCase("id")) {
			notFound = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id(getId(locator))));
		} else if (locatorType.equalsIgnoreCase("css")) {
			notFound = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(getCss(locator))));
		} else if (locatorType.equalsIgnoreCase("name")) {
			notFound = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.name(getName(locator))));
		} else if (locatorType.equalsIgnoreCase("class")) {
			notFound = wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className(getClassName(locator))));
		}
		return notFound;
	}

	public boolean waitUntilElementVisible(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			if (locatorVal.equalsIgnoreCase("id")) {
				waitUntilVisible(locatorKey, "id", 45);
				break;
			} else if (locatorVal.equalsIgnoreCase("css")) {
				waitUntilVisible(locatorKey, "css", 45);
				break;
			} else if (locatorVal.equalsIgnoreCase("name")) {
				waitUntilVisible(locatorKey, "name", 45);
				break;
			} else if (locatorVal.equalsIgnoreCase("class")) {
				waitUntilVisible(locatorKey, "class", 45);
				break;
			} else {
				waitUntilVisible(locatorKey, "xpath", 45);
				break;
			}
		}
		return false;
	}

	public void waitForElementToBeClickable(String locator) {
		waitUntilElementClickable(locator, "xpath", 45);
	}

	public void scrollToElement(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

	public void scrollToParticularElement(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			if (locatorVal.equalsIgnoreCase("id")) {
				scrollToElement(getElementById(locatorKey));
				break;
			} else if (locatorVal.equalsIgnoreCase("css")) {
				scrollToElement(getElementByCSS(locatorKey));
				break;
			} else if (locatorVal.equalsIgnoreCase("name")) {
				scrollToElement(getElementByName(locatorKey));
				break;
			} else {
				scrollToElement(getElementByXpath(locatorKey));
				break;
			}
		}
	}

	public void clickElementUsingJSScript(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			WebElement element = null;
			if (locatorVal.equalsIgnoreCase("id")) {
				element = getElementById(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("css")) {
				element = getElementByCSS(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("name")) {
				element = getElementByName(locatorKey);
			} else {
				element = getElementByXpath(locatorKey);
			}
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", element);
			break;
		}
	}

	public void mouseHoverOnElement(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			WebElement element = null;
			if (locatorVal.equalsIgnoreCase("id")) {
				waitUntilVisible(locatorKey, "id", 45);
				element = getElementById(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("css")) {
				waitUntilVisible(locatorKey, "css", 45);
				element = getElementByCSS(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("name")) {
				waitUntilVisible(locatorKey, "name", 45);
				element = getElementByName(locatorKey);
			} else {
				waitUntilVisible(locatorKey, "xpath", 45);
				element = getElementByXpath(locatorKey);
			}
			Actions action = new Actions(driver);
			action.moveToElement(element).perform();
			break;
		}
	}

	public WebElement getElementByParameterisedXpath(String locatorKey, String parameter, String replaceValue) {
		String locatorId = getLocator(locatorKey, "xpath");
		locatorId = locatorId.replace(parameter, replaceValue);
		BaseClass.log.info("In getParameterisedXpath, xpath for an element is: " + locatorId);
		return driver.findElement(By.xpath(locatorId));
	}

	public void clickOnTheParameterisedXpath(String locatorKey, String parameter, String replaceValue) {
		scrollToElement(getElementByParameterisedXpath(locatorKey, parameter, replaceValue));
		getElementByParameterisedXpath(locatorKey, parameter, replaceValue).click();
	}

	public List<WebElement> getElementsByXpath(String locator) {
		String locatorId = getLocator(locator, "xpath");
		return driver.findElements(By.xpath(locatorId));
	}

	public int getSizeOfElement(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			if (locatorVal.equalsIgnoreCase("id")) {
				return driver.findElements(By.id(getId(locatorKey))).size();
			} else if (locatorVal.equalsIgnoreCase("css")) {
				return driver.findElements(By.cssSelector(getCss(locatorKey))).size();
			} else if (locatorVal.equalsIgnoreCase("name")) {
				return driver.findElements(By.name(getName(locatorKey))).size();
			} else if (locatorVal.equalsIgnoreCase("xpath")) {
				return driver.findElements(By.xpath(getXpath(locatorKey))).size();
			}
		}
		return 0;
	}

	public boolean checkElementIfVisible(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			it.next();
			String locatorId = getLocator(locatorKey, "xpath");
			try {
				return driver.findElement(By.xpath(locatorId)).isDisplayed();
			} catch (Exception e) {
				return false;
			}
		}
		return false;
	}

	public String getMainWindowHandle() {
		waitForPageLoad();
		return driver.getWindowHandle();
	}

	public void switchToParentWindow(String mainWindowHandle) {
		driver.switchTo().window(mainWindowHandle);
	}

	public void switchToChildWindow() {
		waitForPageLoad();
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> iterator = handles.iterator();
		String childWindow = null;
		while (iterator.hasNext()) {
			childWindow = iterator.next();
		}
		if (childWindow != null) {
			driver.switchTo().window(childWindow);
		}
	}

	public void navigateToLink(String url) {
		driver.get(url);
		BaseClass.log.info("Page " + url + " is being loaded...");
	}

	public void refreshPage() {
		driver.navigate().refresh();
		waitForPageLoad();
	}

	public void pressEnterKey(String locatorKey) {
		Set locatorType = getLocatorType(locatorKey);
		Iterator it = locatorType.iterator();
		while (it.hasNext()) {
			String locatorVal = it.next().toString();
			WebElement element = null;
			if (locatorVal.equalsIgnoreCase("id")) {
				element = getElementById(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("css")) {
				element = getElementByCSS(locatorKey);
			} else if (locatorVal.equalsIgnoreCase("name")) {
				element = getElementByName(locatorKey);
			} else {
				element = getElementByXpath(locatorKey);
			}
			element.sendKeys(org.openqa.selenium.Keys.ENTER);
			break;
		}
	}

	public void waitForFixedTime(int maxWaitSeconds) {
		try {
			Thread.sleep(maxWaitSeconds * 1000L);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
		}
	}

	public Map<String, String> gatherData(String... columnNames) {
		Map<String, String> columnValueMap = new HashMap<>();
		for (String columnName : columnNames) {
			try {
				java.lang.reflect.Field field = this.getClass().getDeclaredField(columnName);
				field.setAccessible(true);
				Object value = field.get(this);
				if (value != null) {
					columnValueMap.put(columnName, value.toString());
				}
			} catch (Exception e) {
				throw new RuntimeException("Error accessing field: " + columnName, e);
			}
		}
		return columnValueMap;
	}

	public void acceptCookieIfPresent() {
		try {
			String cookieXpath = getLocator("CookieAcceptButton", "xpath");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
			WebElement cookieBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(cookieXpath)));
			cookieBtn.click();
			BaseClass.log.info("Cookie banner accepted");
		} catch (Exception e) {
			BaseClass.log.info("Cookie banner not present or already accepted");
		}
	}
}
