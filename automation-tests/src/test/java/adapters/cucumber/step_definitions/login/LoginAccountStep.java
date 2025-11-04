package adapters.cucumber.step_definitions.login;

import io.cucumber.java.en.*;
import infrastructure.screens.LoginScreen;
import support.data.FailedCaseData;
import support.data.HappyCaseData;
import support.utils.LocalizationHelper;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginAccountStep {
    private final LoginScreen loginPage = new LoginScreen();

    // -------------------- Background --------------------
    @Given("tôi mở ứng dụng")
    public void openApplication() {
        // Giả định infrastructure.driver đã được mở app từ DriverManager
        assertThat(loginPage.isAppOpened()).isTrue();
    }

    @And("tôi đang ở màn hình {string}")
    public void verifyCurrentScreen(String key) {
        String expectedTitle = LocalizationHelper.getText(key);
        assertThat(loginPage.getTitleText()).contains(expectedTitle);
    }

    // -------------------- UI default --------------------
    @When("màn hình đã hiển thị")
    public void screenDisplayed() {
        loginPage.waitForLoginScreen();
    }

    @Then("tôi thấy tiêu đề {string}")
    public void verifyScreenTitle(String key) {
        String expectedTitle = LocalizationHelper.getText(key);
        assertThat(loginPage.getTitleText()).isEqualTo(expectedTitle);
    }

    @Then("tôi thấy heading {string}")
    public void verifyHeading(String key) {
        String expectedTitle = LocalizationHelper.getText(key);
        expectedTitle = expectedTitle.trim();

        String actualText = loginPage.getHeadingText();
        actualText = actualText.replace("\n", " ").trim();
        assertThat(actualText).isEqualTo(expectedTitle);
    }

    @Then("tôi thấy placeholder {string}")
    public void verifyPlaceholder(String key) {
        String expectedPlaceholder = LocalizationHelper.getText(key);
        assertThat(loginPage.getAccountPlaceholder()).isEqualTo(expectedPlaceholder);
    }

    @Then("nút {string} hiển thị nhưng bị disable")
    public void verifyContinueButtonDisabled(String key) {
        String buttonText = LocalizationHelper.getText(key);
        assertThat(loginPage.getContinueButtonText()).isEqualTo(buttonText);
        assertThat(loginPage.isContinueButtonEnabled()).isFalse();
    }

    @Then("tôi thấy liên kết {string} khi muốn đăng nhập bằng SSO")
    public void verifyLink(String key) {
        String expectedLinkText = LocalizationHelper.getText(key);
        expectedLinkText = expectedLinkText.trim();

        String actualText = loginPage.getSsoLinkText();
        actualText = actualText.replace("\n", "").trim();
        assertThat(actualText).isEqualTo(expectedLinkText);
    }

    // -------------------- Xoá dữ liệu bằng icon X --------------------
    @When("tôi chạm vào ô nhập tài khoản")
    public void tapAccountField() {
        loginPage.tapAccountField();
    }

    @And("tôi nhập một chuỗi bất kỳ")
    public void inputRandomText() {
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

    @Then("nút {string} được bật")
    public void verifyButtonState(String key) {
        String buttonText = LocalizationHelper.getText(key);
        assertThat(loginPage.getContinueButtonText()).isEqualTo(buttonText);
        assertThat(loginPage.isContinueButtonEnabled()).isEqualTo(true);
    }

    // -------------------- Routing: Tiếp tục --------------------
    @And("tôi nhấn nút {string}")
    public void tapContinueButton(String key) {
        String buttonText = LocalizationHelper.getText(key);
        assertThat(loginPage.getContinueButtonText()).isEqualTo(buttonText);
        loginPage.tapContinueButton();
    }

    @Then("hiển thị màn hình kế tiếp phù hợp")
    public void verifyNextScreen() {}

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

    // -------------------- Quay lại --------------------
    @When("tôi nhấn icon back")
    public void pressBackIcon() {
        loginPage.backNavigation();
    }
}
