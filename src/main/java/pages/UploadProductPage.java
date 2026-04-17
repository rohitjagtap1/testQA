package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class UploadProductPage {

    WebDriver driver;
    

    public UploadProductPage(WebDriver driver) {
        this.driver = driver;
    }

    private By uploadBtn = By.xpath("//span[text()='Upload Product']");
    private By businessLineDropdown = By.xpath("//button[@role='combobox']");
    
    private By fileInput = By.xpath("//input[@type='file']");
    private By uploadFileBtn = By.xpath("//button[text()='Upload File']");

    public void openUpload() {
        driver.findElement(uploadBtn).click();
    }

    public void selectBusinessLineByKeyboard() {
        WebElement dropdown = driver.findElement(businessLineDropdown);
        dropdown.click();

        Actions actions = new Actions(driver);
        actions.sendKeys(Keys.ARROW_DOWN)
               .sendKeys(Keys.ENTER)
               .perform();
    }
    
    public void uploadFile(String filePath) {
        driver.findElement(fileInput).sendKeys(filePath);
        driver.findElement(uploadFileBtn).click();
    }
}