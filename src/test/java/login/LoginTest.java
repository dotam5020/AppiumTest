package login;

import com.appium.drivers.DriverManager;
import common.BaseTest;
import io.appium.java_client.AppiumDriver;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    AppiumDriver driver = DriverManager.getDriver();

    @Test
    public void loginWithAccount() {
        System.out.println("driver test: "+ driver);
    }
}
