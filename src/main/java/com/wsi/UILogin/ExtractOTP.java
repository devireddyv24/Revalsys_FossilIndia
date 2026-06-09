package com.wsi.UILogin;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExtractOTP {
    public static void main(String[] args) {
        // Sample HTML content
        String htmlContent = "<div>Dear <span style=\"background: #ffffff;\">Customer, </span>Please use the code mentioned below to complete verification process. 6514 <span style=\"text-indent: 36pt;\">This OTP will be valid for the current session only. </span></div><div>Thanks,</div><div>Team Fossil</div>";

        // Regular expression to match a 4-digit number
        String regex = "\\b\\d{4}\\b";

        // Compile the pattern
        Pattern pattern = Pattern.compile(regex);

        // Match the pattern against the HTML content
        Matcher matcher = pattern.matcher(htmlContent);

        // Extract and print the first 4-digit number found
        if (matcher.find()) {
            String otp = matcher.group();
            System.out.println("Extracted OTP: " + otp);
        } else {
            System.out.println("No OTP found.");
        }
    }
}

