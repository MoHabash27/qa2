
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.BaseTest;

public class LoginTests extends BaseTest {

    @Test
    public void validLogin() {
        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "secret_sauce");
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html");
    }

    @Test
    public void invalidPassword() {
        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "wrong_password");
        Assert.assertTrue(lp.getErrorMessage().contains("Username and password do not match"));
    }

    @Test
    public void invalidUsername() {
        LoginPage lp = new LoginPage(driver);
        lp.login("fake_user", "secret_sauce");
        Assert.assertTrue(lp.getErrorMessage().contains("do not match"));
    }

    @Test
    public void emptyFields() {
        LoginPage lp = new LoginPage(driver);
        lp.login("", "");
        Assert.assertTrue(lp.getErrorMessage().contains("Username is required"));
    }

    @Test
    public void emptyPassword() {
        LoginPage lp = new LoginPage(driver);
        lp.login("standard_user", "");
        Assert.assertTrue(lp.getErrorMessage().contains("Password is required"));
    }

    @Test
    public void lockedOutUser() {
        LoginPage lp = new LoginPage(driver);
        lp.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(lp.getErrorMessage().contains("locked out"));
    }

    @Test
    public void problemUser() {
        LoginPage lp = new LoginPage(driver);
        lp.login("problem_user", "secret_sauce");
        Assert.assertEquals(driver.getCurrentUrl(),"https://www.saucedemo.com/inventory.html");
    }
}
