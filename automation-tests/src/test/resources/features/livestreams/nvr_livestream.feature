@livestream
Feature: Livestream – Tap to Talk Flow

  Background:
    Given người dùng đang ở màn hình livestream của một thiết bị

  #====================================================
  # Capture/Record
  #====================================================
  @active_capture
  Scenario: Người dùng mở chế độ chụp ảnh/quay phim
    When người dùng nhấn vào icon camera
    Then hệ thống hiển thị nút Capture or Record
    And chế độ camera được kích hoạt nhưng chưa chụp hoặc quay

  @start_capture
  Scenario: Người dùng thực hiện chụp ảnh
    Given chế độ camera đã được kích hoạt
    And nút Capture or Record đang hiển thị
    When người dùng nhấn nút Capture or Record
    Then hệ thống lưu lại một ảnh chụp
    And thông báo chụp ảnh thành công được hiển thị

  @start_record
  Scenario: Người dùng thực hiện quay video
    Given chế độ camera đã được kích hoạt
    And nút Capture or Record đang hiển thị
    When người dùng nhấn giữ nút Capture or Record
    Then hệ thống bắt đầu quay video

    When người dùng nhấn lại nút Capture or Record
    Then hệ thống dừng quay video
    And video được lưu thành công

  #====================================================
  # Talk
  #====================================================
  @activate_mic
  Scenario: Người dùng bật chế độ nói
    When người dùng nhấn vào icon microphone
    Then hệ thống hiển thị nút Tap to Talk
    And chế độ nói được kích hoạt nhưng chưa thu âm

  @start_talk
  Scenario: Người dùng bắt đầu nói bằng Tap to Talk
    Given chế độ nói đã được kích hoạt
    And nút Tap to Talk đang hiển thị
    When người dùng nhấn nút Tap to Talk
    Then hệ thống bắt đầu thu âm
    And trạng thái Tap to Talk chuyển sang đang nói

  @stop_talk
  Scenario: Người dùng dừng nói
    Given người dùng đang trong trạng thái đang nói
    When người dùng nhấn lại nút Tap to Talk
    Then hệ thống dừng thu âm
    And trạng thái Tap to Talk trở về chờ
