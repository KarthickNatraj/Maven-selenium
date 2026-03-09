package com.reusuableclass;

import java.io.File;
import java.util.Date;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public abstract class Base_Class {
	public static WebDriver driver;
	protected static void browserlaunch(String browsername) {
		try {
			if (browsername.equalsIgnoreCase("chrome")){
			driver = new ChromeDriver();}
			else if(browsername.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();}
			else if (browsername.equalsIgnoreCase("edge")) {
			driver= new EdgeDriver();
					
				}driver.manage().window().maximize();
		} catch (Exception e) {
		}
		}
			protected static void urllaunch(String url) {
				try {
				
					driver.get(url);
				
			} catch (Exception e) {
				
			}}
		protected static void navigateTo(String navigateurl) {
			try {
				driver.navigate().to(navigateurl);
			} catch (Exception e) {
				
			}
		}
		protected static void navigateback(String navigatebackurl) {
			
			try {
				driver.get(navigatebackurl);
			} catch (Exception e) {
				
			}
		}
		protected static void navigateforward(String navigateforwardurl) {
			try {
				driver.get(navigateforwardurl);
			} catch (Exception e) {
			
			}
		}
		protected static void geturl(String geturl) {
			try {
				driver.get(geturl);
			} catch (Exception e) {
				
			}
		}
		protected static void refreshpage() {
			try {
				driver.navigate().refresh();
			} catch (Exception e) {
			
			}
		}
		protected static void inputpassing(WebElement element,String value) {
			try {
				element.sendKeys(value);
			} catch (Exception e) {
				
			}
		}
		protected static void elementClick(WebElement element) {
			try {
				element.click();
			} catch (Exception e) {
				
			}
			
		}
		protected static void alerthandle(String type) {
			try {
				Alert alert = driver.switchTo().alert();
				if (type.equalsIgnoreCase("accept")) {
				alert.accept();}
				else if(type.equalsIgnoreCase("dismiss")){
					alert.dismiss();
					
				}
			} catch (Exception e) {
				
			}
		}
		protected static void promptalert(String value) {
			try {
				Alert alert = driver.switchTo().alert();
				alert.sendKeys(value);
				alert.accept();
			} catch (Exception e) {
			
			}
			
		}
		protected static void takesScreenshot() {
			try {
				Date currentDate = new Date();
				String replace = currentDate.toString().replace(" ","_").replace(":","_");
				File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				FileHandler.copy(source, new File(".//screenshot//" + replace +".png"));
			} catch (Exception e) {
				
			} 
			}
		protected static void actionmethod(WebElement element,String type) {
			Actions action = new Actions(driver);
			if(type.equalsIgnoreCase("click")) {
				action.click(element).perform();
			}
			else if(type.equalsIgnoreCase("doubleclick")) {
				action.doubleClick().perform();
			}
			else if (type.equalsIgnoreCase("right click")) {
				action.contextClick().perform();
			}
			
		}
		protected static void javascriptmethod(WebElement element, String type) {
			try {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				if(type.equalsIgnoreCase("scroll into view")) {
					js.executeScript("argument[0],scrollIntoView(true)", element);
				}else if (type.equalsIgnoreCase("scroll down")) {
					js.executeScript("window.scrollBy(0,700)");
				}else if (type.equalsIgnoreCase("scroll up")) {
					js.executeScript("window.scrollBy(0,-700)");
				}else if (type.equalsIgnoreCase("sendkeys")) {
					js.executeScript("arguments[0].setAttribute('value','karthick');",element);
				}else if (type.equalsIgnoreCase("click")) {
					js.executeScript("argument[0],click()", element);
				}
			} catch (Exception e) {
			
			}
		
		}
		protected static void closeorquit(String type){
			try {
				if(type.equalsIgnoreCase("close")) {
					driver.close();
				}else if(type.equalsIgnoreCase("quit")){
					driver.quit();
				}
			} catch (Exception e) {
			
			}
			
		}protected static String getText(WebElement element) {
			String text = element.getText();
			return text;
			
			
		}
				
		
		
		}
	
		

	


