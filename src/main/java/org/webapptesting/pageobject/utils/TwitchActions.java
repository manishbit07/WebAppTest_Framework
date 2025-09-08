package org.webapptesting.pageobject.utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;

public class TwitchActions extends CommonUtils{
	
    WebDriver driver;
	
	public TwitchActions(WebDriver driver2)
	{
		this.driver = driver2;
	}
	
	
	public void scrollToEndAction()
	{
		boolean canScrollMore;
		do
		{
		 canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
			    "left", 100, "top", 100, "width", 200, "height", 200,
			    "direction", "down",
			    "percent", 3.0
			));
		
		}
		while(canScrollMore);
	}
	
	public void scrollToText(String scrollText)
	{
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + scrollText +"\"));"));
	}

}
