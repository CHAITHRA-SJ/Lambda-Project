package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Register {
	public WebDriver driver;
	Actions act;
	
	
	@FindBy(xpath = "//i[@class='icon fas fa-user']//following-sibling::div/span") WebElement my_account;
	@FindBy(xpath = "//a[@href='https://ecommerce-playground.lambdatest.io/index.php?route=account/register']//div/span") WebElement register;
	@FindBy(id = "input-firstname") WebElement firstName;
	@FindBy(id = "input-lastname") WebElement lastName;
	@FindBy(id = "input-email") WebElement eMail;
	@FindBy(id = "input-telephone") WebElement telePhone;
	@FindBy(id = "input-password") WebElement PassWord;
	@FindBy(id = "input-confirm") WebElement confirmPassword;
	@FindBy(xpath = "//label[@for='input-newsletter-yes']") WebElement Yes;
	@FindBy(xpath = "//label[@for='input-agree']") WebElement checkBox;
	@FindBy(xpath = "//input[@value='Continue']") WebElement Continue;
	
	
	public Register(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		act = new Actions(driver);
	}
	
	public String url() {
		return driver.getCurrentUrl();
	}
	public void movetoAccount() {
		act.moveToElement(my_account);
		act.build().perform();
	}
	public void Rclick1() {
		register.click();
	}
	
	public void enter_firstName(String firstname) {
		firstName.sendKeys(firstname);
	}
	public void enter_lastName(String lastname) {
		lastName.sendKeys(lastname);
	}
	public void enter_email(String email) {
		eMail.sendKeys(email);
	}
	public void enter_telephone(String telephone) {
		telePhone.sendKeys(telephone);
	}
	public void enter_password(String password) {
		PassWord.sendKeys(password);
	}
	public void enter_confirmPassword(String confirmpassword) {
		confirmPassword.sendKeys(confirmpassword);
	}
	public void Rclick2() {
		Yes.click();
	}
	public void Rclick3() {
		checkBox.click();
	}
	public void Rclick4() {
		Continue.click();
	}
}
