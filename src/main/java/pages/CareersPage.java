package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CareersPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private static final Logger logger = LoggerFactory.getLogger(CareersPage.class);

    private By findYourDreamJobButton = By.xpath("//a[contains(text(),'Find your dream job')]");
    private By seeAllQaJobsButton = By.xpath("//a[contains(text(), 'See all QA jobs')]");

    public CareersPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToQAUrl() {
        logger.info("Navigating to QA Careers page...");
        driver.get("https://insiderone.com/careers/quality-assurance/");
    }

    public void clickSeeAllQAJobs() {
        try {
            List<WebElement> cookieButtons = driver.findElements(By.id("wt-cli-accept-all-btn"));
            if (!cookieButtons.isEmpty()) {
                cookieButtons.get(0).click();
                logger.info("Cookie banner accepted on Careers page.");
                // Wait for banner to disappear
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                }
            }
        } catch (Exception e) {
            logger.warn("Cookie banner not found or issue interacting: {}", e.getMessage());
        }

        logger.info("Clicking 'See all QA jobs' button...");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(seeAllQaJobsButton));
        button.click();
    }
}
