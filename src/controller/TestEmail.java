
package controller;

public class TestEmail {

    public static void main(String[] args) {

        boolean result = EmailService.sendOTP(
                "asah79049@gmail.com",
                "123456"
        );

        System.out.println("Email Result: " + result);
    }
}
