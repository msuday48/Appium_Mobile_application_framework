package TestUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportNG {

		static ExtentReports extent;
		
		public static ExtentReports getReporterObject()
		{
			
		//	ExtentReports , ExtentSparkReporter
			String path =System.getProperty("user.dir")+"//reports//index.html";
			ExtentSparkReporter reporter = new ExtentSparkReporter(path);
			reporter.config().setReportName("Web Automation Results");
			reporter.config().setDocumentTitle("Test Results");
			
			 extent =new ExtentReports();
			  // Add system/environment info
			    extent.setSystemInfo("Tester", "Uday MS");
			    extent.setSystemInfo("Environment", "QA");
			    extent.setSystemInfo("Device", "Pixel 7 Pro");
			return extent;
			
		}	
	}
