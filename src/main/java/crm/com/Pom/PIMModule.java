package crm.com.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMModule {
	@FindBy(xpath="(//input[@placeholder='Type for hints...'])[1]")
	private WebElement employeeName;

	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement empid;
	
	@FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
	private WebElement select1;
	
	@FindBy(xpath="(//div[@class='oxd-select-text-input'])[2]")
	private WebElement currentEmp;
	
	@FindBy(xpath="(//input[@placeholder='Type for hints...'])[2]")
	private WebElement supervisior;
	
	@FindBy(xpath="(//div[@class='oxd-select-text-input'])[3]")
	private WebElement select2;
	
	@FindBy(xpath="(//div[@class='oxd-select-text-input'])[4]")
	private WebElement subunit;

	@FindBy(xpath="//button[text()=' Reset ']")
	private WebElement reset;
	
	@FindBy(xpath="//button[text()=' Search ']")
	private WebElement search;
	
public PIMModule(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void pim() {
	employeeName.click();
}
public void empid() {
	empid.click();
}
public void select1() {
	select1.click();
}
public void currentEmployee() {
	currentEmp.click();
}
public void supervisior() {
	supervisior.click();
}
public void select2() {
	select2.click();
}
public void subunit() {
	subunit.click();
}
public void reset() {
	reset.click();
}
public void search() {
	search.click();
}
}




