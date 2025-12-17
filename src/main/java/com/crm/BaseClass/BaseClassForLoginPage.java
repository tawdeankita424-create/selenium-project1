package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
//import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.crm.FileUtility.ReadFile;

public class BaseClassForLoginPage {
	public static WebDriver driver=null;
			@BeforeMethod
			
			public void preCondition() throws IOException{
				String browser=ReadFile.Properties("browser");
				String url=ReadFile.Properties("url");
				if(browser.equalsIgnoreCase("chrome")) {
					driver=new ChromeDriver();
				}
				if(browser.equalsIgnoreCase("edge")) {
					driver=new EdgeDriver();
				}
				if(browser.equalsIgnoreCase("firefox")) {
					driver=new FirefoxDriver();
				}
				else {
					driver=new ChromeDriver();
			driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			driver.get(url);
			
		}
	
			}
		@AfterMethod
		public void postCondition() {
			driver.quit();
		}

	}



