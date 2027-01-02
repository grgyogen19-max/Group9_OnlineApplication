
package model;

public class LiveChatModel {

    public String getAnswer(String question) {

        if (question == null || question.trim().isEmpty()) {
            return "Please enter your question.";
        }

        question = question.toLowerCase().trim();

        if (question.contains("hello") || question.contains("hi")) {
            return "Hello! Welcome to NexaCart. How can I help you?";
        }

        if (question.contains("order")) {
            return "You can check your orders in the Order History section.";
        }

        if (question.contains("delivery") || question.contains("shipping")) {
            return "You can track your delivery from Order Tracking.";
        }

        if (question.contains("payment")) {
            return "NexaCart provides payment options on the Payment Methods page.";
        }

        if (question.contains("refund") || question.contains("return")) {
            return "Please visit the Returns and Refunds section for assistance.";
        }

        if (question.contains("password") || question.contains("login")) {
            return "You can reset your password using Forgot Password.";
        }

        if (question.contains("product")) {
            return "Please visit our product section to explore available products.";
        }

        if (question.contains("thank")) {
            return "You're welcome! Thank you for shopping with NexaCart.";
        }

        return "Thank you for contacting NexaCart. Please contact Help & Support for further assistance.";
    }
}
