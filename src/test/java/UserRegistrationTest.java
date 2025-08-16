import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Random;

public class UserRegistrationTest {
    WebDriver driver;

    @BeforeClass
    public void setup() {
        // Launch Chrome
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Open URL
        driver.get("https://demo.nopcommerce.com/");
    }

    @Test
    public void testSuccessfulRegistration() {
        // Navigate to Registration Page
        driver.findElement(By.linkText("Register")).click();

        // Select Gender
        driver.findElement(By.id("gender-male")).click();

        // First Name
        driver.findElement(By.id("FirstName")).sendKeys("John");

        // Last Name
        driver.findElement(By.id("LastName")).sendKeys("Doe");

        // Date of Birth (optional fields)
//        driver.findElement(By.name("DateOfBirthDay")).sendKeys("10");
//        driver.findElement(By.name("DateOfBirthMonth")).sendKeys("May");
//        driver.findElement(By.name("DateOfBirthYear")).sendKeys("1990");

        // Email (unique each time)
        String email = "john.doe" + new Random().nextInt(1000) + "@testmail.com";
        driver.findElement(By.id("Email")).sendKeys(email);

        // Password & Confirm Password
        driver.findElement(By.id("Password")).sendKeys("Test@1234");
        driver.findElement(By.id("ConfirmPassword")).sendKeys("Test@1234");

        // Newsletter (if enabled)
        WebElement newsletterCheckbox = driver.findElement(By.id("Newsletter"));
        if (!newsletterCheckbox.isSelected()) {
            newsletterCheckbox.click();
        }

        // Click Register Button
        driver.findElement(By.id("register-button")).click();

        // Validate Success Message
        WebElement successMessage = driver.findElement(By.className("result"));
        Assert.assertTrue(successMessage.getText().contains("Your registration completed"),
                "Registration failed!");

        // Optionally: Validate URL or account dashboard presence
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
