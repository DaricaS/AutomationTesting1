package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;
        import java.util.List;
import org.openqa.selenium.WebElement;

public class CartTests {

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
    public void testAddSingleItem() {

// Add 1 product
        driver.findElements(By.cssSelector(".btn_inventory")).get(0).click();

// Verify cart badge = 1
        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, "1");
    }

    @Test
    public void testAddMultipleItems() {

        List<WebElement> items = driver.findElements(By.cssSelector(".btn_inventory"));

// Add 3 products
        items.get(0).click();
        items.get(1).click();
        items.get(2).click();

// Verify cart badge = 3
        String badge = driver.findElement(By.className("shopping_cart_badge")).getText();
        Assert.assertEquals(badge, "3");
    }

    @Test
    public void testRemoveFromCart() {

// Add product
        driver.findElements(By.cssSelector(".btn_inventory")).get(0).click();

// Remove product
        driver.findElement(By.cssSelector(".btn_secondary")).click();

// Verify cart badge does not exist
        List<WebElement> badge = driver.findElements(By.className("shopping_cart_badge"));
        Assert.assertTrue(badge.isEmpty());
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}



