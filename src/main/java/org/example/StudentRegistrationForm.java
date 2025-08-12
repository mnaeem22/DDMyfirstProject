import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class StudentRegistrationForm {

    public WebDriver driver;
    public String baseURL = "https://demoqa.com/automation-practice-form/";

    @BeforeTest
    public void setup() {
        driver = new ChromeDriver();
        driver.get(baseURL);
        driver.manage().window().maximize();

         }
         @Test (description="Register student",priority = 1)
         public void registerStudent() {

             WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
             // First Name
             driver.findElement(By.id("firstName")).sendKeys("John");

             // Last Name
             driver.findElement(By.id("lastName")).sendKeys("Doe");

             // Email
             driver.findElement(By.id("userEmail")).sendKeys("john.doe@example.com");

             // Gender
             driver.findElement(By.xpath("//label[text()='Male']")).click();

             // Mobile
             driver.findElement(By.id("userNumber")).sendKeys("9876543210");

             // Date of Birth
             driver.findElement(By.id("dateOfBirthInput")).click();
             new Select(driver.findElement(By.className("react-datepicker__month-select"))).selectByVisibleText("May");
             new Select(driver.findElement(By.className("react-datepicker__year-select"))).selectByVisibleText("1995");
             driver.findElement(By.xpath("//div[@class='react-datepicker__day react-datepicker__day--015']")).click();

             // Subjects
             WebElement subjectInput = driver.findElement(By.id("subjectsInput"));
             subjectInput.sendKeys("Maths");
             subjectInput.sendKeys("\n");

             // Hobbies
             WebElement reading = driver.findElement(By.xpath("//label[text()='Reading']"));
             ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", reading);
             reading.click();
             driver.findElement(By.xpath("//label[text()='Music']")).click();

             // Upload Picture
             driver.findElement(By.id("uploadPicture")).sendKeys("C:\\path\\to\\file.png");

             // Current Address
             driver.findElement(By.id("currentAddress")).sendKeys("123 Test Street, Test City");

             // State
             WebElement stateDropdown = driver.findElement(By.id("state"));
             Actions actions = new Actions(driver);
             actions.moveToElement(stateDropdown).click().perform();
             driver.findElement(By.xpath("//div[contains(text(),'NCR')]")).click();

             // City
             WebElement cityDropdown = driver.findElement(By.id("city"));
             actions.moveToElement(cityDropdown).click().perform();
             driver.findElement(By.xpath("//div[contains(text(),'Delhi')]")).click();

             // Submit
             driver.findElement(By.id("submit")).click();

             // Wait for confirmation modal
             wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("example-modal-sizes-title-lg")));

             System.out.println("Form submitted successfully!");
         }
        @AfterTest
                public void exit() {
                 // Close browser
                 driver.quit();

             }

    }

