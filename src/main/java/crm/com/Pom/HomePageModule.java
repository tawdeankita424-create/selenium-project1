package crm.com.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageModule {
	@FindBy(xpath="//span[text()='PIM']")
	private WebElement PIM;
	
	@FindBy(xpath="//span[text()='Leave']")
	private WebElement Leave;
	
	@FindBy(xpath="//span[text()='Time']")
	private WebElement Time;
	
	@FindBy(xpath="//span[text()='Recruitment']")
	private WebElement Recruitment;
	
	@FindBy(xpath="//span[text()='My Info']")
	private WebElement MyInfo;
	
	@FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[7]")
	private WebElement Performance;
	
	@FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[8]")
	private WebElement DashBoard;
	
	@FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[9]")
	private WebElement Directory;
	
	@FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[10]")
	private WebElement maintaince;
	
	@FindBy(xpath="(//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'])[11]")
	private WebElement claim;
	

	


public HomePageModule(WebDriver driver) {
	PageFactory.initElements(driver, this);
}
	
	
	public void pim() {
		if(PIM.isDisplayed()) {
			PIM.click();
			
		}
		}
	public void leave() {
		if(Leave.isDisplayed()) {
			Leave.click();
			
		}
		}
	public void time() {
		if(Time.isDisplayed()) {
			Time.click();
			
		}
		}
	public void recruitment() {
		if(Recruitment.isDisplayed()) {
			Recruitment.click();
			
		}
	}
	public void myinfo() {
		if(MyInfo.isDisplayed()) {
			MyInfo.click();
			
		}
	}
	public void performance() {
		if(Performance.isDisplayed()) {
			Performance.click();
			
		}
	}
	public void dashboard() {
		if(DashBoard.isDisplayed()) {
			DashBoard.click();
			
		}
	}
	public void directory() {
		if(Directory.isDisplayed()) {
			Directory.click();
			
		}
	}
	public void maintaince() {
		if(maintaince.isDisplayed()) {
			maintaince.click();
			
		}
	}
	public void claim() {
		if(claim.isDisplayed()) {
			claim.click();
			
		}
	}
	
	
	

}



