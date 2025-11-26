package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class HomePage extends BasePage {
    public HomePage() {
        super();
    }

    protected static By rid(String id) {
        return BasePage.rid(id);
    }

    private final By title = rid("my_toolbar");
    private final By btnSearch = rid("item_search_devices");
    private final By btnGrid = rid("item_grid_mode");
    private final By btnAdd = rid("item_add_camera");
    private final By placeName = rid("tv_title");
    private final By placeDetail = rid("tv_subtitle");
    private final By roomName = rid("text_room");
    private final By txtChipNvr = rid("text_chip_nvr");
    private final By txtChipCmr = rid("text_chip_camera");
    private final By txtChipIot = rid("text_chip_iot");
    private final By txtDeviceEmpty = rid("tv_empty_description");
    private final By thumbCamera = rid("iv_thumb_camera");
    private final By deviceStatus = rid("iv_camera_status");
    private final By labelDevice = rid("text_nvr");
    private final By deviceName = rid("tv_camera_name");
    private final By buttonAdd = rid("button");
    private final By tabbarTextView = rid("tabTextView");
    private final By addDeviceScreen = rid("add_device_screen"); // Giả định có ID cho màn hình thêm thiết bị
    private final By livestreamScreen = rid("livestream_screen"); // Giả định có ID cho màn hình livestream

    public String getTitleText() {
        try {
            return getText(title);
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isSearchIconEnabled() {
        return isEnabled(btnSearch);
    }

    public boolean isGridIconEnabled() {
        return isEnabled(btnGrid);
    }

    public boolean isAddIconEnabled() {
        return isEnabled(btnAdd);
    }

    public boolean isPlaceNameEmpty() {
        String text = getText(placeName).trim();
        return text.isBlank();
    }

    public String getTextPlaceDetail() {
        return getText(placeDetail);
    }

    public int getRoomList() {
        List<WebElement> rooms = driver.findElements(roomName);
        return rooms.size();
    }

    public int getCameraList() {
        List<WebElement> devices = driver.findElements(thumbCamera);
        return devices.size();
    }

    public void selectedPlace() {
        driver.findElement(placeName).click();
    }

    public void selectedAddDevice() {
        driver.findElement(btnAdd).click();
    }

    public void searchTapped() {
        driver.findElement(btnSearch).click();
    }

    public boolean isSelectedButton() {
        return true;
    }

    public String getTextDeviceEmpty() {
        return getText(txtDeviceEmpty);
    }

    public String getTextNVRChip() {
        return getText(txtChipNvr);
    }

    public String getTextCMRChip() {
        return getText(txtChipCmr);
    }

    public String getTextIOTChip() {
        return getText(txtChipIot);
    }

    public List<String> showAllTextTabBar() {
        List<WebElement> elements = driver.findElements(tabbarTextView);
        return elements.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public String getDeviceName() {
        return getText(deviceName);
    }

    public boolean isAddButtonEnabled() {
        return driver.findElement(buttonAdd).isEnabled();
    }

    public void pullToRefreshApi() {
        pullToRefresh();
    }

    // Các phương thức bổ sung để hỗ trợ HomeStep
    public boolean isHomeScreenDisplayed() {
        // Kiểm tra xem màn hình chính có đang hiển thị không
        return driver.findElement(title).isDisplayed();
    }

    public boolean isAddDeviceScreenDisplayed() {
        // Kiểm tra xem màn hình thêm thiết bị có đang hiển thị không
        return driver.findElement(addDeviceScreen).isDisplayed();
    }

    public boolean isLivestreamScreenDisplayed() {
        // Kiểm tra xem màn hình livestream có đang hiển thị không
        return driver.findElement(livestreamScreen).isDisplayed();
    }

    public List<String> getDeviceNames() {
        // Lấy danh sách tên thiết bị
        List<WebElement> devices = driver.findElements(deviceName);
        return devices.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<String> getDevicesInRoom(String room) {
        // Giả định có phương thức để lấy danh sách thiết bị theo phòng
        // Cần phải có logic để lọc thiết bị theo phòng
        return getDeviceNames(); // Thay thế bằng logic thực tế
    }

    public void selectRoom(String room) {
        // Giả định có phương thức để chọn phòng
        // Cần phải có logic để chọn phòng
    }

    public String getEmptyScreenText() {
        // Lấy văn bản hiển thị trên màn hình trống
        return getText(txtDeviceEmpty);
    }

    public void selectFirstDevice() {
        // Chọn thiết bị đầu tiên trong danh sách
        List<WebElement> devices = driver.findElements(thumbCamera);
        if (!devices.isEmpty()) {
            devices.get(0).click();
        }
    }

    public List<String> getRoomListAsStrings() {
        // Lấy danh sách tên phòng
        List<WebElement> rooms = driver.findElements(roomName);
        return rooms.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void selectChip(String chip) {
        // Giả định có phương thức để chọn chip
        // Cần phải có logic để chọn chip
    }

    public List<String> getDevicesByChip(String chip) {
        // Giả định có phương thức để lấy danh sách thiết bị theo chip
        // Cần phải có logic để lọc thiết bị theo chip
        return getDeviceNames(); // Thay thế bằng logic thực tế
    }
}
