package insiderTest.tests;

import insider.pages.CareersPage;
import insider.pages.QAJobsPage;
import insiderTest.base.BaseTest;
import insider.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UiTests extends BaseTest {

    @Test
    public void testOneCheckHomePage() throws InterruptedException {
        // 1. Visit Home Page
        driver.get("https://useinsider.com/");
        HomePage homePage = new HomePage(driver);
        Assert.assertEquals(driver.getTitle(),"Insider One | #1 Platform for AI-Powered Customer Engagement");
    }
    @Test
    public void testTwoSelectCompanyCareersAndBlocks() throws InterruptedException{
        // 2. Select Company -> Careers and check blocks
        driver.get("https://useinsider.com/");
        Thread.sleep(4000);
        HomePage homePage = new HomePage(driver);
        homePage.goToCareersPage();
        CareersPage careersPage = new CareersPage(driver);
        Assert.assertTrue(careersPage.areBlocksDisplayed(), "Career page blocks are missing");
    }
    @Test
    public void testThreeCheckJobsList() throws InterruptedException {
        // 3. Go to QA Careers and Filter Istanbul, Turkey
        driver.get("https://useinsider.com/careers/quality-assurance/");
        Thread.sleep(5000);
        QAJobsPage qaPage = new QAJobsPage(driver);
        qaPage.clickSeeAllQaJobs();
        qaPage.filterJobs();
        Assert.assertTrue(qaPage.checkJobListPresence(), "Job list is empty");
    }
    @Test
    public void testFourCheckFieldsToContainCorrectData() throws InterruptedException {
        // 4. Validate Job Details
        driver.get("https://useinsider.com/careers/quality-assurance/");
        QAJobsPage qaPage = new QAJobsPage(driver);
        qaPage.clickSeeAllQaJobs();
        qaPage.filterJobs();
        Thread.sleep(4000);
        Assert.assertTrue(qaPage.validateJobDetails(), "Job details do not match criteria");
    }
    @Test
    public void testFiveCheckRedirectLever() throws InterruptedException{
        driver.get("https://useinsider.com/careers/quality-assurance/");
        QAJobsPage qaPage = new QAJobsPage(driver);
        qaPage.clickSeeAllQaJobs();
        qaPage.filterJobs();
        Thread.sleep(4000);
        qaPage.clickViewRoleAndSwitch();
        Thread.sleep(3000);
        Assert.assertTrue(driver.getCurrentUrl().contains("lever.co"), "Not redirected to Lever application form");
    }
}
