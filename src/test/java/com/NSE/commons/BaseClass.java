package com.NSE.commons;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.HashMap;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.aventstack.extentreports.ExtentTest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public static Logger log = LogManager.getLogger(BaseClass.class);
	protected static ThreadLocal<Logger> logger = new ThreadLocal<>();
	protected static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	protected static ThreadLocal<HashMap<String, Object>> jsonMap = new ThreadLocal<>();
	protected static String platformType = "web";
	protected static String browserName;

	static {
		browserName = System.getProperty("browser", "chrome");
	}

	public static WebDriver getDriver() {
		return driver.get();
	}

	public static HashMap<String, Object> getJsonMap() {
		return jsonMap.get();
	}

	public static ExtentTest getTest() {
		return ExtentListeners.getTest();
	}

	public static void addScreenCaptureToReport() {
		WebDriver dr = driver.get();
		if (dr != null) {
			try {
				String screenshotPath = captureScreenshot(dr);
				getTest().addScreenCaptureFromPath(screenshotPath);
			} catch (Exception e) {
				log.error("Failed to capture screenshot", e);
			}
		}
	}

	private static String captureScreenshot(WebDriver dr) {
		String timeStamp = java.time.LocalDateTime.now()
				.format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
		String screenshotDir = System.getProperty("user.dir") + "/TestReport/screenshots/";
		String screenshotPath = screenshotDir + "screenshot_" + timeStamp + ".png";

		try {
			Files.createDirectories(Paths.get(screenshotDir));
			File src = ((TakesScreenshot) dr).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File(screenshotPath));
		} catch (IOException e) {
			log.error("Failed to save screenshot", e);
		}

		return screenshotPath;
	}

	public void initDriver(String url) {
		WebDriver webDriver = createDriver();
		webDriver.manage().window().maximize();
		webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
		webDriver.get(url);
		driver.set(webDriver);
	}

	private WebDriver createDriver() {
		switch (browserName.toLowerCase()) {
		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			FirefoxOptions fOptions = new FirefoxOptions();
			fOptions.addArguments("--disable-notifications");
			return new FirefoxDriver(fOptions);

		case "edge":
			WebDriverManager.edgedriver().setup();
			EdgeOptions eOptions = new EdgeOptions();
			eOptions.addArguments("--disable-notifications");
			return new EdgeDriver(eOptions);

		default:
			WebDriverManager.chromedriver().setup();
			ChromeOptions cOptions = new ChromeOptions();
			cOptions.addArguments("--disable-notifications");
			cOptions.addArguments("--disable-popup-blocking");
			return new ChromeDriver(cOptions);
		}
	}

	public static void loadJson(String jsonPath) {
		try {
			ObjectMapper mapper = new ObjectMapper();
			JsonNode rootNode = mapper.readTree(
					BaseClass.class.getClassLoader().getResourceAsStream(jsonPath));

			HashMap<String, Object> map = new HashMap<>();
			buildFlatMap(rootNode, map);
			jsonMap.set(map);
		} catch (Exception e) {
			log.error("Failed to load JSON: " + jsonPath, e);
			throw new RuntimeException("Failed to load JSON: " + jsonPath, e);
		}
	}

	@SuppressWarnings("unchecked")
	private static void buildFlatMap(JsonNode node, HashMap<String, Object> map) {
		if (node.isObject()) {
			node.fieldNames().forEachRemaining(field -> {
				JsonNode child = node.get(field);
				if (child.isValueNode()) {
					map.put(field, child.asText());
				} else if (child.isArray()) {
					map.put(field, child);
				} else if (child.isObject()) {
					HashMap<String, Object> childMap = new HashMap<>();
					buildFlatMap(child, childMap);
					map.put(field, childMap);
				}
			});
		}
	}

	public void tearDown() {
		WebDriver webDriver = driver.get();
		if (webDriver != null) {
			webDriver.quit();
			driver.remove();
		}
	}
}
