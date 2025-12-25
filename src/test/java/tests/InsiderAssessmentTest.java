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

        HomePage homePage = new HomePage(driver);
        CareersPage careersPage = new CareersPage(driver);
        QAJobsPage qaJobsPage = new QAJobsPage(driver);

        homePage.goTo();
        homePage.verifyPageLoaded();
        homePage.acceptCookiesIfPresent();

        careersPage.goToQAUrl();
        careersPage.clickSeeAllQAJobs();

        qaJobsPage.verifyJobListVisible();
        qaJobsPage.filterByLocation("Istanbul, Turkiye");
        qaJobsPage.filterByDepartment("Quality Assurance");
        qaJobsPage.verifyJobDetails("QA", "Quality Assurance", "Istanbul, Turkiye");
        qaJobsPage.clickViewRoleAndVerifyRedirect(0);

        logger.info("Test finished successfully.");
    }
}
