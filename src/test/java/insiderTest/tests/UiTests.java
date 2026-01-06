package insiderTest.tests;

import insider.pages.CareersPage;
import insider.pages.QAJobsPage;
import insider.utils.Constants;
import insiderTest.base.BaseTest;
import insider.pages.HomePage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Insider Website Tests")
@Feature("Careers and Job Application Flow")
public class UiTests extends BaseTest {

    @Test(description = "1. Check Insider home page is opened")
    @Description("Verify that the home page title is correct.")
    public void testOneCheckHomePage() {
        driver.get(Constants.URL_HOME);
        HomePage homePage = new HomePage(driver);
        Assert.assertEquals(driver.getTitle(),"Insider One | #1 Platform for AI-Powered Customer Engagement");
    }

    @Test(description = "2. Check Career page blocks")
    @Description("Navigate to Careers page and check Locations, Teams, and Life at Insider blocks.")
    public void testTwoSelectCompanyCareersAndBlocks() throws InterruptedException {
        driver.get(Constants.URL_HOME);
        Thread.sleep(Constants.SLEEP_MEDIUM); // Constant usage

        HomePage homePage = new HomePage(driver);
        homePage.goToCareersPage();

        CareersPage careersPage = new CareersPage(driver);
        Assert.assertTrue(careersPage.areBlocksDisplayed(), "Career page blocks are missing");
    }

    @Test(description = "3. Check Job List Presence with Filters")
    @Description("Filter jobs by Istanbul and Quality Assurance, verify list is not empty.")
    public void testThreeCheckJobsList() throws InterruptedException {
        driver.get(Constants.URL_QA_JOBS);
        Thread.sleep(Constants.SLEEP_EXTRA_LONG); // Constant usage
        QAJobsPage qaPage = new QAJobsPage(driver);
        qaPage.clickSeeAllQaJobs();
        qaPage.filterJobs();
        Assert.assertTrue(qaPage.checkJobListPresence(), "Job list is empty");
    }

    @Test(description = "4. Validate Job Details")
    @Description("Ensure all listed jobs match Position, Department, and Location criteria.")
    public void testFourCheckFieldsToContainCorrectData() throws InterruptedException {
        driver.get(Constants.URL_QA_JOBS);
        QAJobsPage qaPage = new QAJobsPage(driver);
        qaPage.clickSeeAllQaJobs();
        qaPage.filterJobs();
        Thread.sleep(Constants.SLEEP_MEDIUM); // Constant usage
        Assert.assertTrue(qaPage.validateJobDetails(), "Job details do not match criteria");
    }

    @Test(description = "5. Check Redirect to Lever")
    @Description("Click View Role and verify redirection to Lever application form.")
    public void testFiveCheckRedirectLever() throws InterruptedException {
        driver.get(Constants.URL_QA_JOBS);
        QAJobsPage qaPage = new QAJobsPage(driver);
        qaPage.clickSeeAllQaJobs();
        qaPage.filterJobs();
        Thread.sleep(Constants.SLEEP_MEDIUM); // Constant usage

        qaPage.clickViewRoleAndSwitch();
        Thread.sleep(Constants.SLEEP_MEDIUM); // Constant usage

        Assert.assertTrue(driver.getCurrentUrl().contains("lever.co"), "Not redirected to Lever application form");
    }
}