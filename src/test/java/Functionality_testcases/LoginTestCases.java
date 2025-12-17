package Functionality_testcases;

import static org.testng.Assert.assertFalse;

import static org.testng.Assert.assertTrue;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;

//import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;


import com.crm.BaseClass.BaseClassForLoginPage;
import com.crm.FileUtility.ReadFromExcel;

import crm.com.Pom.LoginModule;

@Listeners(com.crm.Listeners.ListenersOfAssignment.class)
public class LoginTestCases extends BaseClassForLoginPage 
{
	
	@Test
	public void tc_001() throws InterruptedException {  
		LoginModule log=new LoginModule(driver);
		boolean output = log.username().isEnabled();
	    assertTrue(output,"username is disabled and defect is found");
		Thread.sleep(2000);
	}
	@Test
	public void tc_002() throws EncryptedDocumentException, IOException {
		String wronguser=ReadFromExcel.readExcel(1, 1, "login");
		String wrondpass=ReadFromExcel.readExcel(1, 1, "login");
		LoginModule log=new LoginModule(driver);
		log.username(wronguser);
		log.username(wrondpass);
		log.loginButton();
		List<WebElement> errorbox = driver.findElements(By.xpath("//div[contains(@class,'oxd-alert oxd-alert--error')]"));
		System.out.println(errorbox.isEmpty());
		assertTrue(errorbox.isEmpty(),"login is successful defect is found");
		
	}

}
