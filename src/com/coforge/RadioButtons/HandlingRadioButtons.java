package com.coforge.RadioButtons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class HandlingRadioButtons {
	public WebDriver driver;
	
	@Test
	public void TestDemoRadioButton() throws Exception {
		driver = Helper.startBrowser("Edge");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.xpath("//input[@id = 'male']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id = 'female']")).click();
		Thread.sleep(5000);
		
		driver.quit();
	}
}
