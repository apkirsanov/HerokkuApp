import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class DynamicControlsTest {

    @Test
    public void checkDynamicControls() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notification");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/dynamic_controls");
        SoftAssert softAssert = new SoftAssert();

        driver.findElement(By.xpath("//*[text()='Remove']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#message")));
        String message = driver.findElement(By.cssSelector("#message")).getText();
        softAssert.assertEquals(message, "It's gone!", "Текст не совпадает");
        boolean isCheckboxPresent = !driver.findElements(By.cssSelector("#checkbox input[type='checkbox']")).isEmpty();
        softAssert.assertFalse(isCheckboxPresent, "Чекбокс все еще виден");
        WebElement input = driver.findElement(By.cssSelector("#input-example input"));
        softAssert.assertFalse(input.isEnabled(), "Поле ввода должно быть disabled");
        driver.findElement(By.xpath("//button[text()='Enable']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#message")));
        String enableMessage = driver.findElement(By.cssSelector("#message")).getText();
        softAssert.assertEquals(enableMessage, "It's enabled!", "Текст не совпадает");
        WebElement enabledInput = driver.findElement(By.cssSelector("#input-example input"));
        softAssert.assertTrue(enabledInput.isEnabled(), "Поле ввода должно стать enabled");
        driver.quit();
        softAssert.assertAll();
    }
}
