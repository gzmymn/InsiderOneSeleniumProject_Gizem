package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.CareersPage;
import pages.HomePage;
import pages.QAJobsPage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InsiderAssessmentTest extends BaseTest {
    private static final Logger logger = LoggerFactory.getLogger(InsiderAssessmentTest.class);

    @Test
    public void testInsiderCareersQaJobs() {
        logger.info("Starting test: testInsiderCareersQaJobs");

        // 1. Visit https://insiderone.com/ and verify home page is opened
        HomePage homePage = new HomePage(driver);
        homePage.goTo();
        homePage.verifyPageLoaded();
        homePage.acceptCookiesIfPresent();

        // 2. Visit https://insiderone.com/careers/quality-assurance/, click “See all QA jobs”
        CareersPage careersPage = new CareersPage(driver);
        careersPage.goToQAUrl();
        careersPage.clickSeeAllQAJobs();

        // 3. Filter by Location: "Istanbul, Turkey", and Department: "Quality Assurance"
        // Wait for page to load jobs
        // Apply filters
        QAJobsPage qaJobsPage = new QAJobsPage(driver);
        qaJobsPage.verifyJobListVisible();
        qaJobsPage.filterByLocation("Istanbul, Turkiye");
        qaJobsPage.filterByDepartment("Quality Assurance");

        // 4. Verify job list is displayed and checks content
        // Checks: Position contains "QA", Department contains "Quality
        // Assurance", Location contains "Istanbul, Turkiye"
        qaJobsPage.verifyJobDetails("QA", "Quality Assurance", "Istanbul, Turkiye");

        // 5. Click “View Role” and verify redirection to Lever Application Form
        qaJobsPage.clickViewRoleAndVerifyRedirect(0);

        logger.info("Test finished successfully.");
    }
}
