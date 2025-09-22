package TestUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import com.google.common.collect.ImmutableMap;
import Android_PageObjects.FormPage;
import Android_Utils.AppiumUtils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class Android_BaseTest extends AppiumUtils {

    protected AndroidDriver driver;
    protected AppiumDriverLocalService service;
    protected Properties prop;

    @BeforeTest(alwaysRun = true)
    public void configureAppium() throws URISyntaxException, IOException {

        // Load properties
        prop = new Properties();
        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir") + "/src/test/resources/data.properties");
        prop.load(fis);

        String ipAddress = prop.getProperty("ipAddress").trim();
        String port = prop.getProperty("port").trim();

        // Start Appium server programmatically
        service = new AppiumServiceBuilder()
                .withIPAddress(ipAddress)
                .usingPort(Integer.parseInt(port))
                .build();
        service.start();

        // Set capabilities
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(prop.getProperty("androidDeviceName").trim());
        options.setApp(System.getProperty("user.dir") + "/src/test/resources/General-Store.apk");

		 driver = new AndroidDriver(service.getUrl(), options);
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		 FormPage	 formPage= new FormPage(driver);

        // Start driver
        driver = new AndroidDriver(service.getUrl(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterTest(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
        
        if (service != null) {
            service.stop();
        }
    }
}