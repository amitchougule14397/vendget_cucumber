package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class AddcustomerPage {
	public WebDriver ldriver;
	
	public AddcustomerPage(WebDriver rdriver)
	{
		ldriver=rdriver;
		PageFactory.initElements(ldriver, this);
	}
	
	By lnkCustomers_menu=By.xpath("//a[@href='#']//p[contains(text(),'Customers')]");
	By lnkCustomers_menuitem=By.xpath("//a[@href='/Admin/Customer/List']//p[contains(text(),'Customers')]");
	By btnAddnew=By.xpath("//a[@class='btn btn-primary']");
	By txtEmail=By.xpath("//input[@id='Email']");
	By txtPassword=By.xpath("//input[@id='Password']");
	By txtFirstName=By.xpath("//input[@id='FirstName']");
	By txtLastName=By.xpath("//input[@id='LastName']");
	By radioBtnMaleGender=By.xpath("//input[@id='Gender_Male']");
	By radioBtnFemaleGender=By.xpath("//input[@id='Gender_Female']");
	By txtCompanyName=By.xpath("//input[@id='Company']");
	By checkboxIsTaxExempt=By.xpath("//input[@id='IsTaxExempt']");
	
	// Clickable dropdown container
	By dropdownNewsletter = By.xpath("//label[text()='Newsletter']/following::span[@class='select2-selection select2-selection--multiple'][1]");

	// Search box inside the expanded dropdown
	By newsletterSearchBox = By.xpath("//input[@class='select2-search__field']");

	
	// Locators for Customer Roles
	//By dropdownCustomerRoles = By.xpath("//label[text()='Customer roles']/following::div[contains(@class,'select2-selection')]"); 
	//By customerRolesSearchBox = By.xpath("//input[@class='select2-search__field']");
	
	By dropdownManagerOfVendor = By.id("VendorId"); 
	
	By checkboxActive=By.xpath("//input[@id='Active']");
	By checkboxMustChangePassword=By.xpath("//input[@id='MustChangePassword']");
	By txtAdminComment=By.xpath("//textarea[@id='AdminComment']");
	By txtSave=By.xpath("//button[@name='save']");
	
	//Action methods
	
	public String getPageTitle()
	{
		return ldriver.getTitle();
	}
	public void clickOnCustomerMenu() 
	{
		ldriver.findElement(lnkCustomers_menu).click();
	}
	
	public void clickOnCustomerMenuItem() 
	{
		ldriver.findElement(lnkCustomers_menuitem).click();
	}
	
	public void clickOnAddNewBtn() 
	{
		ldriver.findElement(btnAddnew).click();
	}
	
	public void setEmail(String email) 
	{
		ldriver.findElement(txtEmail).sendKeys(email);
	}
	
	public void setPassword(String password) 
	{
		ldriver.findElement(txtPassword).sendKeys(password);
	}
	
	public void setFirstName(String firstname) 
	{
		ldriver.findElement(txtFirstName).sendKeys(firstname);
	}
	
	public void setLastName(String lastname) 
	{
		ldriver.findElement(txtLastName).sendKeys(lastname);
	}
	
	public void selectGender(String gender) {
	    if (gender.equalsIgnoreCase("male")) {
	        ldriver.findElement(radioBtnMaleGender).click();
	    } else if (gender.equalsIgnoreCase("female")) {
	        ldriver.findElement(radioBtnFemaleGender).click();
	    } else {
	        throw new IllegalArgumentException("Invalid gender option: " + gender);
	    }
	}
	
	public void setCompanyName(String companyname) 
	{
		ldriver.findElement(txtCompanyName).sendKeys(companyname);
	}
	
	public void clickOnIsTaxExempt() 
	{
		ldriver.findElement(checkboxIsTaxExempt).click();
	}
	
	public void selectNewsletter(String newsletterName) {
	    // 1️⃣ Click dropdown to expand
	    ldriver.findElement(dropdownNewsletter).click();

	    // 2️⃣ Type the newsletter name
	    WebElement searchBox = ldriver.findElement(newsletterSearchBox);
	    searchBox.sendKeys(newsletterName);

	    // 3️⃣ Select the matching option
	    WebElement option = ldriver.findElement(
	        By.xpath("//li[contains(@class,'select2-results__option') and text()='" + newsletterName + "']")
	    );
	    option.click();
	}

	

	
	public void selectManagerOfVendor(String vendorName) {
	    WebElement vendorDropdown = ldriver.findElement(dropdownManagerOfVendor);
	    Select select = new Select(vendorDropdown);
	    select.selectByVisibleText(vendorName);  // e.g., "Vendor 2"
	}

	
	public void clickOnActive() 
	{
		ldriver.findElement(checkboxActive).click();
	}
	
	public void clickMustChangePassword() 
	{
		ldriver.findElement(checkboxMustChangePassword).click();
	}
	
	public void setAdminComment(String andminComment) 
	{
		ldriver.findElement(txtAdminComment).sendKeys(andminComment);
	}
	
	public void clickOnSaveBtn() 
	{
		ldriver.findElement(txtSave).click();
	}
	
}
