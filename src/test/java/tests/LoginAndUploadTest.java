package tests;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;

import base.BaseTest;
import pages.DashboardPage;
import pages.LoginPage;
import pages.UploadProductPage;
import utils.ScreenshotUtil;

public class LoginAndUploadTest extends BaseTest {

    @BeforeMethod
    public void launch() {
        setup();
        driver.get("https://nextgenqa.garudavigil.com/login");
    }

   
    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            { "pavan.kulkarni+11@infoteksoftware.com", "admin" },
            { "invaliduser@test.com", "wrongpass" }
        };
    }

  
    @Test(dataProvider = "loginData")
    public void loginAndUploadProduct(String username, String password)
            throws InterruptedException {

        test = extent.createTest("Login and Upload Product - " + username);

        driver.get("https://nextgenqa.garudavigil.com/login");
        test.pass("Opened login page",
            MediaEntityBuilder.createScreenCaptureFromPath(
                ScreenshotUtil.takeScreenshot(driver, "login_page_" + username)
            ).build());

        LoginPage login = new LoginPage(driver);
        login.login(username, password);
        Thread.sleep(2000);


        if (username.contains("invalid")) {
            test.pass("Invalid login tested for user: " + username,
                MediaEntityBuilder.createScreenCaptureFromPath(
                    ScreenshotUtil.takeScreenshot(driver, "invalid_login_" + username)
                ).build());
            return;
        }

        test.pass("Entered credentials and clicked login",
            MediaEntityBuilder.createScreenCaptureFromPath(
                ScreenshotUtil.takeScreenshot(driver, "after_login_" + username)
            ).build());

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("dashboard"));
        Thread.sleep(2000);

        DashboardPage dashboard = new DashboardPage(driver);
        dashboard.goToProducts();
        Thread.sleep(2000);

        test.pass("Navigated to Products page",
            MediaEntityBuilder.createScreenCaptureFromPath(
                ScreenshotUtil.takeScreenshot(driver, "products_page_" + username)
            ).build());

        UploadProductPage upload = new UploadProductPage(driver);
        upload.openUpload();
        Thread.sleep(2000);

        test.pass("Opened Upload Product popup",
            MediaEntityBuilder.createScreenCaptureFromPath(
                ScreenshotUtil.takeScreenshot(driver, "upload_popup_" + username)
            ).build());

        upload.selectBusinessLineByKeyboard();
        Thread.sleep(2000);

        test.pass("Selected Business Line",
            MediaEntityBuilder.createScreenCaptureFromPath(
                ScreenshotUtil.takeScreenshot(driver, "business_line_" + username)
            ).build());

        upload.uploadFile(
            "C:\\Users\\user\\eclipse-workspace\\GarudaNextVigil\\target\\product_template_new.csv"
        );
        Thread.sleep(2000);

        test.pass("File uploaded successfully",
            MediaEntityBuilder.createScreenCaptureFromPath(
                ScreenshotUtil.takeScreenshot(driver, "file_uploaded_" + username)
            ).build());
    }

    @AfterMethod
    public void close() {
        tearDown();
    }
}
