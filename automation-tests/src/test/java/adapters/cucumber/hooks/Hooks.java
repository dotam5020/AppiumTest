package adapters.cucumber.hooks;

import infrastructure.driver.DriverFactory;
import infrastructure.driver.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import io.qameta.allure.model.Status;
import org.openqa.selenium.OutputType;

import java.io.ByteArrayInputStream;

public class Hooks extends DriverFactory {
    @Before
    public void beforeScenario(Scenario scenario) throws Exception {
        String deviceName = System.getProperty("device", "Pixel_6_Pro");
        Allure.step("Start scenario: " + scenario.getName());
        Allure.step("Target device: " + deviceName);
        setup(null);
    }

    @After
    public void afterScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                attachFailureScreenShot();
                Allure.step("Scenario FAILED: " + scenario.getName(), Status.FAILED);
            } else {
                Allure.step("Scenario PASSED: " + scenario.getName(), Status.PASSED);
            }
        } catch (Exception ignore) {
            Allure.step("Error during teardown: " + ignore.getMessage());
        } finally {
            tearDown();
        }
    }

    /*
     * attach screenshot to allure & cucumber report when test failed
     */
    private void attachFailureScreenShot() {
        try {
            if (DriverManager.getDriver() != null) {
                byte[] screenshot = DriverManager.getDriver().getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Screenshot on Failure", "image/png", new ByteArrayInputStream(screenshot), ".png");
            }
        } catch (Exception e) {
            Allure.addAttachment("Screenshot capture failed: ", "text/plain", e.getMessage());
        }
    }
}
