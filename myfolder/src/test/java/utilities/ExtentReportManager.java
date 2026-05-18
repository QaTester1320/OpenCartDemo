package utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testBase.BaseClass;

public class ExtentReportManager implements ITestListener {

    public ExtentSparkReporter sparkReporter;
    public ExtentReports extent;
    public ExtentTest test;

    String repName;

    public void onStart(ITestContext testContext) {

        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());

        repName = "Test-Report-" + timeStamp + ".html";

        sparkReporter = new ExtentSparkReporter(".\\reports\\" + repName);

        sparkReporter.config().setDocumentTitle("OpenCart Automation Report");
        sparkReporter.config().setReportName("OpenCart Functional Testing");
        sparkReporter.config().setTheme(Theme.STANDARD);
        sparkReporter.config().setTimelineEnabled(true);

        extent = new ExtentReports();

        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Application", "OpenCart");
		extent.setSystemInfo("Module", "Admin");
		extent.setSystemInfo("Sub Module", "Customers");
		extent.setSystemInfo("User Name", System.getProperty("user.name"));
        extent.setSystemInfo("Environment", "QA");

        String os = testContext.getCurrentXmlTest().getParameter("os");
        extent.setSystemInfo("Operating System", os);

        String browser = testContext.getCurrentXmlTest().getParameter("browser");
        extent.setSystemInfo("Browser", browser);

        List<String> includedGroups = testContext.getCurrentXmlTest().getIncludedGroups();

        if (!includedGroups.isEmpty()) {
            extent.setSystemInfo("Groups", includedGroups.toString());
        }
    }

    public void onTestSuccess(ITestResult result) {

        Object[] data = result.getParameters();

        String testName = result.getMethod().getMethodName();

        // For DDT testcases
        if (data.length > 0) {

        	for(int i=0; i<data.length; i++)
            {
                test.info("Parameter " + (i+1) + " : " + data[i]);
              }
 
        }
        test = extent.createTest(testName);

        test.assignCategory(result.getMethod().getGroups());

        test.assignAuthor("QA Rootways");

        test.log(Status.PASS, "Test case passed successfully");

    }

    public void onTestFailure(ITestResult result) {

        Object[] data = result.getParameters();

        String testName = result.getMethod().getMethodName();

        if (data.length > 0) {

        	if(data.length > 0)
        	{for(int i=0; i<data.length; i++)
            {
                test.info("Parameter " + (i+1) + " : " + data[i]);
            }
        	}
        }

        test = extent.createTest(testName);

        test.assignCategory(result.getMethod().getGroups());

        test.assignAuthor("QA Rootways");

        test.log(Status.FAIL, "Test case failed");

        test.log(Status.INFO, result.getThrowable());

        try {

            String imgPath = BaseClass.captureScreen(result.getName());

            test.addScreenCaptureFromPath(imgPath);

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());

        test.assignCategory(result.getMethod().getGroups());
 
        test.assignAuthor("QA Rootways");

        test.log(Status.SKIP, "Test case skipped");

        test.log(Status.INFO, result.getThrowable());

    }

    public void onFinish(ITestContext testContext) {

        extent.flush();

        String pathOfExtentReport = System.getProperty("user.dir")
                + "\\reports\\"
                + repName;

        File extentReport = new File(pathOfExtentReport);

        try {

            Desktop.getDesktop().browse(extentReport.toURI());

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
    
    /*  try {
	  URL url = new  URL("file:///"+System.getProperty("user.dir")+"\\reports\\"+repName);

// Create the email message 
ImageHtmlEmail email = new ImageHtmlEmail();
email.setDataSourceResolver(new DataSourceUrlResolver(url));
email.setHostName("smtp.googlemail.com"); 
email.setSmtpPort(465);
email.setAuthenticator(new DefaultAuthenticator("qarootways@gmail.com","password")); 
email.setSSLOnConnect(true);
email.setFrom("qarootways@gmail.com"); //Sender
email.setSubject("Test Results");
email.setMsg("Please find Attached Report....");
email.addTo("qa@rootways.com"); //Receiver 
email.attach(url, "extent report", "please check report..."); 
email.send(); // send the email 
}
catch(Exception e) 
{ 
	  e.printStackTrace(); 
	  }
*/
}