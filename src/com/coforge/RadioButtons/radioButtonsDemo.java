//write a selenium program using webdriver count number of radio buttons in easemytrip and also print text of 
//radio buttons
package com.coforge.RadioButtons;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import utility.Helper;

public class radioButtonsDemo {
	public WebDriver driver;
	
	@Test
	public void radioButton() throws Exception {
		driver = Helper.startBrowser("Google Chrome");
		driver.navigate().to("https://www.easemytrip.com/");
		
		driver.findElement(By.xpath("//label[normalize-space()='Defence Forces']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//label[normalize-space()='Students']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//label[normalize-space()='Senior Citizens']")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//label[normalize-space()='Doctors Nurses']")).click();
		Thread.sleep(3000);
		
		List<WebElement> radioButtons = driver.findElements(By.xpath("//input[@type = 'checkbox']"));
		
		System.out.println("Total No of Radio Buttons: " + radioButtons.size());
		
		for(WebElement radio : radioButtons) {
			System.out.println("Radio Button Name: " + radio.getAttribute("name"));
		}
		
		
		driver.quit();
		
	}
}
