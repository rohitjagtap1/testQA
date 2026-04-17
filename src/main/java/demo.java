
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class loginpage {
	
 

	public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new FirefoxDriver();
        driver.get("https://nextgenqa.garudavigil.com/login");
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        
        
        
        driver.findElement(By.id("email"))
        .sendKeys("pavan.kulkarni+11@infoteksoftware.com");

        driver.findElement(By.id("password"))
              .sendKeys("admin");

        // Click login button (adjust locator if needed)
        driver.findElement(By.xpath("//button[text()='Login to GarudaVigil™']")).click();

        String expectedURL = "https://nextgenqa.garudavigil.com/dashboard";

        // Explicit wait for URL
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlToBe(expectedURL));

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl.equals(expectedURL)) {
            System.out.println("Login Successfully Done!");
        } else {
            System.out.println("Login Fail");
        }

        
        driver.findElement(By.xpath("//span[text()='Product Master']")).click();
        driver.findElement(By.xpath("//a[.//span[text()='Products']]")).click();
        
        
        WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait1.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
            By.xpath("//th[@data-slot='table-head']")
        ));

        List<WebElement> headers = driver.findElements(By.xpath("//th[@data-slot='table-head']"));
        for (WebElement h : headers) {
            System.out.println(h.getText());
        }
         
        Thread.sleep(3000);
        driver.findElement(By.xpath("//span[text()='Upload Product']")).click();
        
        
     // 1️⃣ Click dropdown to open
        WebElement dropdown = driver.findElement(By.xpath("//button[@role='combobox']"));
        dropdown.click();

        
        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ARROW_DOWN).pause(300)
        .sendKeys(Keys.ENTER)
        .perform();
         
        
        
        driver.findElement(By.xpath("//button[text()='Select File']")).sendKeys("file path it possible to share ");
        driver.findElement(By.xpath("//button[text()='Upload File']")).click();

        
}
}

