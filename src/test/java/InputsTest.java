import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

public class InputsTest {
    @Test
    public void inputsTest() {
        SoftAssert softAssert = new SoftAssert();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/inputs");
        WebElement input = driver.findElement(By.tagName("input"));
        input.sendKeys("qwe");
        softAssert.assertEquals(input.getAttribute("value"), "");
        input.clear();
        input.sendKeys("!@#$%^&*()_+}{>?<<");
        softAssert.assertEquals(input.getAttribute("value"), "");
        input.clear();
        input.sendKeys("5");
        softAssert.assertEquals(input.getAttribute("value"), "5");
        input.sendKeys(Keys.ARROW_DOWN);
        softAssert.assertEquals(input.getAttribute("value"), "4");
        input.sendKeys(Keys.ARROW_UP, Keys.ARROW_UP, Keys.ARROW_UP, Keys.ARROW_UP);
        softAssert.assertEquals(input.getAttribute("value"), "8");
        driver.quit();
        softAssert.assertAll();
    }
}
