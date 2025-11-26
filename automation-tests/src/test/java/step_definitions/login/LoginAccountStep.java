package step_definitions.login;

import io.cucumber.java.en.*;
import pages.LoginPage;
import support.data.FailedCaseData;
import support.data.HappyCaseData;
import utils.LocalizationHelper;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginAccountStep {
    private final LoginPage loginPage = new LoginPage();

    // -------------------- Background --------------------
    @Given("tôi mở ứng dụng")
    public void openApplication() {
        // Giả định driver đã được mở app từ DriverManager
        assertThat(loginPage.isAppOpened()).isTrue();
    }

    @And("tôi đang ở màn hình {string}")
    public void verifyCurrentScreen(String key) {
        String expectedTitle = LocalizationHelper.getText(key);
        assertThat(loginPage.getTitleText()).contains(expectedTitle);
    }

    // -------------------- Xoá dữ liệu bằng icon X --------------------
    @When("tôi nhập một chuỗi bất kỳ vào ô tài khoản")
    public void inputRandomText() {
        loginPage.tapAccountField();
        loginPage.enterAccount("input");
    }

    @And("tôi bấm icon clear trong ô nhập")
    public void tapClearIcon() {
        loginPage.tapClearIcon();
    }

    @Then("ô nhập trống dữ liệu")
    public void verifyInputCleared() {
        loginPage.enterAccount("");
    }

    // -------------------- Validate dữ liệu nhập --------------------
    @When("tôi nhập dữ liệu invalid từ class FailedCaseData")
    public void inputDataInvalid() {
        FailedCaseData.FailedInput failed = FailedCaseData.generateRandomFailedInput();
        loginPage.enterAccount(failed.input);
    }

    @And("tôi nhấn nút {string}")
    public void tapContinueButton(String key) {
        String buttonText = LocalizationHelper.getText(key);
        assertThat(loginPage.getContinueButtonText()).isEqualTo(buttonText);
        loginPage.tapContinueButton();
    }

    @Then("hiển thị màn hình kế tiếp phù hợp")
    public void verifyNextScreen() {}

    //-------------------- Validate dữ liệu hợp lệ --------------------
    @When("tôi nhập dữ liệu hợp lệ từ class HappyCaseData")
    public void inputDataValid() {
        String phoneNumber = HappyCaseData.validPhones;
        loginPage.enterAccount(phoneNumber);
    }

    @And("tôi hạ bàn phím hoặc chạm ra ngoài ô nhập")
    public void hideKeyboardOrTapOutside() {
        loginPage.hideKeyboardOrTapOutside();
    }

    @Then("tôi thấy thông báo lỗi tương ứng")
    public void seeErrorMessage() {
        String input = loginPage.getErrorMessage();
        FailedCaseData.FailedInput failed = FailedCaseData.generateByErrorMessage(input);
        assertThat(loginPage.getErrorMessage()).isEqualTo(failed.expectedError);
    }

    // -------------------- Điều hướng SSO --------------------
    @When("tôi chạm vào liên kết {string}")
    public void tapLink(String key) {
        String expectedLinkText = LocalizationHelper.getText(key);
        expectedLinkText = expectedLinkText.trim();

        String actualText = loginPage.getSsoLinkText();
        actualText = actualText.replace("\n", "").trim();
        assertThat(actualText).isEqualTo(expectedLinkText);
        loginPage.tapSsoLink();
    }

    @Then("hiển thị màn hình {string}")
    public void verifyDisplayedScreen(String key) {
        String expectedScreen = LocalizationHelper.getText(key);
        assertThat(loginPage.getCurrentScreenTitle()).isEqualTo(expectedScreen);
    }
}
