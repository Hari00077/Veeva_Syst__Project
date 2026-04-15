package utils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DriverFactory {
public static WebDriver initDriver(String browser){
if(browser.equals("edge")){
WebDriverManager.edgedriver().setup();
return new EdgeDriver();
}
WebDriverManager.chromedriver().setup();
return new ChromeDriver();
}
}