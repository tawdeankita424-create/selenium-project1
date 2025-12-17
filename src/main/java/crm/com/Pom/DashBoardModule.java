package crm.com.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashBoardModule {
	@FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[8]")
    private WebElement dashboard;
	
	@FindBy(xpath="(//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-quick-launch-card'])[1]")
	private WebElement leave;
	
	@FindBy(xpath="(//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-quick-launch-card'])[2]")
	private WebElement timesheet;
	
	@FindBy(xpath="(//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-quick-launch-card'])[3]")
	private WebElement applyLeave;
	
	@FindBy(xpath="(//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-quick-launch-card'])[4]")
	private WebElement myLeave;
	
	@FindBy(xpath="(//div[@class='oxd-grid-item oxd-grid-item--gutters orangehrm-quick-launch-card'])[5]")
	private WebElement myTimeSheets;
	
	@FindBy(xpath="(//p[@class='oxd-text oxd-text--p'])[5]")
	private WebElement pending;
	

public DashBoardModule(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
public void dashBoard() {
	if(dashboard.isDisplayed()) {
		dashboard.click();
	}
	
}
public void leave() {
	if(leave.isDisplayed()) {
		leave.click();
	}
}
public void timeSheet() {
	if(timesheet.isDisplayed()) {
		timesheet.click();
	}
}
public void applyLeave() {
	if(applyLeave.isDisplayed()) {
		applyLeave.click();
	}
}
public void myLeave() {
	if(myLeave.isDisplayed()) {
		myLeave.click();
	}
}
public void myTimeSheet() {
	if(myTimeSheets.isDisplayed()) {
		myTimeSheets.click();
	}
}
public void pending() {
	pending.click();
}


}



