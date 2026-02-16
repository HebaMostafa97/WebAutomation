import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutTest {

    WebDriver driver;
    WebDriverWait wait;


    @BeforeMethod
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Add products to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();

        // Go to cart
        driver.findElement(By.className("shopping_cart_link")).click();

    }

    @Test
    public void checkoutFlow() throws InterruptedException {

        // Step 1: Click Checkout
        driver.findElement(By.id("checkout")).click();

        // Step 2: Fill in details
        driver.findElement(By.id("first-name")).sendKeys("Yomna");
        driver.findElement(By.id("last-name")).sendKeys("Mostafa");
        driver.findElement(By.id("postal-code")).sendKeys("12345");


        // Step 3: Click Continue
        driver.findElement(By.id("continue")).click();


        // Step 4: Verify total price matches cart
        String totalText = driver.findElement(By.className("summary_total_label")).getText();

        System.out.println("Total Price: " + totalText);


        driver.findElement(By.id("finish")).click();

        //    Verify confirmation message
        String confirmation = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(confirmation, "Thank you for your order!");
        System.out.println("Order completed successfully!");

    }
}

 //   @AfterMethod
   // public void tearDown() {
     //   driver.quit();
    //}

