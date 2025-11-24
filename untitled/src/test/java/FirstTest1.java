import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class FirstTest1 extends BaseTest {

    @Test
    public void checkZipCodeInput() {
        loginPage.open();
        loginPage.login();

        boolean isErrorAppear = driver.findElement(By.cssSelector(".error_message")).isDisplayed();
        assertTrue(isErrorAppear, "Error message does not appear");

        String errorMessageText = driver.findElement(By.cssSelector(".error_message")).getText();
        assertEquals(errorMessageText, "Oops, error on page. ZIP code should have 5 digits");
    }

    @Test
    public void checkZipCodeFiveDigitInput() {
        loginPage.open();
        loginPage.login();

        boolean isRegisterButtonVisible = driver.findElement(By.cssSelector("[value='Register']")).isDisplayed();
        assertTrue(isRegisterButtonVisible, "Register btn is not visible");
    }

}