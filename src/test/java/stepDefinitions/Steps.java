package stepDefinitions;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import pageObjects.AddcustomerPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class Steps extends BaseClass 
{
	@Before
	public void setup() throws IOException
	{
	     
		logger=Logger.getLogger("vendget_cucumber"); //added logger
		PropertyConfigurator.configure("log4j.properties"); //added logger
			
		//reading config properties file
		configProp= new Properties();
		FileInputStream configPropfile=new FileInputStream("config.properties");
		configProp.load(configPropfile);
		
		
		String br= configProp.getProperty("browser");
		
		if(br.equals("chrome"))
		{
		System.setProperty("webdriver.chrome.driver", configProp.getProperty("chromepath"));
        driver = new ChromeDriver();
		}
		else if(br.equals("firefox"))
		{
		System.setProperty("webdriver.gecko.driver", configProp.getProperty("firefoxpath"));
		driver= new FirefoxDriver();
		}
		else if(br.equals("edge"))
		{
		System.setProperty("webdriver.edge.driver", configProp.getProperty("edgepath"));
		driver= new EdgeDriver();
		}
   
        logger.info("....launching browser....");
	}
	
	
	@Given("user launch chrom browser")
	public void user_launch_chrom_browser() {
		
	    lp= new LoginPage(driver);
	}

	@When("user open url {string}")
	public void user_open_url(String url) {
		logger.info("....opening URL....");
		driver.get("http://admin-demo.nopcommerce.com/login");
		driver.manage().window().maximize();
	}

	@When("user enters email as {string} and password as {string}")
	public void user_enters_email_as_and_password_as(String email, String password) {
		logger.info("....providing login details....");
		lp.SetUserName(email);
		lp.setPassword(password);
	    	}

	@When("click on login")
	public void click_on_login() {
		logger.info("....started login....");
	    lp.clickLogin();
	}

	@Then("page title should be {string}")
	public void page_title_should_be(String title) {
	    if(driver.getPageSource().contains("Login was unsuccessful"))
	    {
	    	driver.close();
	    	logger.info("....login passed....");
	    	Assert.assertTrue(false);
	    }
	    else
	    {
	    	logger.info("....login failed....");
	    	Assert.assertEquals(title, driver.getTitle());
	    }
	}

	@When("user click on logout link")
	public void user_click_on_logout_link() throws InterruptedException {
		logger.info("....clicking on logout link....");
	    lp.clickLogout();
	    Thread.sleep(3000);
	}

	@Then("close browser")
	public void close_browser() {
		logger.info("....closing browser....");
	    driver.quit();
	}
	
	// add customer step definitions
	
	@Then("user can view dashboard")
	public void user_can_view_dashboard() {
	addCust= new AddcustomerPage(driver);
	Assert.assertEquals("Dashboard / nopCommerce administration", addCust.getPageTitle());
	    
	}

	@When("user click on customers menu")
	public void user_click_on_customers_menu() throws InterruptedException {
	Thread.sleep(3000);
	addCust.clickOnCustomerMenu();    
	}

	@When("user click on customers menu item")
	public void user_click_on_customers_menu_item() throws InterruptedException {
		Thread.sleep(3000);
		addCust.clickOnCustomerMenuItem();   
	}

	@When("click on add new button")
	public void click_on_add_new_button() throws InterruptedException {
		Thread.sleep(3000);
		addCust.clickOnAddNewBtn();
	}
	
	@Then("user can view add new customer page")
	public void user_can_view_add_new_customer_page() {
		addCust= new AddcustomerPage(driver);
		Assert.assertEquals("Add a new customer / nopCommerce administration", addCust.getPageTitle());    
	}

	@When("user enter customer info")
	public void user_enter_customer_info() throws InterruptedException {
		logger.info("....adding new customer & providing customer details....");
	
	String email= randomeString()+"@gmail.com";
	addCust.setEmail(email);
	addCust.setPassword("test123");	
	//registered default
	//customer can not both 'Guests' and 'Registerd'customer roles
	//add customer to 'Guests' or Registered customer roles	
	addCust.setFirstName("Amit");
	addCust.setLastName("kumar");
	addCust.selectGender("Male");
	addCust.setCompanyName("QA spark");
	addCust.clickOnIsTaxExempt();
	addCust.selectNewsletter("nopCommerce admin demo store");
	//addCust.selectCustomerRoles("Registered");
	addCust.selectManagerOfVendor("Vendor 2");
	addCust.clickOnActive();
	addCust.clickMustChangePassword();
	addCust.setAdminComment("software testing...");
	}

	@When("click on save button")
	public void click_on_save_button() {
		logger.info("....saving customer data....");
	addCust.clickOnSaveBtn();    
	}

	@Then("user can view confirmation message {string}")
	public void user_can_view_confirmation_message(String string) {
	Assert.assertTrue(driver.findElement(By.tagName("Body")).getText().contains("The new customer has been added successfully."));   
	}
	
	//steps for searching customer using email id
	
	@When("user enter customer email")
	public void user_enter_customer_email() {
		logger.info("....searching customer by using email....");
		searchCust=new SearchCustomerPage(driver);
		searchCust.setEmail("steve_gates@nopCommerce.com");
	}
	
	@When("click on search button")
	public void click_on_search_button() throws InterruptedException {
		searchCust.clickSearch();
		Thread.sleep(3000);
	}

	@Then("user should found email in search table")
	public void user_should_found_email_in_search_table() {
	boolean	status=searchCust.SearchCustomerByEmail("steve_gates@nopCommerce.com"); 
	Assert.assertEquals(true, status);
	}
	
	//steps for searching customer by name
	
	@When("enter customer firstname")
	public void enter_customer_firstname() {
		logger.info("....searching customer by using name....");
		searchCust=new SearchCustomerPage(driver);
		searchCust.setFirstName("Steve");
	}
	
	@When("enter customer lastname")
	public void enter_customer_lastname() {
		searchCust.setLastName("Gates");    
	}
	
	@Then("user should found name in search table")
	public void user_should_found_name_in_search_table() {
		boolean status = searchCust.SearchCustomerByName("Steve Gates");  
		Assert.assertEquals(true, status);
	}
	
}
