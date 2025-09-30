package stepDefinitions;

import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

import pageObjects.AddcustomerPage;
import pageObjects.LoginPage;
import pageObjects.SearchCustomerPage;

public class BaseClass {

public WebDriver driver;
public LoginPage lp;
public AddcustomerPage addCust;
public SearchCustomerPage searchCust;
public static Logger logger;
public Properties configProp;

   //created for generating random string for unique email id
   public String randomeString()
   {
	String generatedstring = RandomStringUtils.randomAlphabetic(5);
	return(generatedstring);
   }

}
