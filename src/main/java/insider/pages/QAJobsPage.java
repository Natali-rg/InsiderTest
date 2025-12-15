package insider.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class QAJobsPage extends BasePage {
    private By seeAllQaJobsBtn = By.xpath("//a[contains(text(),'See all QA jobs')]");
    private By filterLocation = By.id("filter-by-location"); // Selector might vary
    private By filterDepartment = By.id("select2-filter-by-department-container"); // Selector might vary
    private By jobList = By.className("position-list-item");
    private By viewRoleBtn = By.xpath(".//a[contains(text(),'View Role')]");
    public static By diclineBtn = By.id("wt-cli-reject-btn");

    // Selectors for dropdown options usually need specific handling depending on implementation (Select2 vs standard)
    private By istanbulOption = By.xpath("//option[contains(@class,'job-location istanbulturkiye')]");

    public QAJobsPage(WebDriver driver) {
        super(driver);
    }

    public void clickSeeAllQaJobs() {
        click(diclineBtn);
        click(seeAllQaJobsBtn);
    }

    public void filterJobs() throws InterruptedException {
        // Implementation depends heavily on specific dropdown type on site
        // This is a generic logic example
        click(diclineBtn);
        click(filterLocation);
        click(istanbulOption);
        // Department is usually pre-selected if we come from QA page, but logic would be similar
        Thread.sleep(2000); // Bad practice usually, but necessary for JS lists to reload sometimes
    }

    public boolean checkJobListPresence() {
        return isElementDisplayed(jobList);
    }

    public boolean validateJobDetails() {
        List<WebElement> jobs = driver.findElements(jobList);
        for (WebElement job : jobs) {
            String position = job.findElement(By.className("position-title")).getText();
            String dept = job.findElement(By.className("position-department")).getText();
            String loc = job.findElement(By.className("position-location")).getText();

            if (!position.contains("Quality Assurance") && !position.contains("QA") ||
                    !dept.contains("Quality Assurance") ||
                    !loc.contains("Istanbul, Turkey")) {
                return false;
            }
        }
        return true;
    }

    public void clickViewRoleAndSwitch() {
        // Click first job's view role
        List<WebElement> jobs = driver.findElements(jobList);
        if(!jobs.isEmpty()){
            WebElement firstJobBtn = jobs.get(0).findElement(viewRoleBtn);
            firstJobBtn.click();

            // Switch Handle
            for(String winHandle : driver.getWindowHandles()){
                driver.switchTo().window(winHandle);
            }
        }
    }
}
