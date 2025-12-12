package tests;

import enums.TitleNaming;
import io.qameta.allure.*;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import users.User;
import users.UserFactory;
import utils.AllureUtils;


import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @DataProvider()
    public Object[][] loginData() {
        return new Object[][]{
//                 {locked, password, "Epic sadface: Sorry, this user has been locked out."}
//                 {"", "secret_sauce", "Epic sadface: Username is required"},
//                 {"standard_user", "", "Epic sadface: Password is required"},
//                 {"Locked_out_user", "secret_sauce", "Epic sadface: Username and password do not match any user in this service"}
//
//         };
//     }
                {UserFactory.withLockedUserPermission(),
                        "Epic sadface: Sorry, this user has been locked out."},

                {UserFactory.withUsernameOnly(""),
                        "Epic sadface: Username is required"},

                {UserFactory.withPasswordOnly(""),
                        "Epic sadface: Password is required"},

                {new User("Locked_out_user", "secret_sauce"),
                        "Epic sadface: Username and password do not match any user in this service"}

        };
    }

    @Epic("Создание лида")
    @Feature("Создание с карточки клиента")
    @Story("Пангинация")
    @Severity(SeverityLevel.BLOCKER)
    @Owner("KuznetsovaAR Kuz@ddd.com")
//@Issue("баг")
//@TmsLink("тест-кейс")
    @Flaky
//    @Test()
//    public void checkIncorrectLogin(User user, String errorMsg) throws InterruptedException {
//        //System.out.println("LoginTest inc is running in thread: " + Thread.currentThread().getId());
//        loginPage.open();
//        loginPage.login(UserFactory.withLockedUserPermission());
//        //AllureUtils.takeScreenshot(driver);
//        assertTrue(loginPage.isErrorMsgAppear(), "Error message does not appear");
//        assertEquals(loginPage.errorMessageText(), errorMsg);
//    }

    @Test(dataProvider = "loginData")
    public void checkIncorrectLogin(User user, String errorMsg) {
        loginPage.open();
        loginPage.login(user);
        assertTrue(loginPage.isErrorMsgAppear(), "Error message does not appear");
        assertEquals(loginPage.errorMessageText(), errorMsg);
    }

    @Test(priority = 2, enabled = true, invocationCount = 1, alwaysRun = true)
    public void checkCorrectLogin() {
        // System.out.println("LoginTest corr is running in thread: " + Thread.currentThread().getId());

        loginPage.open();
        loginPage.login(user, password);

        assertTrue(productsPage.isPageLoaded(TitleNaming.PRODUCTS.getDisplayName()), "Register btn is not visible");
    }
}
