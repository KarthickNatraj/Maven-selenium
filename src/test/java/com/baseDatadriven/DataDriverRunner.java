package com.baseDatadriven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class DataDriverRunner {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		String youtubeSearch = ReadExcelData.getCellYoutubeData(5, 1);
		driver.findElement(By.name("search_query")).sendKeys(youtubeSearch);
		driver.findElement(By.className("ytSearchboxComponentSearchButtonDark")).click();
		
	}

}
