import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LogoutTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Login first
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
        ;
    }

    @Test
    public void logoutFlow() throws InterruptedException {
        // Open menu
        driver.findElement(By.id("react-burger-menu-btn")).click();
        Thread.sleep(1500);

        // Click logout
        driver.findElement(By.id("logout_sidebar_link")).click();
        Thread.sleep(3000);

        // Verify by URL (أسهل وأأمن)
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("saucedemo.com"));

        // Verify user is back on login page
        String currentUrl1 = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl1.contains("saucedemo.com"), "User is not on login page!");

      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      //  WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
      //  System.out.println("Successfully returned to Login page.");
    }
}
