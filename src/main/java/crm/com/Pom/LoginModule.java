package crm.com.Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginModule  {
	@FindBy(name= "username")
	private WebElement username;
	
	@FindBy(xpath="//input[@type='password']")
	private WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement login_button;
	
	@FindBy(xpath="//p[text()='Forgot your password? ']")
	private WebElement forgot_password;
	
	@FindBy(xpath="//h5[@class='oxd-text oxd-text--h5 orangehrm-login-title']")
	private WebElement Login;
	
	@FindBy(xpath="(//a[@target='_blank'])[1]")
	private WebElement Linkedin;
	
	@FindBy(xpath="(//a[@target='_blank'])[2]")
	private WebElement FaceBook;
	
	@FindBy(xpath="(//a[@target='_blank'])[3]")
	private WebElement Twitter;
	
	@FindBy(xpath="(//a[@target='_blank'])[4]")
	private WebElement Youtube;
	
	@FindBy(xpath="//div[@class='orangehrm-login-branding']")
	private WebElement Logo;
	
	public LoginModule(WebDriver driver) {
		PageFactory.initElements(driver, this);
		
	}
	public void username(String data) {
		username.sendKeys(data);
		
		
	}
	public WebElement username() {
		return username;
	}
		
	public void password(String data) {
		password.sendKeys(data);
	}
	public void loginButton() {
		login_button.click();
	}
	public void forgotpassword() {
		forgot_password.click();
	}
	public void Login() {
		Login.click();
	}
	public void linkedein() {
		if(Linkedin.isDisplayed()) {
			Linkedin.click();
			
		}
	}
		public void facebook() {
			if(FaceBook.isDisplayed()) {
				FaceBook.click();
				
			}
			}
		public void twitter() {
			if(Twitter.isDisplayed()) {
				Twitter.click();
				
			}
		
	}
		public void youtube() {
			if(Youtube.isDisplayed()) {
				Youtube.click();
				
			}
		
	}
		public void logo() {
			Logo.isDisplayed();
		}

	
}

	




