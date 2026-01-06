package insider.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    private By companyMenu = By.xpath("//a[contains(text(),'Company')]");
    private By careersSubMenu = By.xpath("//a[contains(text(),'Careers')]");
    private By homePageLogo = By.cssSelector("nav .navbar-brand");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Check if Home Page is opened")
    public boolean isOpened() {
        return isElementDisplayed(homePageLogo);
    }

    @Step("Navigate to Careers Page via Menu")
    public void goToCareersPage() {
        click(QAJobsPage.diclineBtn); // Закриваємо кукі, якщо вони є
        click(companyMenu);
        click(careersSubMenu);
    }
}
