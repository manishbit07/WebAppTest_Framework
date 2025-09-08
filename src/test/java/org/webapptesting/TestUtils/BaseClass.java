package org.webapptesting.TestUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.webapptesting.pageobject.twitch.TwitchHomePage;
import org.webapptesting.pageobject.utils.CommonUtils;

import io.appium.java_client.service.local.AppiumDriverLocalService;

public class BaseClass extends CommonUtils{
	
	public WebDriver driver;
	public WebDriverWait wait;
	public TwitchHomePage twitchHomePage;
	
	@BeforeClass(alwaysRun=true)  //adding alwaysRUn true makes sure this method runs always even if group is mentioned in testNG xml
	public void configurationSetup() throws URISyntaxException, IOException
	{	
		//reading properties from config.properties file
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("//WebAppTest_Framework//src//main//java//org//webapptesting//resources//config.properties");
		String ipAddress = System.getProperty("ipAddress")!=null ? System.getProperty("ipAddress") : prop.getProperty("ipAddress");
		prop.load(fis);
		String AndroidDeviceName = prop.getProperty("AndroidDeviceName");

		
		
		Map<String, Object> mobileEmulation = new HashMap<>();
        mobileEmulation.put("deviceName", "Pixel 7"); // built-in device. Change if another device needed

        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.setExperimentalOption("mobileEmulation", mobileEmulation);
        chromeOptions.addArguments("--disable-infobars");
        chromeOptions.addArguments("--disable-notifications");
        chromeOptions.addArguments("--no-sandbox");
        chromeOptions.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(chromeOptions);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
      
        twitchHomePage = new TwitchHomePage(driver);
	}
	
	@AfterClass(alwaysRun=true)
	public void tearDown()
	{
        driver.quit();		
	}
		

}
