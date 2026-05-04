import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class FramesTest {

    @Test
    public void checkFrames() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notification");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15 ));
        driver.get("https://the-internet.herokuapp.com/iframe");

        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("iframe")));
        WebElement iframe = driver.findElement(By.tagName("iframe"));
        driver.switchTo().frame(iframe);
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("p"))).getText();
        Assert.assertEquals(text, "Your content goes here.", "Текст не совпадает");

        driver.switchTo().defaultContent();
        driver.quit();
    }
}
