package base;

import org.openqa.selenium.WebDriver;
import java.time.Duration;
import utils.*;

public class BaseTest {

    protected static WebDriver driver;

    public void setUp() {
        driver = DriverFactory.initDriver(
                ConfigReader.initProp().getProperty("browser")
        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get(ConfigReader.initProp().getProperty("url"));
    }

    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}