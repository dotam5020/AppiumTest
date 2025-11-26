package step_definitions.livestream;

import pages.HomePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchDevicePage;
import static org.assertj.core.api.Assertions.assertThat;

public class HomeStep {
    private final HomePage homePage = new HomePage();
    private final SearchDevicePage searchPage = new SearchDevicePage();

    @Given("ứng dụng đã cài và người dùng đã đăng nhập")
    public void openedHomeScreen() {
        // Giả định rằng có một phương thức để kiểm tra trạng thái đăng nhập
        assertThat(homePage.isUserLoggedIn()).isTrue();
    }

    @And("tôi đang ở màn hình Home")
    public void verifyHomeScreen() {
        assertThat(homePage.isHomeScreenDisplayed()).isTrue();
    }

    //--- Business Flow: Xem danh sách thiết bị ---
    @Then("danh sách thiết bị hiển thị đúng theo API")
    public void verifyDeviceList() {
        // Giả định rằng có một phương thức để lấy danh sách thiết bị từ API
        var apiDeviceList = homePage.getDeviceListFromAPI();
        var uiDeviceList = homePage.getDeviceListFromUI();
        assertThat(uiDeviceList).isEqualTo(apiDeviceList);
    }

    @And("mỗi thiết bị có tên và trạng thái hiển thị")
    public void verifyDeviceInfo() {
        var deviceNames = homePage.getDeviceNames();
        for (String name : deviceNames) {
            assertThat(name.trim().isBlank()).isFalse();
        }
    }

    //--- Business Flow: Danh sách rỗng ---
    @Then("hiển thị text không có thiết bị")
    public void verifyEmptyDeviceText() {
        assertThat(homePage.getCameraList()).isEqualTo(0);
        assertThat(homePage.getEmptyDeviceText()).isEqualTo("Không có thiết bị");
    }

    @And("nút {string} được bật")
    public void verifyAddBtnEnabled(String key) {
        assertThat(homePage.isAddButtonEnabled()).isTrue();
    }

    //--- Business Flow: Thêm thiết bị mới ---
    @When("tôi chạm icon add")
    public void iTouchAddIcon() {
        homePage.selectedAddDevice();
    }

    @Then("hiển thị màn hình thêm thiết bị")
    public void verifyDisplayAddDeviceScreen() {
        assertThat(homePage.isAddDeviceScreenDisplayed()).isTrue();
    }

    //--- Business Flow: Chuyển room và lọc thiết bị ---
    @Given("API trả về danh sách room")
    public void verifyRoomList() {
        assertThat(homePage.getRoomList()).isGreaterThan(0);
    }

    @When("tôi chọn từng room")
    public void iSelectRoom() {
        var rooms = homePage.getRoomList();
        for (String room : rooms) {
            homePage.selectRoom(room);
        }
    }

    @Then("thiết bị hiển thị đúng với dữ liệu room đó")
    public void displayDeviceWithRoom() {
        var selectedRoom = homePage.getSelectedRoom();
        var devicesInRoom = homePage.getDevicesInRoom(selectedRoom);
        assertThat(devicesInRoom).isNotEmpty();
    }

    @When("tôi chạm chip {string}")
    public void iTouchChip(String key) {
        homePage.selectChip(key);
    }

    @Then("thiết bị chỉ hiển thị loại {string} hoặc màn hình trống với {string}")
    public void verifyDisplayChipOrEmptyScreen(String chip, String title) {
        var devices = homePage.getDevicesByChip(chip);
        assertThat(devices).isNotEmpty();
        assertThat(homePage.getEmptyScreenText()).isEqualTo(title);
    }

    //--- Business Flow: Mở livestream ---
    @When("tôi chạm thiết bị đầu tiên trong danh sách")
    public void iTouchFirstDevice() {
        homePage.selectFirstDevice();
    }

    @Then("màn hình livestream được hiển thị")
    public void verifyDisplayLivestreamScreen() {
        assertThat(homePage.isLivestreamScreenDisplayed()).isTrue();
    }

    //============search device===========
    @When("tôi chạm biểu tượng tìm kiếm")
    public void iTouchSearchDevice() {
        homePage.searchTapped();
    }

    @Then("màn hình search thiết bị được hiển thị")
    public void verifyDisplaySearchDeviceScreen() {
        assertThat(searchPage.isSearchDeviceScreenDisplayed()).isTrue();
    }

    //============place selected===========
    @When("tôi chạm vào tên địa điểm")
    public void iSelectedPlaceName() {
        homePage.selectedPlace();
    }

    @Then("màn hình tìm kiếm địa điểm được hiển thị")
    public void verifyDisplaySearchPlaceScreen() {
        assertThat(homePage.isSearchPlaceScreenDisplayed()).isTrue();
    }

    //=======refresh data=========
    @When("tôi kéo để làm mới danh sách thiết bị")
    public void refreshListDevice() {
        homePage.pullToRefreshApi();
    }

    @Then("trạng thái các thẻ được cập nhật lại")
    public void updatedDeviceStatus() {
        if (homePage.getCameraList() > 0) {
            assertThat(homePage.getDeviceName().trim().isBlank()).isFalse();
        }
    }
}
