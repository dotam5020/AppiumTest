package support.data;

import java.util.Random;

public class FailedCaseData {
    private static final String ERROR_PHONE_FORMAT = "The phone number format is wrong. Please try again.";
    private static final String ERROR_COUNTRY_CODE = "The phone number not belonging to the Vietnam country code is not support. Please try again.";
    private static final String ERROR_EMAIL_FORMAT = "The email format is wrong. Please try again.";

    private static final Random random = new Random();

    public static FailedInput generateRandomFailedInput() {
        int type = random.nextInt(3);
        return switch (type) {
            case 0 -> generateInvalidPhoneFormat();
            case 1 -> generateInvalidCountryCode();
            default -> generateInvalidEmailFormat();
        };
    }

    private static FailedInput generateInvalidPhoneFormat() {
        String[] wrongPhones = {"0123", "999", "08123456"};
        String input = wrongPhones[random.nextInt(wrongPhones.length)];
        return new FailedInput(input, ERROR_PHONE_FORMAT);
    }

    private static FailedInput generateInvalidCountryCode() {
        String[] foreignPhones = {"+12223334444", "+447911123456", "+818012345678", "+61234567890"};
        String input = foreignPhones[random.nextInt(foreignPhones.length)];
        return new FailedInput(input, ERROR_COUNTRY_CODE);
    }

    private static FailedInput generateInvalidEmailFormat() {
        String[] wrongEmails = {
                "09012abc", "abc@", "user@", "test@domain", "email#domain.com", "@gmail.com", "usergmail.com"
        };
        String input = wrongEmails[random.nextInt(wrongEmails.length)];
        return new FailedInput(input, ERROR_EMAIL_FORMAT);
    }

    public static FailedInput generateByErrorMessage(String expectedError) {
        return switch (expectedError) {
            case ERROR_PHONE_FORMAT -> generateInvalidPhoneFormat();
            case ERROR_COUNTRY_CODE -> generateInvalidCountryCode();
            case ERROR_EMAIL_FORMAT -> generateInvalidEmailFormat();
            default -> generateRandomFailedInput();
        };
    }

    public static class FailedInput {
        public final String input;
        public final String expectedError;

        public FailedInput(String input, String expectedError) {
            this.input = input;
            this.expectedError = expectedError;
        }

        @Override
        public String toString() {
            return "Intput: " + input + " |Expected: " + expectedError;
        }
    }
}
