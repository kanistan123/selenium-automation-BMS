package utils;

import java.awt.Desktop;
import java.io.File;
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

import baseclass.BaseTest;

public class report implements ITestListener{
	
	public ExtentSparkReporter sparkreport;
	public ExtentReports extent;
	public ExtentTest test;
	
	String timestamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	
	String repname="/report"+timestamp+".html";
	
			
	public void onTestStart(ITestContext context){
		sparkreport=new ExtentSparkReporter("./testreport"+repname);
		sparkreport.config().setDocumentTitle("Automation_BMS_Report");
		sparkreport.config().setReportName("Automation_Test_Report");
		sparkreport.config().setTheme(Theme.STANDARD);
		
		
		extent=new ExtentReports();
		extent.attachReporter(sparkreport);
		
		extent.setSystemInfo("computer name", "localhost");
        extent.setSystemInfo("Environment", "QA");
        extent.setSystemInfo("Application-name", "HMS");
        extent.setSystemInfo("Module", "Admin");
        extent.setSystemInfo("User Name", System.getProperty("user.name"));

        //String os = context.getCurrentXmlTest().getParameter("OS");
        extent.setSystemInfo("OS", context.getCurrentXmlTest().getParameter("OS"));
        
        String brower = context.getCurrentXmlTest().getParameter("brower");
        extent.setSystemInfo("Browser name", brower);
        
        List<String> includedgroups=context.getCurrentXmlTest().getIncludedGroups();
        if(!includedgroups.isEmpty()) {
            extent.setSystemInfo("groups", includedgroups.toString());        
        }

    }

    public void onTestSuccess(ITestResult result) {
        test=extent.createTest(result.getTestClass().getName());
        test.assignCategory(result.getMethod().getGroups());//display the groups in the report
        test.log(Status.PASS, "testcase passed is:" + result.getName());
    }

    public void onTestFailure(ITestResult result) {
        test=extent.createTest(result.getName());
        test.assignCategory(result.getMethod().getGroups());
        test.log(Status.FAIL, "testcase failed is:" + result.getName());
        test.log(Status.INFO,result.getThrowable().getMessage());
        try {
            String imgpath=new BaseTest().capturescreen(result.getName());
            test.addScreenCaptureFromPath(imgpath);
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void onTestSkipped(ITestResult result) {
        extent.createTest(result.getName());
        test.log(Status.SKIP, "testcase skipped is:" + result.getName());
        test.log(Status.INFO,result.getThrowable().getMessage());
    }

    public void onFinish(ITestContext context) {
        extent.flush();
        
        String pathoftheextentreport=System.getProperty("user.dir")+"/report"+ repname;
        File extentreport=new File(pathoftheextentreport);
        
        try {
            Desktop.getDesktop().browse(extentreport.toURI());
        }
        catch(Exception e) {
            e.printStackTrace();
        }
        
        
        
    }


		
	}
	


