@login
Feature: Nhập mật khẩu

  Background:
    Given tôi nhấn button sau khi nhập thông tin tài khoản
    And 1 tôi đang ở màn hình "enter_your_login_credential"

  # --- Business Flow: Nhập mật khẩu hợp lệ ---
  @business @happy
  Scenario: Nhập mật khẩu hợp lệ và tiếp tục
    When 1 tôi nhập dữ liệu hợp lệ từ class HappyCaseData
    And 1 tôi hạ bàn phím hoặc chạm ra ngoài ô nhập
    And 1 tôi nhấn nút "continue_btn"
    Then 1 hiển thị màn hình kế tiếp phù hợp

  # --- Business Flow: Thông báo lỗi khi nhập mật khẩu sai hoặc bỏ trống ---
  @business @validation
  Scenario: Nhập mật khẩu không hợp lệ hoặc bỏ trống
    When 1 tôi nhập dữ liệu invalid từ class FailedCaseData
    And 1 tôi hạ bàn phím hoặc chạm ra ngoài ô nhập
    Then 1 tôi thấy thông báo lỗi tương ứng
    And 1 nút "continue_btn" vẫn bị disable

  # --- Business Flow: Quên mật khẩu ---
  @business @reset
  Scenario: Mở luồng quên mật khẩu
    When 1 tôi chạm vào liên kết "forgot_pass_word_and_reset"
    Then 1 hiển thị màn hình tương ứng
