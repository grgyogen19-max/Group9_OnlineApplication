package model;

public class ChangePasswordModel {

    private String currentPassword;
    private String newPassword;
    private String errorMessage;

    public ChangePasswordModel() {
    }

    public String getCurrentPassword() {
        return currentPassword;
    }

    public void setCurrentPassword(String currentPassword) {
        this.currentPassword = currentPassword;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public void clear() {
        currentPassword = null;
        newPassword = null;
        errorMessage = null;
    }
}