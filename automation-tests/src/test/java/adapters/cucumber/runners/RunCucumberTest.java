package adapters.cucumber.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
/*
 * run allure report: allure generate allure-results --clean -o allure-report
 */

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"adapters.cucumber.step_definitions", "adapters.cucumber.hooks"},
        plugin = {"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},
        tags = "@login and not @failed and not @link"
//        tags = "@login and @happy and not @link"
        )
public class RunCucumberTest extends AbstractTestNGCucumberTests {
    @BeforeClass(alwaysRun = true)
    public void wireDefaults() {
        // Các System properties mà BaseTest/Hooks đang đọc
        System.setProperty("device",
                System.getProperty("device", "Pixel_6_Pro"));//Pixel_6_Pro
        System.setProperty("device.config",
                System.getProperty("device.config", "src/test/resources/configs/deviceConfig.json"));
        System.setProperty("appium.host",
                System.getProperty("appium.host", "127.0.0.1"));
        System.setProperty("appium.port",
                System.getProperty("appium.port", "4723"));
        // Thư mục Allure (nếu sau này bật Allure plugin)
        System.setProperty("allure.results.directory",
                System.getProperty("allure.results.directory", "target/allure-results"));
    }

    @Override
    @DataProvider(parallel = false) // đổi false nếu chưa muốn chạy song song
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
