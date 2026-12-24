package driverFactory;

import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import utils.FileReader;

public class DriverFactory {

    public static ThreadLocal<WebDriver> webDriver = new ThreadLocal<>();

    public static void initializeDriver() {
        String browser = FileReader.get("browser");
        if (browser == null) {
            browser = "chrome";
        }

        if (browser.equalsIgnoreCase("chrome")) {
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");

            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.password_manager_leak_detection", false);
            options.setExperimentalOption("prefs", prefs);

            webDriver.set(new ChromeDriver(options));
        } else if (browser.equalsIgnoreCase("firefox")) {
            webDriver.set(new FirefoxDriver());
            getDriver().manage().window().maximize();
        } else {
            throw new RuntimeException("Unsupported browser: " + browser);
        }
    }

    public static WebDriver getDriver() {
        return webDriver.get();
    }

    public static void quitDriver() {
        if (getDriver() != null) {
            getDriver().quit();
            webDriver.remove();
        }
    }
}

