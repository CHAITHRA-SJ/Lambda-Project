package test;

import java.time.Duration;


import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.Base;
import pages.Login;
import pages.Register;

public class Test extends Base {
	@org.testng.annotations.Test(priority = 1)
	public void test1() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Register r = new Register(driver);
		r.movetoAccount();
		r.Rclick1();
		String actualUrl = r.url();
		Assert.assertEquals(actualUrl, "https://ecommerce-playground.lambdatest.io/index.php?route=account/register");
		r.enter_firstName("Mia");
		r.enter_lastName("Krish");
		r.enter_email("MiaK@gmail.com");
		r.enter_telephone("9078452136");
		r.enter_password("M12345678");
		r.enter_confirmPassword("M12345678");
		r.Rclick2();
		r.Rclick3();
		r.Rclick4();
	}
	
	@org.testng.annotations.Test(priority = 1)
	public void test2() {
		Login l = new Login(driver);
		l.movetoAccount();
		l.Lclick1();
		l.enter_logEmail("MiaK@gmail.com");
		l.enter_logPassword("M12345678");
		l.Lclick2();
	}
}
