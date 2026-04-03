package utilities;


import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;

public class TestBase {

    protected WebDriver driver;

    @BeforeMethod(groups = {"smoke", "API", "UI"})
    public void setup() {
        driver = Driver.getDriver();
    }

    @AfterMethod(groups = {"smoke", "API", "UI"})
    public void teardown(ITestResult result) throws IOException {
        if (result.getStatus() == ITestResult.FAILURE) BrowserUtils.takeScreenshot(result.getName());
        driver.quit();
    }
}
