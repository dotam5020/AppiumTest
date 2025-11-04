@login
Feature: Nhập mật khẩu

  Background:
    Given tôi nhấn button sau khi nhập thông tin tài khoản
    And 1 tôi đang ở màn hình "enter_your_login_credential"
#    ================UI=====================
  @ui
  Scenario: Hiển thị tiêu đề màn hình
    When 1 màn hình đã hiển thị
    Then 1 tôi thấy tiêu đề "login"

  @ui
  Scenario: Hiển thị heading nhập thông tin
    When 1 màn hình đã hiển thị
    Then 1 tôi thấy heading "enter_your_login_credential"

  @ui
  Scenario: Hiển thị bàn phím nhập
    When 1 màn hình đã hiển thị
    Then 1 tôi thấy bàn phím đang được hiển thị
    And 1 tôi tap ra ngoài bàn phím để ẩn nó

  @ui
  Scenario: Hiển thị placeholder
    When 1 màn hình đã hiển thị
    Then 1 tôi thấy placeholder "enter_you_password"
    And 1 hiển thị lỗi input trống

  @ui
  Scenario: Hiển thị nút Tiếp tục (mặc định disable)
    When 1 màn hình đã hiển thị
    Then 1 nút "continue_btn" hiển thị nhưng bị disable

  @ui
  Scenario: Hiển thị liên kết reset mật khẩu
    When 1 màn hình đã hiển thị
    Then tôi thấy liên kết "forgot_pass_word_and_reset" khi quên mật khẩu

  # --- Validate dữ liệu hợp lệ ---
  @validation @happy
  Scenario: Kiểm tra dữ liệu hợp lệ (happy cases)
    When 1 tôi nhập dữ liệu hợp lệ từ class HappyCaseData
    And 1 tôi hạ bàn phím hoặc chạm ra ngoài ô nhập
    Then 1 nút "continue_btn" được bật

  # --- Điều hướng khi nhấn Tiếp tục ---
  @routing @happy
  Scenario: Nhấn Tiếp tục với tài khoản hợp lệ
    When 1 tôi nhập dữ liệu hợp lệ từ class HappyCaseData
    And 1 tôi nhấn nút "continue_btn"
    Then 1 hiển thị màn hình kế tiếp phù hợp

  # --- Điều hướng qua SSO ---
  @reset @link
  Scenario: Quên mật khẩu
    When 1 tôi chạm vào liên kết "forgot_pass_word_and_reset"
    Then hiển thị màn hình tương ứng