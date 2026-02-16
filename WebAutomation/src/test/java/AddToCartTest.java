import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class AddToCartTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeMethod
    public void setup() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        // Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // انتظري حتى تظهر الصفحة الرئيسية للمنتجات
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("inventory_list")));
    }

    @Test
    public void addTwoProductsAndCheckCart() {

        // المنتج الأول
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-bike-light"))).click();

        // المنتج الثاني
        wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-cart-sauce-labs-backpack"))).click();

        // افتحي Cart
        driver.findElement(By.className("shopping_cart_link")).click();

        // انتظري ظهور المنتجات في Cart
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("cart_contents_container")));

        // Optional: Assert وجود المنتجات
        boolean bikeLightAdded = driver.findElement(By.id("remove-sauce-labs-bike-light")).isDisplayed();
        boolean backpackAdded = driver.findElement(By.id("remove-sauce-labs-backpack")).isDisplayed();

        System.out.println("Bike Light added? " + bikeLightAdded);
        System.out.println("Backpack added? " + backpackAdded);
    }

  //  @AfterMethod
//public void tearDown(){
      //  driver.quit();
    }
