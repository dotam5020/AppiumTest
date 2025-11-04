package infrastructure.screens;

import infrastructure.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InputPasswordScreen extends BaseScreen {

    public InputPasswordScreen() {
        super();
    }

    public boolean waitUntilContinueButtonEnabled() {
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(5));
        try {
            return wait.until(driver -> isContinueButtonEnabled());
        } catch (Exception e) {
            return false;
        }
    }


    // ===== Locators (package:id/...) =====
    public static By rid(String id) { return BaseScreen.rid(id); }

    private final By title          = By.xpath("//android.widget.TextView[@text='Login']");       // "Đăng nhập"
    private final By heading        = rid("text_header");     // "Nhập thông tin pass"
    private final By passwordField  = rid("edt_input");   // ô nhập pass
    private final By clearIcon      = rid("iv_suffix_start");       // icon X
    private final By hideIcon       = rid("ipl_pw");       // icon ẩn/hiện pass
    private final By continueBtn    = rid("button");   // nút "Tiếp tục"
    private final By resetPassLink  = rid("text_helper"); //link
    // "reset password"
    private final By errorText     = rid("tv_error");       // text lỗi
    private final By rootContainer = rid("root");          // vùng trống để tap ra ngoài (nếu có)

    private final By backNavigator = By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']");

    //=====Wait========

    // ===== Background helpers =====
    public boolean isAppOpened() {
        return isDisplayed(passwordField) || isDisplayed(title) || isDisplayed(heading);
    }

    public void waitForInputPassScreen() {
        waitVisible(title);
        waitVisible(heading);
        waitVisible(passwordField);
    }
    // ===== Text getters =====
    public String getTitleText() {
        try { return getText(title).trim(); } catch (Exception e) { return ""; }
    }
    public String getHeadingText() {
        try { return getText(heading).trim(); } catch (Exception e) { return ""; }
    }
    public String getPassPlaceholder() {
        try {
            WebElement e = find(passwordField);
            String hint = e.getAttribute("hint");
            if (hint != null && !hint.isBlank()) return hint.trim();
            String txt = e.getText();
            return txt == null ? "" : txt.trim();
        } catch (Exception ignore) { return ""; }
    }

    public String getPassText() {
        try {
            String txt = find(passwordField).getText();
            return txt == null ? "" : txt;
        } catch (Exception ignore) { return ""; }
    }

    public String getContinueButtonText() {
        try { return getText(continueBtn).trim(); } catch (Exception e) { return ""; }
    }

    public boolean isContinueButtonEnabled() {
        return isEnabled(continueBtn);
    }

    public String getResetPassText() {
        try { return getText(resetPassLink).trim(); } catch (Exception e) { return ""; }
    }

    public String getErrorMessage() {
        try {
            String t = getText(errorText);
            return t == null ? "" : t.trim();
        } catch (Exception e) { return ""; }
    }
    // ===== Actions =====
    public void tapAccountField() { click(passwordField); }

    public void enterPassword(String input) { type(passwordField, input); }

    public void tapClearIcon() { click(clearIcon); }
    public void tapHideIcon() { click(hideIcon); }

    public void tapContinueButton() { click(continueBtn); }

    public void tapResetPassLink() { click(resetPassLink); }

    public void hideKeyboardOrTapOutside() {
        hideKeyboard(); // Android: hideKeyboard(); iOS: tapOutside() trong BasePage
        // Nếu vẫn còn, thử tap ra ngoài
        try { click(rootContainer); } catch (Exception ignore) { /* no-op */ }
    }

    public boolean isShowKeyboard() {
        return isKeyboardShown();
    }
}
