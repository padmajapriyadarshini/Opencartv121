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

public class ExtentReporterManager  implements ITestListener 
{
	
	public ExtentSparkReporter sparkReporter;	//ui of the report
	public ExtentReports extent;	//polulate common info on report
	public ExtentTest test;	//creating test case entries in the report and update status of the test method
	
	String repName;
	
	public void onStart(ITestContext testcontext) {
		
		/*SimpleDataFormat df=new SimpleDataFormat("yyyy.mm.dd.HH.mm.ss");
		Date dt=new Date();
		String currentdatetimestamp=df.format(dt);*/
		
		String timeStamp=new SimpleDateFormat("yyyy.mm.dd.HH.mm.ss").format(new Date());
		repName="Test-Report-" + timeStamp + ".html";
		sparkReporter=new ExtentSparkReporter(System.getProperty("user.dir")+ "/reports/myReport.html");	//specify the location of the report
		
		sparkReporter.config().setDocumentTitle("Opencart Automation Report");
		sparkReporter.config().setReportName("Opencart Functional Testing");
		sparkReporter.config().setTheme(Theme.DARK);
		
		
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		
		extent.setSystemInfo("Application", "Opencart");
		extent.setSystemInfo("module", "admin");
		extent.setSystemInfo("sub module", "customers");
		extent.setSystemInfo("user name", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");
		
		String os=testcontext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("operating system","os");
		
		String browser=testcontext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser","browser");
		
		List<String> includedGroups=testcontext.getCurrentXmlTest().getIncludedGroups();
		if(!includedGroups.isEmpty())
		{
			extent.setSystemInfo("Group",includedGroups.toString());
		}
	}
		
		public void onTestsuccess(ITestResult result) 
		{
			test=extent.createTest(result.getTestClass().getName());	//create a new in report
			test.assignCategory(result.getMethod().getGroups());
			test.log(Status.PASS, result.getName()+ "got successful executed"); 	//upadate status p/f/s
		}
		
		 public  void onTestFailure(ITestResult result) 
		 {
			 test=extent.createTest(result.getTestClass().getName());
			 test.assignCategory(result.getMethod().getGroups());
			 
			 test.log(Status.FAIL, result.getName()+"got failed");
			 test.log(Status.INFO,  result.getThrowable().getMessage());
			 
			 try
			 {
				 String imgpath=new BaseClass().captureScreen(result.getName());
				 test.addScreenCaptureFromPath(imgpath);
			 }catch(Exception e1)
			 {
				 e1.printStackTrace();
			 }
		 }
		
		 public void onTestSkipped(ITestResult result) 
		 {
			 test=extent.createTest(result.getTestClass().getName());
			 test.assignCategory(result.getMethod().getGroups());
			 test.log(Status.SKIP, "test case skiped" + result.getName());
			 test.log(Status.INFO,  result.getThrowable().getMessage());
		 }
		
		 public void onFinish(ITestContext context) 
		 {
			 
			 extent.flush();
			 
			 String pathOfExtentReport=System.getProperty("user.dir")+"\\reports\\"+repName;
			 File extentReport=new File(pathOfExtentReport);
			 
			 try
			 {
				 Desktop.getDesktop().browse(extentReport.toURI());
			 }catch(IOException e)
			 {
				 e.printStackTrace();
			 }
		 }
		
}
