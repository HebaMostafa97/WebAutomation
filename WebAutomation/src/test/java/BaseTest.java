import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.sdk.trace.data.ExceptionEventData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.openqa.selenium.support. ui.ExpectedCondition;


import java.time.Duration;

public class BaseTest{

    WebDriver driver;

    // 1️⃣ فتح الموقع
    @BeforeTest
    public void openBrowser() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    // 2️⃣ اختبار تسجيل الدخول
    @Test
    public void verifyUserCanLoginSuccessfully() {


        // إدخال Username
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("inventory"));

        String actualTitle =
                driver.findElement(By.className("title")).getText();

        Assert.assertEquals(actualTitle, "Products");

    }
}



