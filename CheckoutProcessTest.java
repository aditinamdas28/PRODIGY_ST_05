package Testing.Swaglab_website_testing;

//import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutProcessTest {

    WebDriver driver;

    @BeforeMethod
    public void setup() {


        // Set edgedriver path
        System.setProperty("webdriver.edge.driver",
                "C:\\Users\\Anuj Namdas\\eclipse-Automation_testing\\Swaglab_website_testing\\Edgedriver\\msedgedriver.exe");

        // Launch edge Browser
    
        driver = new EdgeDriver();
     
        
        // Maximize browser
        driver.manage().window().maximize();

        // Implicit wait
       // driver.manage().timeouts()
          //    .implicitlyWait(Duration.ofSeconds(10));

        // Open website
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    public void checkoutTest() {

        // LOGIN

        driver.findElement(By.id("user-name"))
                .sendKeys("standard_user");

        driver.findElement(By.id("password"))
                .sendKeys("secret_sauce");

        driver.findElement(By.id("login-button"))
                .click();

        // VERIFY INVENTORY PAGE

        Assert.assertTrue(driver.getCurrentUrl()
                .contains("inventory"));

        System.out.println("Login Successful");

        // ADD ITEMS TO CART

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack"))
                .click();

        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light"))
                .click();

        System.out.println("Items Added to Cart");

        // OPEN CART PAGE

        driver.findElement(By.className("shopping_cart_link"))
                .click();

        // VERIFY CART PAGE

        Assert.assertTrue(driver.getCurrentUrl()
                .contains("cart"));

        System.out.println("Cart Page Verified");

        // CLICK CHECKOUT BUTTON

        driver.findElement(By.id("checkout"))
                .click();

        // VERIFY CHECKOUT PAGE

        Assert.assertTrue(driver.getCurrentUrl()
                .contains("checkout-step-one"));

        System.out.println("Checkout Step One Verified");

        // FORM VALIDATION CHECK

        driver.findElement(By.id("continue"))
                .click();

        WebElement errorMessage =
                driver.findElement(By.xpath("//h3[@data-test='error']"));

        Assert.assertTrue(errorMessage.getText()
                .contains("First Name is required"));

        System.out.println("Form Validation Verified");

        // FILL CHECKOUT FORM

        driver.findElement(By.id("first-name"))
                .sendKeys("Aditi");

        driver.findElement(By.id("last-name"))
                .sendKeys("Namdas");

        driver.findElement(By.id("postal-code"))
                .sendKeys("410203");

        driver.findElement(By.id("continue"))
                .click();

        // VERIFY OVERVIEW PAGE

        Assert.assertTrue(driver.getCurrentUrl()
                .contains("checkout-step-two"));

        System.out.println("Checkout Overview Verified");

        // COMPLETE PURCHASE

        driver.findElement(By.id("finish"))
                .click();

        // VERIFY SUCCESS MESSAGE

        WebElement successMessage =
                driver.findElement(By.className("complete-header"));

        Assert.assertEquals(successMessage.getText(),
                "Thank you for your order!");

        System.out.println("Purchase Completed Successfully");
    }

    @AfterMethod
    public void tearDown() {

        // Close browser
        driver.quit();
    }
}