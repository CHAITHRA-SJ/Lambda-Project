package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
	public WebDriver driver;
	Actions act;
	
	@FindBy(xpath = "//i[@class='icon fas fa-user']//following-sibling::div/span") WebElement my_account;
	@FindBy(xpath = "//a[@href='https://ecommerce-playground.lambdatest.io/index.php?route=account/login']") WebElement Login;
	@FindBy(id = "input-email") WebElement logEmail;
	@FindBy(id = "input-password") WebElement logPassword;
	@FindBy(xpath = "//input[@value='Login']") WebElement logIn;
	
	public Login(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		act = new Actions(driver);
	}
	// method
	public void movetoAccount() {
		act.moveToElement(my_account);
		act.build().perform();
	}
	public void Lclick1() {
		Login.click();
	}
	public void enter_logEmail(String email) {
		logEmail.sendKeys(email);
	}
	public void enter_logPassword(String password) {
		logPassword.sendKeys(password);
	}
	public void Lclick2() {
		logIn.click();
	}
	public boolean logIn_select() {
		return logIn.isSelected();
	}
}
