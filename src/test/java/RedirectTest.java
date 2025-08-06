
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

public class RedirectTest {

    @Rule
    public BrowserRule browserRule = new BrowserRule();

    UserAPI userAPI = new UserAPI();
    User user = UserGenerator.getRandomUser();

    @Before
    public void createUser(){
        userAPI.createUserRequest(user);
    }

    @Test
    @DisplayName("Переход по клику на <Личный кабинет>")
    @Description("Проверка перехода в личный кабинет по клику на соответствующую кнопку")
    public void redirectToUserProfileTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(browserRule.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.fillEmail(user.getEmail());
        loginPage.fillPassword(user.getPassword());
        loginPage.clickLoginButton();
        personalAccountPage.clickPersonalAccountButton();
        assertTrue(personalAccountPage.checkProfileButton());
    }

    @Test
    @DisplayName("Переход по клику на <Конструктор>")
    @Description("Проверка перехода в конструктор по клику на соответствующую кнопку из личного кабинета")
    public void redirectToConstructorTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(browserRule.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.fillEmail(user.getEmail());
        loginPage.fillPassword(user.getPassword());
        loginPage.clickLoginButton();
        personalAccountPage.clickPersonalAccountButton();
        mainPage.clickConstructorButton();
        assertTrue(personalAccountPage.checkOrderButton());
    }

    @Test
    @DisplayName("Переход по клику на логотип")
    @Description("Проверка перехода на главную страницу по клику на логотип из личного кабинета")
    public void redirectToLogoTest() {
        MainPage mainPage = new MainPage(browserRule.getWebDriver());
        LoginPage loginPage = new LoginPage(browserRule.getWebDriver());
        PersonalAccountPage personalAccountPage = new PersonalAccountPage(browserRule.getWebDriver());
        mainPage.clickLoginButton();
        loginPage.fillEmail(user.getEmail());
        loginPage.fillPassword(user.getPassword());
        loginPage.clickLoginButton();
        personalAccountPage.clickPersonalAccountButton();
        mainPage.clickLogoButton();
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