package insider.pages;

import insider.utils.Constants;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class QAJobsPage extends BasePage {
    private By seeAllQaJobsBtn = By.xpath("//a[contains(text(),'See all QA jobs')]");
    private By filterLocation = By.id("filter-by-location");
    private By filterDepartment = By.id("select2-filter-by-department-container");
    private By jobList = By.className("position-list-item");
    private By viewRoleBtn = By.xpath(".//a[contains(text(),'View Role')]");
    public static By diclineBtn = By.id("wt-cli-reject-btn");

    private By istanbulOption = By.xpath("//option[contains(text(),'Istanbul, Turkiye')]");

    public QAJobsPage(WebDriver driver) {
        super(driver);
    }

    @Step("Click 'See all QA jobs' button")
    public void clickSeeAllQaJobs() {
        click(diclineBtn);
        click(seeAllQaJobsBtn);
    }

    @Step("Filter jobs by Location: Istanbul and Department: QA")
    public void filterJobs() throws InterruptedException {
        Thread.sleep(Constants.SLEEP_LONG);
        click(filterLocation);
        Thread.sleep(Constants.SLEEP_SHORT);
        click(istanbulOption);
        Thread.sleep(Constants.SLEEP_MEDIUM);
    }

    @Step("Check if Job List is present")
    public boolean checkJobListPresence() {
        return isElementDisplayed(jobList);
    }

    @Step("Validate that all jobs are for QA in Istanbul")
    public boolean validateJobDetails() {
        List<WebElement> jobs = driver.findElements(jobList);

        if (jobs.isEmpty()) {
            System.out.println("Job list is empty!");
            return false;
        }

        for (WebElement job : jobs) {
            String position = job.findElement(By.className("position-title")).getText();
            String dept = job.findElement(By.className("position-department")).getText();
            String loc = job.findElement(By.className("position-location")).getText();

            boolean isPositionValid = position.contains("Quality Assurance") || position.contains("QA");
            boolean isDeptValid = dept.contains("Quality Assurance") || dept.contains("QA");
            boolean isLocationValid = loc.contains("Istanbul, Turkiye");

            if (!isPositionValid || !isDeptValid || !isLocationValid) {
                return false;
            }
        }

        return true;
    }

    @Step("Click 'View Role' and switch to new tab")
    public void clickViewRoleAndSwitch() {
        List<WebElement> jobs = driver.findElements(jobList);
        if(!jobs.isEmpty()){
            WebElement firstJobBtn = jobs.get(0).findElement(viewRoleBtn);
            firstJobBtn.click();

            for(String winHandle : driver.getWindowHandles()){
                driver.switchTo().window(winHandle);
            }
        }
    }
}
