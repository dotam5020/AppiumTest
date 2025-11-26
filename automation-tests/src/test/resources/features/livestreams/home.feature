Feature: Home

  Background:
    Given ứng dụng đã cài và người dùng đã đăng nhập
    And tôi đang ở màn hình Home

  # --- Business Flow: Xem danh sách thiết bị ---
  @business @device
  Scenario: Hiển thị danh sách thiết bị và trạng thái
    Then danh sách thiết bị hiển thị đúng theo API
    And mỗi thiết bị có tên và trạng thái hiển thị

  # --- Business Flow: Danh sách rỗng ---
  @business @no_device
  Scenario: Hiển thị khi không có thiết bị
    Then hiển thị text không có thiết bị
    And nút "add_btn" được bật

  # --- Business Flow: Thêm thiết bị mới ---
  @business @add
  Scenario: Thêm thiết bị mới từ Home
    When tôi chạm icon add
    Then hiển thị màn hình thêm thiết bị

  # --- Business Flow: Chuyển room và lọc thiết bị ---
  @business @segment
  Scenario: Thay đổi room và hiển thị thiết bị đúng
    Given API trả về danh sách room
    When tôi chọn từng room
    Then thiết bị hiển thị đúng với dữ liệu room đó

  @business @filter
  Scenario Outline: Lọc thiết bị theo loại chip
    When tôi chạm chip "<chip>"
    Then thiết bị chỉ hiển thị loại "<chip>" hoặc màn hình trống với "<title>"
    Examples:
      | chip        | title            |
      | nvr_chip    | nvr_list_empty   |
      | camera_chip | camera_list_empty|
      | iot_chip    | iot_list_empty   |

  # --- Business Flow: Mở livestream ---
  @business @livestream
  Scenario: Mở thiết bị từ Home để livestream
    When tôi chạm thiết bị đầu tiên trong danh sách
    Then màn hình livestream được hiển thị

  # --- Business Flow: Tìm kiếm thiết bị ---
  @business @search
  Scenario: Mở luồng tìm kiếm thiết bị
    When tôi chạm biểu tượng tìm kiếm
    Then màn hình search thiết bị được hiển thị

  # --- Business Flow: Đổi địa điểm ---
  @business @place
  Scenario: Đổi địa điểm từ Home
    When tôi chạm vào tên địa điểm
    Then màn hình tìm kiếm địa điểm được hiển thị

  # --- Business Flow: Làm mới danh sách ---
  @business @refresh
  Scenario: Cập nhật danh sách thiết bị
    When tôi kéo để làm mới danh sách thiết bị
    Then trạng thái các thẻ được cập nhật lại
