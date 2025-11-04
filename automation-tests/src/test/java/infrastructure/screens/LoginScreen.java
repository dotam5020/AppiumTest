package infrastructure.screens;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginScreen extends BaseScreen {

    // ===== ctor =====
    public LoginScreen() {
        super();
    }

    // ===== Locators (package:id/...) =====
    protected static By rid(String id) { return BaseScreen.rid(id); }

    private final By title         = By.xpath("//android.widget.TextView[contains(@text, 'Getting started')]");       // "Thiết lập tài khoản"
    private final By heading       = rid("my_header_text");     // "Nhập thông tin đăng nhập"
    private final By accountField  = rid("edt_input");     // ô nhập SĐT/Email
    private final By clearIcon     = rid("iv_suffix_end");       // icon X
    private final By stateIcon     = rid("button");       // icon trạng thái hợp lệ/không hợp lệ
    private final By continueBtn   = rid("button");   // nút "Tiếp tục"
    private final By ssoLink       = rid("text_helper");    // "Đăng nhập bằng SSO."
    private final By errorText     = rid("tv_error");       // text lỗi
    private final By rootContainer = rid("root");          // vùng trống để tap ra ngoài (nếu có)

    // ===== Background helpers =====
    public boolean isAppOpened() {
        return isDisplayed(accountField) || isDisplayed(title) || isDisplayed(continueBtn);
    }

    public void waitForLoginScreen() {
        waitVisible(title);
        waitVisible(heading);
        waitVisible(accountField);
    }

    // ===== Text getters =====
    public String getTitleText() {
        try { return getText(title).trim(); } catch (Exception e) { return ""; }
    }

    public String getHeadingText() {
        try { return getText(heading).trim(); } catch (Exception e) { return ""; }
    }

    public String getAccountPlaceholder() {
        try {
            WebElement e = find(accountField);
            String hint = e.getAttribute("hint");
            if (hint != null && !hint.isBlank()) return hint.trim();
            return e.getText();
        } catch (Exception ignore) { return ""; }
    }

    public String getAccountText() {
        try {
            return find(accountField).getText();
        } catch (Exception ignore) { return ""; }
    }

    public String getContinueButtonText() {
        try { return getText(continueBtn).trim(); } catch (Exception e) { return ""; }
    }

    public boolean isContinueButtonEnabled() {
        return isEnabled(continueBtn);
    }

    public String getSsoLinkText() {
        try { return getText(ssoLink).trim(); } catch (Exception e) { return ""; }
    }

    public String getErrorMessage() {
        try {
            String t = getText(errorText);
            return t == null ? "" : t.trim();
        } catch (Exception e) { return ""; }
    }

    /** Trả về title màn hình hiện tại (fallback heading/toolbar nếu không có title chuẩn) */
    public String getCurrentScreenTitle() {
        String t = getTitleText();
        if (!t.isBlank()) return t;
        t = getHeadingText();
        if (!t.isBlank()) return t;
        try {
            WebElement anyTitle = getDriver().findElement(
                    By.xpath("//*[contains(@resource-id,'title') or contains(@resource-id,'toolbar')]"));
            String txt = anyTitle.getText();
            return txt.trim();
        } catch (Exception ignore) { return ""; }
    }

    // ===== Actions =====
    public void tapAccountField() { click(accountField); }

    public void enterAccount(String input) { type(accountField, input); }

    public void tapClearIcon() { click(clearIcon); }

    public void tapContinueButton() { click(continueBtn); }

    public void tapSsoLink() { click(ssoLink); }

    public void hideKeyboardOrTapOutside() {
        hideKeyboard(); // Android: hideKeyboard(); iOS: tapOutside() trong BasePage
        // Nếu vẫn còn, thử tap ra ngoài
        try { click(rootContainer); } catch (Exception ignore) { /* no-op */ }
    }

    // ===== Icon / state =====
    /** true = hợp lệ, false = không hợp lệ (heuristics theo content-desc/selected/enabled) */
    public boolean isValidIconDisplayed() {
        try {
            WebElement iv = find(stateIcon);
            String desc = iv.getAttribute("content-desc");
            if (desc != null) {
                String d = desc.toLowerCase();
                if (d.contains("valid") || d.contains("success") || d.contains("ok") || d.contains("check")) return true;
                if (d.contains("invalid") || d.contains("error") || d.contains("warn") || d.contains("close")) return false;
            }
            String selected = iv.getAttribute("selected");
            if ("true".equalsIgnoreCase(selected)) return true;
            String enabled = iv.getAttribute("enabled");
            if ("false".equalsIgnoreCase(enabled)) return false;
        } catch (Exception ignore) {}
        return false; // không xác định -> coi như không hợp lệ
    }

    public void backNavigation() {
        //backNavigation(backNavigator);
    }
}
