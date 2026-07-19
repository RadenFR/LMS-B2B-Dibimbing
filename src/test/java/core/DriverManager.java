package core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverManager {

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static final ThreadLocal<String> browserName = new ThreadLocal<>();

    public static void initDriver(String browser) {

        browserName.set(browser);

        WebDriver webDriver = null;

        switch (browser.toLowerCase()) {

            case "chrome" -> {

                String githubActions = System.getenv("GITHUB_ACTIONS");
                boolean isCI = githubActions != null && githubActions.equals("true");

                System.out.println("=== Driver Initialization ===");
                System.out.println("Running in CI: " + isCI);

                if (!isCI) {
                    WebDriverManager.chromedriver().setup();
                } else {
                    String chromeDriverPath = System.getenv("CHROMEDRIVER_PATH");

                    if (chromeDriverPath != null && !chromeDriverPath.isEmpty()) {
                        System.setProperty("webdriver.chrome.driver", chromeDriverPath);
                    }
                }

                ChromeOptions options = new ChromeOptions();

                options.addArguments("--disable-blink-features=AutomationControlled");
                options.addArguments("--disable-web-resources");
                options.addArguments("--disable-extensions");
                options.addArguments("--disable-plugins");
                options.addArguments("--disable-component-extensions-with-background-pages");

                options.setExperimentalOption("useAutomationExtension", false);
                options.setExperimentalOption(
                        "excludeSwitches",
                        new String[]{"enable-automation"}
                );

                if (isCI) {

                    String chromeBin = System.getenv("CHROME_BIN");

                    if (chromeBin != null && !chromeBin.isEmpty()) {
                        options.setBinary(chromeBin);
                    }

                    options.addArguments("--headless=new");
                    options.addArguments("--window-size=1920,1080");
                    options.addArguments("--no-sandbox");
                    options.addArguments("--disable-dev-shm-usage");
                    options.addArguments("--disable-gpu");

                } else {

                    options.addArguments(
                            "--user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) " +
                                    "AppleWebKit/537.36 (KHTML, like Gecko) " +
                                    "Chrome/120.0.0.0 Safari/537.36"
                    );
                }

                webDriver = new ChromeDriver(options);
            }

            case "firefox" -> {

                WebDriverManager.firefoxdriver().setup();
                webDriver = new FirefoxDriver();

            }

            default -> throw new IllegalArgumentException("Browser tidak didukung: " + browser);
        }

        driver.set(webDriver);
    }

    public static WebDriver getDriver() {
        return driver.get();
    }

    public static String getBrowser() {
        return browserName.get();
    }

    public static void quitDriver() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
            browserName.remove();
        }

    }
}