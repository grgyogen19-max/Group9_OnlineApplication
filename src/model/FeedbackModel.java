package model;

public class FeedbackModel {

    private String customerName;
    private String feedbackType;
    private String feedbackText;

    public FeedbackModel() {
    }

    public FeedbackModel(String customerName, String feedbackType, String feedbackText) {
        this.customerName = customerName;
        this.feedbackType = feedbackType;
        this.feedbackText = feedbackText;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getFeedbackType() {
        return feedbackType;
    }

    public void setFeedbackType(String feedbackType) {
        this.feedbackType = feedbackType;
    }

    public String getFeedbackText() {
        return feedbackText;
    }

    public void setFeedbackText(String feedbackText) {
        this.feedbackText = feedbackText;
    }

    public void clear() {
        customerName = null;
        feedbackType = null;
        feedbackText = null;
    }
}