
package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;



    WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");

// Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @Test
    public void testCompleteCheckout() {

// Add product to cart
        driver.findElements(By.cssSelector(".btn_inventory")).get(0).click();

// Navigate to cart
        driver.findElement(By.className("shopping_cart_link")).click();

// Click checkout
        driver.findElement(By.id("checkout")).click();

// Fill form
        driver.findElement(By.id("first-name")).sendKeys("Test");
        driver.findElement(By.id("last-name")).sendKeys("User");
        driver.findElement(By.id("postal-code")).sendKeys("1000");

// Click continue
        driver.findElement(By.id("continue")).click();

// Verify overview page
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));

// Click finish
        driver.findElement(By.id("finish")).click();

// Verify success message
        String message = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(message, "Thank you for your order!");
    }

    @Test
    public void testCheckoutEmptyForm() {

// Add product
        driver.findElements(By.cssSelector(".btn_inventory")).get(0).click();

// Go to cart
        driver.findElement(By.className("shopping_cart_link")).click();

// Click checkout
        driver.findElement(By.id("checkout")).click();

// Leave form empty and click continue
        driver.findElement(By.id("continue")).click();

// Verify error message
        String error = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
        Assert.assertTrue(error.contains("Error"));
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }

public class CheckoutTests {
}
