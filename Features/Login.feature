Feature:Login
@sanity
Scenario:Successful Login with Valid Credentials
Given user launch chrom browser
When user open url "http://admin-demo.nopcommerce.com/login"
And user enters email as "admin@yourstore.com" and password as "admin"
And click on login
Then page title should be "Dashboard / nopCommerce administration"
When user click on logout link
Then page title should be "nopCommerce demo store. Login"
And close browser

@regression
Scenario Outline: Login Data Driven
Given user launch chrom browser
When user open url "http://admin-demo.nopcommerce.com/login"
And user enters email as "<email>" and password as "<password>"
And click on login
Then page title should be "Dashboard / nopCommerce administration"
When user click on logout link
Then page title should be "nopCommerce demo store. Login"
And close browser

Examples:
| email | password |
| admin@yourstore.com | admin |
| admin1@yourstore.com | admin123 |