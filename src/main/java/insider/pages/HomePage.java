package insider.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class HomePage extends BasePage {
    private By companyMenu = By.xpath("//a[contains(text(),'Company')]");
    private By careersSubMenu = By.xpath("//a[contains(text(),'Careers')]");
    private By homePageLogo = By.cssSelector("nav .navbar-brand");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isOpened() {
        return isElementDisplayed(homePageLogo);
    }

    public void goToCareersPage() {
        click(QAJobsPage.diclineBtn);
        click(companyMenu);
        click(careersSubMenu);
    }

}
