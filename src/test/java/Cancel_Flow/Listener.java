package Cancel_Flow;


import org.testng.ITestContext;

import org.testng.ITestListener;

import org.testng.ITestResult;

import org.testng.Reporter;

import utils.CommonUtils;
 
 
public class Listener implements ITestListener {
 
	@Override

	public void onTestStart(ITestResult result) {

		// TODO Auto-generated method stub

		Reporter.log(result.getName()+"Test start",true);

		CommonUtils.Reports("CancellFromUI//Cancel From UI"+result.getName()+".html", "Cancel From UI");

		CommonUtils.ModuleName = "Cancel From UI"+result.getName();

	}
 
	@Override

	public void onTestSuccess(ITestResult result) {

		Reporter.log(result.getName()+"Test success",true);

	}

	@Override

	public void onTestFailure(ITestResult result) {

		// TODO Auto-generated method stub

		Reporter.log(result.getName()+"test failure",true);

	}
 
	@Override

	public void onStart(ITestContext context) {

		// TODO Auto-generated method stub

		Reporter.log(context.getName(),true);

	}
 
}

 