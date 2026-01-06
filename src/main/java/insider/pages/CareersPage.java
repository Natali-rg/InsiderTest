package insider.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CareersPage extends BasePage {
    private By locationsBlock = By.id("career-find-our-calling");
    private By teamsBlock = By.id("career-find-your-calling");
    private By lifeAtInsiderBlock = By.xpath("//h2[text()='Life at Insider']");

    public CareersPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify that Location, Teams, and Life at Insider blocks are displayed")
    public boolean areBlocksDisplayed() {
        return isElementDisplayed(locationsBlock) &&
                isElementDisplayed(teamsBlock) &&
                isElementDisplayed(lifeAtInsiderBlock);
    }
}
