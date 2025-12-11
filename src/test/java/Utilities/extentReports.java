package Utilities;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class extentReports implements ITestListener{
public ExtentSparkReporter report;
public ExtentReports extent;
public ExtentTest test;

public void onStart(ITestContext tr) {
	report = new ExtentSparkReporter("/Users/anuraagchalla/eclipse-workspace/Adactin/Reports/AdactinReports.html");
	report.config().setReportName("Adactin-login-searchHotel functionality");
	report.config().setDocumentTitle("Adactin Report");
	report.config().setTheme(Theme.DARK);
	
	extent = new ExtentReports();
	extent.attachReporter (report);
	extent.setSystemInfo("Username","Anuraag");
	extent.setSystemInfo ("OS","Mac");
	extent.setSystemInfo("Environment", "QA");
	extent. setSystemInfo("Browser", "Chrome");
	}

public void onTestSuccess (ITestResult tr) {
test = extent.createTest (tr.getName ());
test.log(Status.PASS, MarkupHelper.createLabel (tr.getName(), ExtentColor.GREEN));
	}

public void onTestFailed(ITestResult tr) {
test = extent.createTest (tr. getName ()) ;
test.log(Status. FAIL, MarkupHelper.createLabel (tr.getName(), ExtentColor.RED));
	}

public void onTestSkipped (ITestResult tr) {
test = extent.createTest (tr.getName ());
test.log(Status.SKIP, MarkupHelper.createLabel (tr.getName (), ExtentColor.BLUE));
	}

public void onFinish (ITestContext context) {
extent.flush () ;
	}
}







