package org.webapptesting.pageobject.utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.appium.java_client.AppiumDriver;

public abstract class CommonUtils{
	

	

	//To store data in json and parse it to put it in map and pass it to data provider
	public List<HashMap<String,String>> getJsonData(String jsonFilePath) throws IOException
	{
		//convert json file to json string
		String jsonContent = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);
		ObjectMapper mapper = new ObjectMapper();
		
		//Creating List of HashMaps for each data set. e.g in our json 2 Hash Maps will be created.
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>() {
		});
		//List of HashMaps will be returned
		return data;
	}
	
	
	public void waitForElementToAppear(WebElement ele, AppiumDriver driver)
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains(ele, "text", "Cart"));
	}
	
	
	public String getScreenshot(String testCaseName,   WebDriver driver) throws IOException
	{
		//Capture screenshot and place it in folder
		File source =  ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		String destination = "//WebAppTestingFramework//reports//" + testCaseName + ".png";
		System.out.println("destination::" + destination);
		FileUtils.copyFile(source, new File(destination));
		return destination;
		//In Listener class make change so that extent report pick this		
	} 
}
