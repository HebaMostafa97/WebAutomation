import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class AddToCartPrice {

    @Test
    public void verifyItemTotal() {

        // 1️⃣ فتح المتصفح
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // 2️⃣ WebDriverWait لمدة 20 ثانية
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // 3️⃣ فتح موقع Saucedemo
        driver.get("https://www.saucedemo.com/");

        // 4️⃣ تسجيل الدخول
        WebElement username = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.id("login-button"));

        username.sendKeys("standard_user");
        password.sendKeys("secret_sauce");
        loginBtn.click();

        // 5️⃣ إضافة أول منتجين للكارت
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("btn_inventory")));
        List<WebElement> addButtons = driver.findElements(By.className("btn_inventory"));
        addButtons.get(0).click();
        addButtons.get(1).click();

        // 6️⃣ فتح الكارت
        WebElement cartLink = driver.findElement(By.className("shopping_cart_link"));
        cartLink.click();

        // 7️⃣ الضغط على Checkout
        WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
        checkoutBtn.click();

        // 8️⃣ إدخال بيانات العميل
        WebElement firstNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));
        firstNameField.sendKeys("Test");
        driver.findElement(By.id("last-name")).sendKeys("User");
        driver.findElement(By.id("postal-code")).sendKeys("12345");
        driver.findElement(By.id("continue")).click();

        // 9️⃣ انتظار أسعار المنتجات بعد Checkout Step 2
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".cart_item .inventory_item_price")));
        List<WebElement> pricesElements = driver.findElements(By.cssSelector(".cart_item .inventory_item_price"));

        // 1️⃣0️⃣ تسجيل الأسعار وتحويلها إلى double
        double price1 = Double.parseDouble(pricesElements.get(0).getText().replace("$", ""));
        double price2 = Double.parseDouble(pricesElements.get(1).getText().replace("$", ""));

        System.out.println("سعر المنتج الأول: $" + price1);
        System.out.println("سعر المنتج الثاني: $" + price2);

        // 1️⃣1️⃣ حساب المجموع المتوقع
        double expectedTotal = price1 + price2;
        System.out.println("المجموع المتوقع: $" + expectedTotal);

        // 1️⃣2️⃣ قراءة Item total من الصفحة
        WebElement itemTotalLabel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("summary_subtotal_label")));
        double actualTotal = Double.parseDouble(itemTotalLabel.getText().replace("Item total: $", ""));
        System.out.println("المجموع الفعلي من الصفحة: $" + actualTotal);

        // 1️⃣3️⃣ التحقق من صحة المجموع
        Assert.assertEquals(actualTotal, expectedTotal, "Item total لا يساوي مجموع أسعار المنتجات!");

        // 1️⃣4️⃣ إغلاق المتصفح
       // driver.quit();
    }
}