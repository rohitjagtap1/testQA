 package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage {

    WebDriver driver;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    private By productMaster = By.xpath("//span[text()='Product Master']");
    private By products = By.xpath("//a[.//span[text()='Products']]");

    public void goToProducts() {
        driver.findElement(productMaster).click();
        driver.findElement(products).click();
    }
}
