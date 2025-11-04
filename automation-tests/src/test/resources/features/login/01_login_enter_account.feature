@login
Feature: Enter login information

  Background:
    Given tôi mở ứng dụng
    And tôi đang ở màn hình "getting_started_title"

  # --- UI hiển thị mặc định ---
  @ui
  Scenario: Hiển thị tiêu đề màn hình
    When màn hình đã hiển thị
    Then tôi thấy tiêu đề "getting_started_title"

  @ui
  Scenario: Hiển thị heading nhập thông tin
    When màn hình đã hiển thị
    Then tôi thấy heading "enter_login_info_heading"

  @ui
  Scenario: Hiển thị placeholder mặc định
    When màn hình đã hiển thị
    Then tôi thấy placeholder "placeholder_account_login"

  @ui
  Scenario: Hiển thị nút Tiếp tục (mặc định disable)
    When màn hình đã hiển thị
    Then nút "continue_btn" hiển thị nhưng bị disable

  @ui
  Scenario: Hiển thị liên kết đăng nhập SSO
    When màn hình đã hiển thị
    Then tôi thấy liên kết "login_with_sso_link" khi muốn đăng nhập bằng SSO

  # --- Xoá dữ liệu bằng icon X ---
  @clear
  Scenario: Xoá dữ liệu khi bấm icon clear
    When tôi chạm vào ô nhập tài khoản
    And tôi nhập một chuỗi bất kỳ
    And tôi bấm icon clear trong ô nhập
    Then ô nhập trống dữ liệu

  # --- Validate dữ liệu nhập ---
  @validation @failed
  Scenario: Kiểm tra validate dữ liệu sai (failed cases)
    When tôi nhập dữ liệu invalid từ class FailedCaseData
    And tôi hạ bàn phím hoặc chạm ra ngoài ô nhập
    Then tôi thấy thông báo lỗi tương ứng

  # --- Validate dữ liệu hợp lệ ---
  @validation @happy
  Scenario: Kiểm tra dữ liệu hợp lệ (happy cases)
    When tôi nhập dữ liệu hợp lệ từ class HappyCaseData
    And tôi hạ bàn phím hoặc chạm ra ngoài ô nhập
    Then nút "continue_btn" được bật

  # --- Điều hướng khi nhấn Tiếp tục ---
  @routing @happy
  Scenario: Nhấn Tiếp tục với tài khoản hợp lệ
    When tôi nhập dữ liệu hợp lệ từ class HappyCaseData
    And tôi nhấn nút "continue_btn"
    Then hiển thị màn hình kế tiếp phù hợp

  # --- Điều hướng qua SSO ---
  @sso @link
  Scenario: Mở luồng Đăng nhập bằng SSO
    When tôi chạm vào liên kết "login_with_sso_link"
    Then hiển thị màn hình "login_with_sso_title"
