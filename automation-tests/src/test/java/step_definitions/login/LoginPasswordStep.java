package step_definitions.login;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.InputPasswordPage;
import support.data.FailedCaseData;
import support.data.HappyCaseData;
import utils.LocalizationHelper;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginPasswordStep {
    private final InputPasswordPage passwordPage = new InputPasswordPage();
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

    // --- Business Flow: Nhập mật khẩu hợp lệ ---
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

    //--- Business Flow: Thông báo lỗi khi nhập mật khẩu sai hoặc bỏ trống ---
    @When("1 tôi nhập dữ liệu invalid từ class FailedCaseData")
    public void verifyInputInvalid() {
        String value = FailedCaseData.generateRandomFailedInput().toString();
        passwordPage.enterPassword(value);
    }

    @Then("1 tôi thấy thông báo lỗi tương ứng")
    public void verifyErrorMessage() {
        String message = passwordPage.getErrorMessage();
        assertThat(message.trim().isBlank()).isFalse();
    }

    @And("1 nút {string} vẫn bị disable")
    public void verifyButtonDisable() {
        assertThat(passwordPage.isContinueButtonEnabled()).isFalse();
    }

    //--- Business Flow: Quên mật khẩu ---
    @When("1 tôi chạm vào liên kết {string}")
    public void iTouchLink(String key) {
        String link = LocalizationHelper.getText(key);
        assertThat(passwordPage.getResetPassText()).isEqualTo(link);
    }

    @Then("1 hiển thị màn hình tương ứng")
    public void verifyDisplayedScreen() {

    }
}
