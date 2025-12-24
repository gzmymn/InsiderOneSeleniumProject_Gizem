package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.junit.jupiter.api.Assertions;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HomePage {
    private WebDriver driver;
    private static final Logger logger = LoggerFactory.getLogger(HomePage.class);

    // Locators
    private By userDetails = By.cssSelector(".user-details");
    private By acceptCookiesButton = By.id("wt-cli-accept-all-btn");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void goTo() {
        logger.info("Navigating to Insider Home Page...");
        driver.get("https://insiderone.com/");
    }

    public void verifyPageLoaded() {
        String title = driver.getTitle();
        logger.info("Verifying page title. Current title: '{}'", title);
        Assertions.assertTrue(title.contains("Insider"), "Page title does not contain 'Insider'");
    }

    public void acceptCookiesIfPresent() {
        try {
            if (driver.findElements(acceptCookiesButton).size() > 0) {
                driver.findElement(acceptCookiesButton).click();
                logger.info("Cookies accepted.");
            }
        } catch (Exception e) {
            logger.warn("Cookies button not found or already accepted.", e);
        }
    }
}
