package infrastructure.config;

import io.qameta.allure.Attachment;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestConfig implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        Object testClass = result.getInstance();
        attachTextLog("Test FAILED: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        attachTextLog("Test PASSED: " + result.getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        attachTextLog("Starting test: " + result.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        attachTextLog("Finished test suite: " + context.getName());
    }
    @Attachment(value = "Log message", type = "text/plain")
    private String attachTextLog(String message) {
        return message;
    }
}
