@login
Feature: Đăng nhập vào ứng dụng

  Background:
    Given tôi mở ứng dụng
    And tôi đang ở màn hình "getting_started_title"

  # --- Business Flow: Đăng nhập bằng account hợp lệ ---
  @business @happy
  Scenario: Đăng nhập thành công với tài khoản hợp lệ
    When tôi nhập dữ liệu hợp lệ từ class HappyCaseData
    And tôi nhấn nút "continue_btn"
    Then hiển thị màn hình kế tiếp phù hợp

  # --- Business Flow: Thông báo lỗi khi nhập tài khoản sai ---
  @business @validation
  Scenario: Hiển thị lỗi khi nhập dữ liệu không hợp lệ
    When tôi nhập dữ liệu invalid từ class FailedCaseData
    And tôi hạ bàn phím hoặc chạm ra ngoài ô nhập
    Then tôi thấy thông báo lỗi tương ứng

  # --- Business Flow: Xoá dữ liệu nhập ---
  @business @clear
  Scenario: Xoá dữ liệu đã nhập bằng icon clear
    When tôi nhập một chuỗi bất kỳ vào ô tài khoản
    And tôi bấm icon clear trong ô nhập
    Then ô nhập trống dữ liệu

  # --- Business Flow: Đăng nhập bằng SSO ---
  @business @sso
  Scenario: Đăng nhập thành công qua SSO
    When tôi chạm vào liên kết "login_with_sso_link"
    Then hiển thị màn hình "login_with_sso_title"
