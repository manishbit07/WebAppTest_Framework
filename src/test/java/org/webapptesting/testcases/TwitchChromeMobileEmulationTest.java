package org.webapptesting.testcases;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.webapptesting.TestUtils.BaseClass;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TwitchChromeMobileEmulationTest extends BaseClass{
	
	
	 @Test
	    public void openTwitchAndFindStarCraftStream() throws Exception {
	        // 1) go to Twitch
		    Map<String, Object> mobileEmulation = new HashMap<>();
	        mobileEmulation.put("deviceName", "iPhone SE");

	        ChromeOptions options = new ChromeOptions();
	        options.setExperimentalOption("mobileEmulation", mobileEmulation);

	        // Optional flags
	        options.addArguments("--disable-infobars");
	        options.addArguments("--disable-notifications");
	        // don't run headless while debugging mobile emulation
	        // options.addArguments("--headless=new");

	        driver = new ChromeDriver(options);
	        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(40));
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	        
	        driver.get("https://www.twitch.tv/");

	        // small wait to let the site load
	        Thread.sleep(2500);

	        // Print title
	        System.out.println("Title: " + driver.getTitle());

	        // Verify viewport size (should reflect emulated device)
	        Object innerWidth = ((JavascriptExecutor) driver).executeScript("return window.innerWidth;");
	        Object innerHeight = ((JavascriptExecutor) driver).executeScript("return window.innerHeight;");
	        System.out.println("Viewport: " + innerWidth + " x " + innerHeight);
            twitchHomePage.clickSearch();
            
            twitchHomePage.scrollDownTimes(driver, 2);
	 }
	
	@DataProvider
	public Object[][] getDataFromJson() throws IOException
	{   
		
		List<HashMap<String,String>> data = getJsonData("Path of .json file");
		
		return new Object[][] { {data.get(0)} , {data.get(1)}};
	}
	


}
