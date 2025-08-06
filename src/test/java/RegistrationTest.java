import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Rule;
import org.junit.Test;
import user.User;
import user.UserAPI;
import user.UserGenerator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class RegistrationTest {

    private final static String wrongPasswordMessage = "Некорректный пароль";

    @Rule
    public BrowserRule browserRule = new BrowserRule();

    UserAPI userAPI = new UserAPI();
    User user = UserGenerator.getRandomUser();
    User userIncorrectPassword = UserGenerator.getUserWithIncorrectPassword();

    @Test
    @DisplayName("Успешная регистрация пользователя")
    @Description("Проверка успешной регистрации пользователя с валидными данными")
    public void registerUserSuccessfulTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        RegisterPage registerPage = new RegisterPage(browserRule.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.clickRegisterButton();
        registerPage.fillEmail(user.getEmail());
        registerPage.fillName(user.getName());
        registerPage.fillPassword(user.getPassword());
        registerPage.clickRegisterButton();
        assertTrue(loginPage.isLoginButtonDisplayed());
    }

    @Test
    @DisplayName("Ошибка при регистрации пользователя")
    @Description("Проверка отображения ошибки при регистрации с некорректным паролем")
    public void registerUserUnsuccessfulTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        RegisterPage registerPage = new RegisterPage(browserRule.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.clickRegisterButton();
        registerPage.fillEmail(userIncorrectPassword.getEmail());
        registerPage.fillName(userIncorrectPassword.getName());
        registerPage.fillPassword(userIncorrectPassword.getPassword());
        registerPage.clickRegisterButton();
        String errorMessageActual = registerPage.getErrorText();
        assertEquals(wrongPasswordMessage, errorMessageActual);
    }

    @After
    public void deleteUser() {
        try {
            userAPI.deleteUserRequest(user);
            userAPI.deleteUserRequest(userIncorrectPassword);
        } catch (Exception e) {
            System.out.println("Ошибка при удалении пользователя: " + e.getMessage());
        }
    }
}