import org.junit.rules.ExternalResource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
import java.io.File;

public class BrowserRule extends ExternalResource {
    private final static String URL = "https://stellarburgers.nomoreparties.site";
    private WebDriver driver;
    private final String browserName;

    public BrowserRule() {
        this.browserName = System.getProperty("browser", "chrome");
    }

    @Override
    protected void before() {
        switch (browserName) {
            case "chrome":
                initDriver("chromedriver.exe");
                break;
            case "yandex":
                initDriver("yandexdriver.exe");
                break;
            default:
                throw new RuntimeException("Unsupported browser: " + browserName);
        }
    }

    private void initDriver(String driverName) {
        File driverFile = new File("src/main/resources/" + driverName);
        if (!driverFile.exists()) {
            throw new RuntimeException("Driver not found: " + driverFile.getAbsolutePath());
        }
        System.setProperty("webdriver.chrome.driver", driverFile.getAbsolutePath());
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
        driver.get(URL);
    }

    public WebDriver getWebDriver() {
        return driver;
    }

    @Override
    protected void after() {
        if (driver != null) {
            driver.quit();
        }
    }
}