package insiderTest.base;

import io.qameta.allure.Attachment;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        // Отримуємо доступ до драйвера з поточного тестового класу
        Object currentClass = result.getInstance();
        WebDriver driver = ((BaseTest) currentClass).getDriver();

        if (driver != null) {
            System.out.println("Test Failed: " + result.getName());

            saveScreenshotToDisk(driver, result.getName());

            saveScreenshotToAllure(driver);
        }
    }

    // Метод для фізичного збереження файлу
    public void saveScreenshotToDisk(WebDriver driver, String testName) {
        // Створюємо унікальне ім'я файлу з датою
        String dateName = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String fileName = "screenshots/" + testName + "_" + dateName + ".png";

        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            // Копіюємо файл у папку screenshots
            FileUtils.copyFile(srcFile, new File(fileName));
            System.out.println("Screenshot saved: " + fileName);
        } catch (IOException e) {
            System.out.println("Failed to save screenshot to disk: " + e.getMessage());
        }
    }

    // Метод для Allure (анотація робить всю магію)
    @Attachment(value = "Page Screenshot", type = "image/png")
    public byte[] saveScreenshotToAllure(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
