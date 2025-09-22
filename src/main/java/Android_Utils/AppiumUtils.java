package Android_Utils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import com.fasterxml.jackson.core.type.TypeReference;

public abstract class AppiumUtils {

	public AppiumDriverLocalService service;
	
	public Double getFormattedAmountString(String amount) {
		Double price= Double.parseDouble(amount.substring(1));
		return price;
	}
	
	public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
	    // Read JSON file content into String
	    String jsonContent = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);

	    // Create ObjectMapper instance
	    ObjectMapper mapper = new ObjectMapper();

	    // Convert JSON string into List<HashMap<String, String>>
	    List<HashMap<String, String>> data = mapper.readValue(
	            jsonContent,
	            new TypeReference<List<HashMap<String, String>>>() {}
	    );
	    return data;
	}
	
	public Double getFormattedAmount(String amount)
	{
		Double price = Double.parseDouble(amount.substring(1));
		return price;	
	}
	
	public AppiumDriverLocalService startAppiumServer(String ipAddress,int port)
	{
		 service = new AppiumServiceBuilder().withAppiumJS(new File("//usr//local//lib//node_modules//appium//build//lib//main.js"))
					.withIPAddress(ipAddress).usingPort(port).build();
				service.start();
				return service;
	}
	
	public void waitForElementToAppear(WebElement ele, AppiumDriver driver)
	{
		WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(5));
		wait.until(ExpectedConditions.attributeContains((ele),"text" , "Cart"));
	}
	
	public String getScreenshotPath(String testCaseName, AppiumDriver driver) throws IOException {
	    File source = driver.getScreenshotAs(OutputType.FILE);

	    // __define-ocg__: Ensure screenshot directory exists and path is correctly formed
	    String reportsPath = System.getProperty("user.dir") + "/reports";
	    File reportsDir = new File(reportsPath);
	    if (!reportsDir.exists()) {
	        reportsDir.mkdirs();
	    }

	    String destinationFile = reportsPath + "/" + testCaseName + ".png";
	    FileUtils.copyFile(source, new File(destinationFile));
	    return destinationFile;
	}

}