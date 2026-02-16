import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;



public class NegativeTests {

    WebDriver driver;


    @BeforeMethod
    public void setup() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
        Thread.sleep(6000);
    }

    @AfterMethod
    public void teardown(){
    driver.quit();
    }


    @Test(priority = 1)
    public void invalidLoginTest(){
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        driver.findElement(By.id("login-button")).click();

        String errorMsg1 = driver.findElement(By.cssSelector(".error-message-container")).getText();
        if(errorMsg1.equals("Epic sadface: Username and password do not match any user.")) {
            System.out.println("Test 1 Passed ✅");
        } else {
            System.out.println("Test 1 Failed ❌");
        }

        driver.findElement(By.id("user-name")).clear();
        driver.findElement(By.id("password")).clear();
    }

    @Test(priority = 2)
    public void lockedOutUserTest(){
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        String errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assert errorMessage.equals("Epic sadface: Sorry, this user has been locked out.") : "Locked-Out User Test Failed";
        System.out.println("Locked-Out User Test Passed");
    }

    @Test(priority = 3)
    public void checkoutMissingInfoTest() {
        // Login first
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Add product to cart
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.className("shopping_cart_link")).click();

        // Checkout
        driver.findElement(By.id("checkout")).click();

        // Leave First Name empty
        driver.findElement(By.id("last-name")).sendKeys("Ali");
        driver.findElement(By.id("postal-code")).sendKeys("14345");
        driver.findElement(By.id("continue")).click();

        String errorMessage = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        assert errorMessage.equals("Error: First Name is required") : "Checkout Missing Info Test Failed";
        System.out.println("Checkout Missing Info Test Passed");
    }

    @Test(priority = 4)
    public void removeItemFromCartTest() {
        // Login first
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Add product
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.className("shopping_cart_link")).click();

        // Remove product
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        List<WebElement> products = driver.findElements(By.className("inventory_item_name"));
        assert products.size() == 0 : "Remove Item From Cart Test Failed";
        System.out.println("Remove Item From Cart Test Passed");
    }
}




