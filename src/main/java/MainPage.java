import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MainPage {
    private final WebDriver driver;
    private final By loginButton = By.xpath(".//button[text() = 'Войти в аккаунт']");
    private final By personalAccountButton = By.xpath(".//p[text() = 'Личный Кабинет']");
    private final By constructorButton = By.xpath(".//p[text() = 'Конструктор']");
    private final By logo = By.xpath(".//div[contains(@class, 'logo')]");
    private final By activeTab = By.xpath(".//div[contains(@class, 'tab_type_current')]");
    private final By bunsButton = By.xpath(".//span[text()='Булки']/..");
    private final By sauceButton = By.xpath(".//span[text()='Соусы']/..");
    private final By fillingButton = By.xpath(".//span[text()='Начинки']/..");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Click on login button on Main page")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Click on constructor button on Main page")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    @Step("Click on Personal Account button on Main page")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Click on logo button on Main page")
    public void clickLogoButton() {
        driver.findElement(logo).click();
    }

    @Step("Click on buns button on Main page")
    public void clickBunsButton() {
        driver.findElement(bunsButton).click();
    }

    @Step("Click on sauce button on Main page")
    public void clickSauceButton() {
        driver.findElement(sauceButton).click();
    }

    @Step("Click on filling button on Main page")
    public void clickFillingButton() {
        driver.findElement(fillingButton).click();
    }

    @Step("Active tab name check")
    public String getActiveTabName() {
        return driver.findElement(activeTab).getText();
    }
}