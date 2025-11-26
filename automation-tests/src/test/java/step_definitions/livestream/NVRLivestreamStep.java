package step_definitions.livestream;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.NVRLivestreamPage;

public class NVRLivestreamStep {
    private final NVRLivestreamPage livestreamPage = new NVRLivestreamPage();
    // ===========================
    // Background
    // ===========================
    @Given("người dùng đang ở màn hình livestream của một thiết bị")
    public void userInLivestreamScreen() {
        livestreamPage.waitForLivestreamLoaded();
    }

    // ===========================
    // Capture / Record
    // ===========================
    @When("người dùng nhấn vào icon camera")
    public void tapCameraIcon() {
        livestreamPage.tapCameraIcon();
    }

    @Then("hệ thống hiển thị nút Capture or Record")
    public void verifyCaptureRecordVisible() {
        livestreamPage.verifyCaptureButtonVisible();
    }

    @Then("chế độ camera được kích hoạt nhưng chưa chụp hoặc quay")
    public void cameraModeActivated() {
        livestreamPage.verifyCameraModeReady();
    }

    @Given("chế độ camera đã được kích hoạt")
    public void cameraModeIsActive() {
        livestreamPage.verifyCameraModeReady();
    }

    @Given("nút Capture or Record đang hiển thị")
    public void captureRecordButtonDisplayed() {
        livestreamPage.verifyCaptureButtonVisible();
    }

    @When("người dùng nhấn nút Capture or Record")
    public void tapCaptureRecordButton() {
        livestreamPage.tapCapture();
    }

    @Then("hệ thống lưu lại một ảnh chụp")
    public void captureImageSaved() {
        livestreamPage.verifyImageCaptured();
    }

    @Then("thông báo chụp ảnh thành công được hiển thị")
    public void captureSuccessToast() {
        livestreamPage.verifyCaptureSuccessToast();
    }

    @When("người dùng nhấn giữ nút Capture or Record")
    public void longPressCaptureRecordButton() {
        livestreamPage.startVideoRecording();
    }

    @Then("hệ thống bắt đầu quay video")
    public void recordingStarted() {
        livestreamPage.verifyRecordingState(true);
    }

    @When("người dùng nhấn lại nút Capture or Record")
    public void tapStopRecording() {
        livestreamPage.stopVideoRecording();
    }

    @Then("hệ thống dừng quay video")
    public void recordingStopped() {
        livestreamPage.verifyRecordingState(false);
    }

    @Then("video được lưu thành công")
    public void videoSaved() {
        livestreamPage.verifyVideoSaved();
    }

    // ===========================
    // Tap to Talk
    // ===========================
    @When("người dùng nhấn vào icon microphone")
    public void tapMicrophoneIcon() {
        livestreamPage.tapMicrophoneIcon();
    }

    @Then("hệ thống hiển thị nút Tap to Talk")
    public void tapToTalkVisible() {
        livestreamPage.verifyTapToTalkVisible();
    }

    @Then("chế độ nói được kích hoạt nhưng chưa thu âm")
    public void micActivatedButNotRecording() {
        livestreamPage.verifyMicModeReady();
    }

    @Given("chế độ nói đã được kích hoạt")
    public void micModeActivated() {
        livestreamPage.verifyMicModeReady();
    }

    @Given("nút Tap to Talk đang hiển thị")
    public void tapToTalkButtonVisible() {
        livestreamPage.verifyTapToTalkVisible();
    }

    @When("người dùng nhấn nút Tap to Talk")
    public void startTalking() {
        livestreamPage.tapToTalk();
    }

    @Then("hệ thống bắt đầu thu âm")
    public void recordingAudioStarted() {
        livestreamPage.verifyAudioRecordingState(true);
    }

    @Then("trạng thái Tap to Talk chuyển sang đang nói")
    public void tapToTalkActive() {
        livestreamPage.verifyTapToTalkActiveState();
    }

    @Given("người dùng đang trong trạng thái đang nói")
    public void userIsTalking() {
        livestreamPage.verifyAudioRecordingState(true);
    }

    @When("người dùng nhấn lại nút Tap to Talk")
    public void stopTalking() {
        livestreamPage.tapToTalk();
    }

    @Then("hệ thống dừng thu âm")
    public void audioRecordingStopped() {
        livestreamPage.verifyAudioRecordingState(false);
    }

    @Then("trạng thái Tap to Talk trở về chờ")
    public void tapToTalkIdle() {
        livestreamPage.verifyTapToTalkIdleState();
    }
}
