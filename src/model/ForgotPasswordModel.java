package model;

public class ForgotPasswordModel {

    private String email;
    private String phone;
    private String newPassword;
    private String confirmPassword;

    public ForgotPasswordModel() {
    }

    public ForgotPasswordModel(
            String email,
            String phone,
            String newPassword,
            String confirmPassword) {

        this.email = email;
        this.phone = phone;
        this.newPassword = newPassword;
        this.confirmPassword = confirmPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
}