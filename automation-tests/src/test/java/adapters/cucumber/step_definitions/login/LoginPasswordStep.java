package adapters.cucumber.step_definitions.login;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import infrastructure.screens.InputPasswordScreen;
import support.data.HappyCaseData;
import support.utils.LocalizationHelper;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginPasswordStep {
    private final InputPasswordScreen passwordPage = new InputPasswordScreen();
    // -------------------- Background --------------------
    @Given("tôi nhấn button sau khi nhập thông tin tài khoản")
    public void openScreen(){
        String password = HappyCaseData.validPassword;
        System.out.println("Password: "+ password);
        passwordPage.enterPassword(password);
    }

    @And("1 tôi đang ở màn hình {string}")
    public void verifyCurrentScreen(String key) {
        String expectedTitle = LocalizationHelper.getText(key);
        expectedTitle = expectedTitle.trim();

        String actualText = passwordPage.getHeadingText();
        actualText = actualText.replace("\n", " ").trim();
        assertThat(actualText).contains(expectedTitle);
    }

    @When("1 màn hình đã hiển thị")
    public void screenDisplayed() {
        passwordPage.waitForInputPassScreen();
    }

    @And("1 tôi thấy tiêu đề {string}")
    public void verifyScreenTitle(String key) {
        String expectedTitle = LocalizationHelper.getText(key);
        assertThat(passwordPage.getTitleText()).isEqualTo(expectedTitle);
    }

    @Then("1 tôi thấy heading {string}")
    public void verifyHeading(String key) {
        String expectedTitle = LocalizationHelper.getText(key);
        expectedTitle = expectedTitle.trim();

        String actualText = passwordPage.getHeadingText();
        actualText = actualText.replace("\n", " ").trim();
        assertThat(actualText).isEqualTo(expectedTitle);
    }

    @Then("1 tôi thấy bàn phím đang được hiển thị")
    public void verifyDisplayKeyboard() {
        assertThat(passwordPage.isShowKeyboard()).isTrue();
    }

    @And("1 tôi tap ra ngoài bàn phím để ẩn nó")
    public void tapHideKeyboard() {
        passwordPage.hideKeyboardOrTapOutside();
        assertThat(passwordPage.isShowKeyboard()).isFalse();
    }

    @Then("1 tôi thấy placeholder {string}")
    public void verifyPlaceholder(String key) {
        String input = passwordPage.getPassText();
        assertThat(input.trim()).isEqualTo("");
    }

    @And("1 hiển thị lỗi input trống")
    public void verifyErrorMessage() {
        assertThat(passwordPage.getErrorMessage().isBlank()).isFalse();
    }

    @Then("1 nút {string} hiển thị nhưng bị disable")
    public void verifyContinueButtonDisabled(String key) {
        String buttonText = LocalizationHelper.getText(key);
        assertThat(passwordPage.getContinueButtonText()).isEqualTo(buttonText);
        assertThat(passwordPage.isContinueButtonEnabled()).isFalse();
    }

    @Then("tôi thấy liên kết {string} khi quên mật khẩu")
    public void verifyLink(String key) {
        String expectedLinkText = LocalizationHelper.getText(key);
        expectedLinkText = expectedLinkText.trim();

        String actualText = passwordPage.getResetPassText();
        actualText = actualText.replace("\n", "").trim();
        assertThat(actualText).isEqualTo(expectedLinkText);
    }

    @When("1 tôi chạm vào liên kết {string}")
    public void verifyDisplayedScreen(String key) {

    }

    //-------------------- Validate dữ liệu hợp lệ --------------------
    @When("1 tôi nhập dữ liệu hợp lệ từ class HappyCaseData")
    public void inputDataValid() {
        String password = HappyCaseData.validPassword;
        System.out.println("Password: "+ password);

        if (passwordPage.getPassText().isBlank()) {
            passwordPage.enterPassword(password);
        }
        passwordPage.enterPassword(password);
    }

    @And("1 tôi hạ bàn phím hoặc chạm ra ngoài ô nhập")
    public void hideKeyboardOrTapOutside() {
        passwordPage.hideKeyboardOrTapOutside();
    }


    @Then("1 nút {string} được bật")
    public void verifyButtonState(String key) {
        String buttonText = LocalizationHelper.getText(key);
        assertThat(passwordPage.getContinueButtonText()).isEqualTo(buttonText);
        boolean inputEmpty = passwordPage.getPassText().isBlank();
        assertThat(passwordPage.isContinueButtonEnabled()).isEqualTo(inputEmpty);
    }

    // -------------------- Routing: Tiếp tục --------------------
    @And("1 tôi nhấn nút {string}")
    public void tapContinueButton(String key) {
        String buttonText = LocalizationHelper.getText(key);
        assertThat(passwordPage.getContinueButtonText()).isEqualTo(buttonText);
        if (passwordPage.waitUntilContinueButtonEnabled()) {
            passwordPage.tapContinueButton();
        }
    }

    @Then("1 hiển thị màn hình kế tiếp phù hợp")
    public void verifyNextScreen() {}
}
