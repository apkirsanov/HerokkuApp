import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.List;

public class DropdownTest {
    @Test
    public void dropdownTest() {
        SoftAssert softAssert = new SoftAssert();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--incognito");
        options.addArguments("--disable-notifications");
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://the-internet.herokuapp.com/dropdown");
        Select select = new Select (driver.findElement(By.id("dropdown")));
        List<WebElement> dropdownOptions = select.getOptions();
        softAssert.assertEquals(dropdownOptions.size(), 3);
        softAssert.assertEquals(dropdownOptions.get(0).getText(), "Please select an option");
        softAssert.assertEquals(dropdownOptions.get(1).getText(), "Option 1");
        softAssert.assertEquals(dropdownOptions.get(2).getText(), "Option 2");
        select.selectByValue("1");
        softAssert.assertTrue(dropdownOptions.get(1).isSelected());
        select.selectByValue("2");
        softAssert.assertTrue(dropdownOptions.get(2).isSelected());
        softAssert.assertAll();
        driver.quit();
    }
}
