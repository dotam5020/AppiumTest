package pages;

import driver.DriverManager;
import driver.Waits;
import io.appium.java_client.*;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.touch.TapOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BasePage {
    protected final AppiumDriver driver;
    protected final Waits waits;

    public BasePage() {
        this.driver = DriverManager.getDriver();
        this.waits = new Waits(this.driver);
    }

    // =============================
    // 🔹 Utility cơ bản
    // =============================
    public static AppiumDriver getDriver() {
        AndroidDriver ad = (AndroidDriver) DriverManager.getDriver();
        System.out.println("Configured pkg = " + DriverManager.getPackageName());
        System.out.println("Running pkg    = " + ad.getCurrentPackage());
        // Hoặc từ capabilities:
        System.out.println("cap.appPackage = " + ad.getCapabilities().getCapability("appPackage"));
        return DriverManager.getDriver();
    }

    public static String getAppPackage() {
        return DriverManager.getPackageName();
    }

    /**
     * Build resource-id tự động theo package
     */
    protected static By rid(String id) {
        String pkg = getAppPackage();
        if (!id.startsWith(":id/") && !id.startsWith(pkg)) {
            id = ":id/" + id;
        }
        return By.id(pkg + id);
    }

    // =============================
    // 🔹 Tác vụ cơ bản trên UI
    // =============================
    protected WebElement find(By locator) {
        waits.untilVisible(locator);
        return driver.findElement(locator);
    }

    protected void click(By locator) {
        waits.untilClickable(locator);
        find(locator).click();
    }

    protected void type(By locator, String text) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(text);
    }

    protected String getText(By locator) {
        return find(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return find(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isEnabled(By locator) {
        try {
            return find(locator).isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // =============================
    // 🔹 Scroll & thao tác nâng cao
    // =============================

    protected void scrollToText(String text) {
        try {
            if (driver instanceof AndroidDriver) {
                Map<String, Object> args = new HashMap<>();
                args.put("strategy", "accessibility id"); // hoặc "text" tuỳ cấu trúc app
                args.put("selector", text);
                args.put("scrollable", true);
                driver.executeScript("mobile: scroll", args);
            } else if (driver instanceof IOSDriver) {
                Map<String, Object> args = new HashMap<>();
                args.put("direction", "down");
                driver.executeScript("mobile: scroll", args);
            }
        } catch (Exception e) {
            System.out.println("⚠️ Không tìm thấy text cần scroll: " + text);
        }
    }

    // =============================
    // 🔹 Bàn phím
    // =============================
    protected boolean isKeyboardShown() {
        try {
            Object result = driver.executeScript("mobile: isKeyboardShown");
            return Boolean.TRUE.equals(result);
        } catch (Exception e) {
            return false;
        }
    }

    protected void hideKeyboard() {
        try {
            if (!isKeyboardShown()) return;

            if (driver instanceof AndroidDriver) {
                ((AndroidDriver) driver).hideKeyboard();
            } else if (driver instanceof IOSDriver) {
                tapOutsideToHideKeyboard();
            }
        } catch (Exception ignore) {}
    }

    /**
     * Tap ra ngoài vùng hiển thị để đóng bàn phím (dành cho iOS)
     */
    protected void tapOutsideToHideKeyboard() {
        try {
            Dimension size = driver.manage().window().getSize();
            int tapX = size.width / 2;
            int tapY = size.height / 10;
            new TouchAction<>((PerformsTouchActions) driver)
                    .tap(TapOptions.tapOptions().withPosition(PointOption.point(tapX, tapY)))
                    .perform();
        } catch (Exception ignore) {}
    }

    // =============================
    // 🔹 Swipe (nếu cần)
    // =============================
    protected void swipeUp() {
        Dimension size = driver.manage().window().getSize();
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);
        int startX = size.width / 2;

        new TouchAction<>((PerformsTouchActions) driver)
                .press(PointOption.point(startX, startY))
                .waitAction()
                .moveTo(PointOption.point(startX, endY))
                .release()
                .perform();
    }

    protected void pullToRefresh() {
        Dimension size = driver.manage().window().getSize();
        int width = size.width/2;
        int startY = (int) (size.height*0.3);// điểm đầu cao hơn
        int endY = (int) (size.width*0.7);// kéo xuống dưới
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe= new Sequence(finger,1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), width, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), width, endY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(swipe));
    }

    // =============================
    // 🔹 Chờ (wrapper từ Waits)
    // =============================
    protected void waitVisible(By locator) {
        waits.untilVisible(locator);
    }

    protected void waitInvisible(By locator) {
        waits.untilInvisible(locator);
    }

    public void backNavigation(By locator) {
        waits.backNavigation(locator);
    }
}
