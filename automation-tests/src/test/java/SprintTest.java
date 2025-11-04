import infrastructure.driver.DriverManager;
import org.testng.annotations.Test;
import support.utils.LocalizationHelper;

public class SprintTest {
    @Test
    public void testLocalizationLoad() {
        LocalizationHelper.initialize(DriverManager.getDriver());
        System.out.println(LocalizationHelper.getText("getting_started_title"));
        System.out.println(LocalizationHelper.getText("continue_btn"));

    }
}
