package crm.com.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminModule {

	@FindBy(xpath="//a[@class='oxd-main-menu-item active']")
	private WebElement AdminModule;
	
	
	@FindBy(xpath="(//input[@class='oxd-input oxd-input--active'])[2]")
	private WebElement user;
	
	
	@FindBy(xpath="(//span[@class='oxd-topbar-body-nav-tab-item'])[2]")
	private WebElement job;
	
	
	@FindBy(xpath="(//div[@class='oxd-select-text-input'])[1]")
	private WebElement select;
	
	@FindBy(xpath="//input[@placeholder='Type for hints...']")
	private WebElement Hints;
	
	@FindBy(xpath="(//div[@class='oxd-select-text oxd-select-text--active'])[2]")
	private WebElement select2;
	
	@FindBy(xpath="(//button[@type='button'])[1]")
	private WebElement Reset;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement Search;
	
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement Add;
	
	public AdminModule(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	public void adminmodule() {
		AdminModule.click();
		}

    public void user(String data) {
	user.sendKeys(data);
	}

    public void job() {
	job.click();
	}
    public void select1() {
    select.click();	
    }
    public void hints(String data) {
    	Hints.sendKeys(data);
    }
    public void select2() {
        select.click();	
        }
    public void reset() {
    	if(Reset.isEnabled()){
    		Reset.click();
    	}
    }
    public void search() {
    	if(Search.isEnabled()) {
    		Search.click();
    	}
    }
    public void add() {
    	if(Add.isEnabled()) {
    		Add.click();
    	}
    }
    
    
    
    
}




