package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver local_driver;
    public LoginPage(WebDriver remote_driver)
    {
    	local_driver=remote_driver;
    	PageFactory.initElements(remote_driver, this);
    }
    // identify the web elements in login page
    @FindBy(id="Email")
    @CacheLookup
    WebElement txtEmail;
    
    @FindBy(id="Password")
    @CacheLookup
    WebElement txtPassword;
    
    @FindBy(xpath="//button[@type='submit']")
    @CacheLookup
    WebElement btnLogin;
    
    @FindBy(xpath="//a[normalize-space()='Logout']")
    @CacheLookup
    WebElement lnkLogout;
    
    // write action methods for web elements
    	public void SetUserName(String uname)
    	{
    		txtEmail.clear();
    		txtEmail.sendKeys(uname);
    	}
    	public void setPassword(String pwd)
    	{
    		txtPassword.clear();
    		txtPassword.sendKeys(pwd);
    	}
    	public void clickLogin()
    	{
    		btnLogin.click();
    	}
    	
    	public void clickLogout()
    	{
    		lnkLogout.click();
    	}
}
