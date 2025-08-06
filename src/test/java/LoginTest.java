import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import user.User;
import user.UserAPI;
import user.UserGenerator;

import static org.junit.Assert.assertTrue;

public class LoginTest {

    @Rule
    public BrowserRule browserRule = new BrowserRule();

    UserAPI userAPI = new UserAPI();
    User user = UserGenerator.getRandomUser();


    @Before
    public void createUser(){
        userAPI.createUserRequest(user);
    }

    @Test
    @DisplayName("Вход по кнопке <Войти в аккаунт> на главной")
    @Description("Проверка входа пользователя через кнопку 'Войти в аккаунт' на главной странице")
    public void loginUserByLoginButtonTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(browserRule.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.fillEmail(user.getEmail());
        loginPage.fillPassword(user.getPassword());
        loginPage.clickLoginButton();
        assertTrue(personalAccountPage.checkOrderButton());
    }

    @Test
    @DisplayName("Вход через кнопку <Личный кабинет>")
    @Description("Проверка входа пользователя через кнопку 'Личный кабинет' на главной странице")
    public void loginUserByPersonalAccountButtonTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(browserRule.getWebDriver());
        mainPage.clickPersonalAccountButton();
        loginPage.fillEmail(user.getEmail());
        loginPage.fillPassword(user.getPassword());
        loginPage.clickLoginButton();
        assertTrue(personalAccountPage.checkOrderButton());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа пользователя через кнопку 'Войти' на странице регистрации")
    public void loginUserByButtonOnRegistrationFormTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(browserRule.getWebDriver());
        RegisterPage registerPage = new RegisterPage(browserRule.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.clickRegisterButton();
        registerPage.clickLoginButton();
        loginPage.fillEmail(user.getEmail());
        loginPage.fillPassword(user.getPassword());
        loginPage.clickLoginButton();
        assertTrue(personalAccountPage.checkOrderButton());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа пользователя через кнопку 'Войти' на странице восстановления пароля")
    public void loginUserByButtonOnRecoverPasswordFormTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(browserRule.getWebDriver());
        RecoverPasswordPage recoverPasswordPage = new RecoverPasswordPage(browserRule.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.clickRecoverButton();
        recoverPasswordPage.clickLoginButton();
        loginPage.fillEmail(user.getEmail());
        loginPage.fillPassword(user.getPassword());
        loginPage.clickLoginButton();
        assertTrue(personalAccountPage.checkOrderButton());
    }

    @After
    public void deleteUser() {
        try {
            userAPI.deleteUserRequest(user);
        } catch (Exception e) {
            System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
        }
    }
}