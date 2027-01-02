package model;

public class ContinueWithGoogleModel {

    private String email;

    public ContinueWithGoogleModel() {
    }

    public ContinueWithGoogleModel(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isValidGmail() {

        return email != null
                && email.matches(
                        "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$");
    }

    public void clear() {
        email = null;
    }
}