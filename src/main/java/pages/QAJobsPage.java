package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.junit.jupiter.api.Assertions;

import java.time.Duration;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class QAJobsPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private static final Logger logger = LoggerFactory.getLogger(QAJobsPage.class);

    private By filterLocationSelect = By.id("filter-by-location");
    private By filterDepartmentSelect = By.id("filter-by-department");

    private By jobList = By.id("jobs-list");
    private By jobItem = By.cssSelector(".position-list-item");

    private By jobPositionTitle = By.cssSelector(".position-title");
    private By jobDepartment = By.cssSelector(".position-department");
    private By jobLocation = By.cssSelector(".position-location");
    private By viewRoleButton = By.cssSelector("a.btn-navy");

    public QAJobsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void filterByLocation(String location) {
        logger.info("Filtering by Location: {}", location);
        WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(filterLocationSelect));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", selectElement);

        wait.until(d -> {
            Select s = new Select(selectElement);
            return s.getOptions().size() > 1;
        });

        Select select = new Select(selectElement);
        select.selectByVisibleText(location);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
        }
    }

    public void filterByDepartment(String department) {
        logger.info("Filtering by Department: {}", department);
        WebElement selectElement = wait.until(ExpectedConditions.presenceOfElementLocated(filterDepartmentSelect));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", selectElement);

        wait.until(d -> {
            Select s = new Select(selectElement);
            return s.getOptions().size() > 1;
        });

        Select select = new Select(selectElement);
        select.selectByVisibleText(department);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
        }
    }

    public void verifyJobListVisible() {
        logger.info("Verifying job list is visible...");
        wait.until(ExpectedConditions.visibilityOfElementLocated(jobList));
    }

    public void verifyJobDetails(String expectedPosition, String expectedDepartment, String expectedLocation) {

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(jobItem, 0));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        List<WebElement> jobs = driver.findElements(jobItem);
        Assertions.assertFalse(jobs.isEmpty(), "No jobs found!");

        logger.info("Found {} jobs. Verifying details...", jobs.size());

        for (WebElement job : jobs) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", job);

            String position = job.findElement(jobPositionTitle).getAttribute("textContent").trim();
            String department = job.findElement(jobDepartment).getAttribute("textContent").trim();
            String location = job.findElement(jobLocation).getAttribute("textContent").trim();

            logger.info("Checking Job -> Position: '{}' | Department: '{}' | Location: '{}'", position, department,
                    location);

            boolean isPositionValid = position.contains(expectedPosition)
                    || position.contains("QA")
                    || position.contains("Quality Assurance");

            Assertions.assertTrue(isPositionValid,
                    "Position mismatch: Job title '" + position + "' does not contain 'QA' or 'Quality Assurance'");

            Assertions.assertTrue(department.contains(expectedDepartment),
                    "Department mismatch: expected '" + expectedDepartment + "' but found '" + department + "'");
            Assertions.assertTrue(location.contains(expectedLocation),
                    "Location mismatch: expected '" + expectedLocation + "' but found '" + location + "'");
        }
    }

    public void clickViewRoleAndVerifyRedirect(int index) {
        logger.info("Clicking 'View Role' on job index {} and verifying redirection...", index);
        List<WebElement> buttons = driver.findElements(viewRoleButton);
        if (buttons.size() > index) {
            WebElement button = buttons.get(index);

            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", button);

            String originalWindow = driver.getWindowHandle();

            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);

            wait.until(ExpectedConditions.numberOfWindowsToBe(2));

            for (String windowHandle : driver.getWindowHandles()) {
                if (!originalWindow.contentEquals(windowHandle)) {
                    driver.switchTo().window(windowHandle);
                    logger.info("Switched to new window.");
                    break;
                }
            }

            wait.until(ExpectedConditions.urlContains("lever.co"));
            String currentUrl = driver.getCurrentUrl();
            logger.info("Current URL after redirect: {}", currentUrl);
            Assertions.assertTrue(currentUrl.contains("lever.co"), "URL does not contain lever.co");
        } else {
            logger.error("Could not find 'View Role' button at index {}", index);
        }
    }
}
