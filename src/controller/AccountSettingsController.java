package controller;

import dao.UserDAO;
import model.User;
import model.UserSession;
import view.Accountsettingforuserbutton_S;
import view.Settingforuser;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class AccountSettingsController {

    private final Accountsettingforuserbutton_S view;
    private final UserDAO userDAO;

    private int currentUserId;

    public AccountSettingsController(
            Accountsettingforuserbutton_S view) {

        this.view = view;
        this.userDAO = new UserDAO();

        loadAccountDetails();

        view.getChangePhotoButton().addActionListener(
                e -> chooseProfilePhoto()
        );

        view.getSaveChangesButton().addActionListener(
                e -> saveChanges()
        );

        view.getCancelButton().addActionListener(
                e -> cancelChanges()
        );

        view.getBackButton().addActionListener(
                e -> goBack()
        );
    }

    private void loadAccountDetails() {

        User currentUser = UserSession.getCurrentUser();

        if (currentUser == null) {

            showError(
                    "No user is currently logged in!",
                    "Account Settings Error"
            );

            return;
        }

        User user = userDAO.getUserProfile(currentUser.getId());

        if (user == null) {

            showError(
                    "Unable to load account information!",
                    "Account Settings Error"
            );

            return;
        }

        UserSession.setCurrentUser(user);

        currentUserId = user.getId();

        view.setFullName(user.getFullName());
        view.setEmail(user.getEmail());
        view.setPhone(user.getPhone());
        view.setDeliveryAddress(user.getDeliveryAddress());

        view.setCustomerName(user.getFullName());

        byte[] photoData =
                userDAO.getProfilePicture(currentUserId);

        if (photoData != null && photoData.length > 0) {

            displayPhoto(photoData);

        } else {

            view.showNoProfilePhoto();
        }
    }

    private void saveChanges() {

        User currentUser = UserSession.getCurrentUser();

        if (currentUser == null) {

            showError(
                    "Please log in first!",
                    "Update Failed"
            );

            return;
        }

        String fullName = view.getFullName().trim();
        String email = view.getEmail().trim().toLowerCase();
        String phone = view.getPhone().trim();
        String deliveryAddress =
                view.getDeliveryAddress().trim();

        String validationError = validateProfile(
                fullName,
                email,
                phone,
                deliveryAddress
        );

        if (validationError != null) {

            showError(validationError, "Update Failed");
            return;
        }

        boolean updated = userDAO.updateUserProfile(
                currentUser.getId(),
                fullName,
                email,
                phone,
                deliveryAddress
        );

        if (!updated) {

            showError(
                    "Profile update failed. Email may already be in use "
                    + "or a database error occurred!",
                    "Update Failed"
            );

            return;
        }

        currentUser.setFullName(fullName);
        currentUser.setEmail(email);
        currentUser.setPhone(phone);
        currentUser.setDeliveryAddress(deliveryAddress);

        UserSession.setCurrentUser(currentUser);

        JOptionPane.showMessageDialog(
                view,
                "Account details updated successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );

        loadAccountDetails();
    }

    private String validateProfile(
            String fullName,
            String email,
            String phone,
            String deliveryAddress) {

        if (fullName.isEmpty()
                || email.isEmpty()
                || phone.isEmpty()
                || deliveryAddress.isEmpty()) {

            return "Please fill in all profile fields!";
        }

        if (!fullName.matches("[a-zA-Z ]+")) {

            return "Name must contain only letters and spaces!";
        }

        if (!email.matches(
                "^[A-Za-z0-9._%+-]+@gmail\\.com$")) {

            return "Please enter a valid Gmail address!";
        }

        String digits = phone.replaceAll("[^0-9]", "");

        if (digits.startsWith("977") && digits.length() == 13) {
            digits = digits.substring(3);
        }

        if (!digits.matches("[0-9]{10}")) {

            return "Please enter a valid 10-digit phone number!";
        }

        return null;
    }

    private void cancelChanges() {

        loadAccountDetails();

        JOptionPane.showMessageDialog(
                view,
                "Changes cancelled."
        );
    }

    private void chooseProfilePhoto() {

        if (currentUserId <= 0) {

            showError(
                    "Please log in first!",
                    "Account Settings Error"
            );

            return;
        }

        JFileChooser chooser = new JFileChooser();

        chooser.setDialogTitle(
                "Choose Profile Picture"
        );

        chooser.setFileFilter(
                new FileNameExtensionFilter(
                        "Image Files (JPG, JPEG, PNG)",
                        "jpg", "jpeg", "png"
                )
        );

        int result = chooser.showOpenDialog(view);

        if (result != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File selectedFile = chooser.getSelectedFile();

        try {

            BufferedImage image = ImageIO.read(selectedFile);

            if (image == null) {

                showError(
                        "Please select a valid image!",
                        "Invalid Image"
                );

                return;
            }

            byte[] imageData = convertImage(image);

            boolean saved = userDAO.saveProfilePicture(
                    currentUserId,
                    imageData
            );

            if (saved) {

                displayPhoto(imageData);

                JOptionPane.showMessageDialog(
                        view,
                        "Profile picture updated successfully!"
                );

            } else {

                showError(
                        "Unable to save profile picture!",
                        "Database Error"
                );
            }

        } catch (IOException e) {

            showError(
                    "Unable to read selected image: "
                    + e.getMessage(),
                    "Image Error"
            );
        }
    }

    private byte[] convertImage(BufferedImage original)
            throws IOException {

        int maxSize = 800;

        int originalWidth = original.getWidth();
        int originalHeight = original.getHeight();

        double scale = Math.min(
                1.0,
                (double) maxSize
                / Math.max(originalWidth, originalHeight)
        );

        int width = Math.max(
                1,
                (int) (originalWidth * scale)
        );

        int height = Math.max(
                1,
                (int) (originalHeight * scale)
        );

        Image resized = original.getScaledInstance(
                width,
                height,
                Image.SCALE_SMOOTH
        );

        BufferedImage outputImage = new BufferedImage(
                width,
                height,
                BufferedImage.TYPE_INT_RGB
        );

        java.awt.Graphics2D graphics =
                outputImage.createGraphics();

        graphics.drawImage(resized, 0, 0, null);
        graphics.dispose();

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        ImageIO.write(outputImage, "jpg", output);

        return output.toByteArray();
    }

    private void displayPhoto(byte[] imageData) {

        try {

            BufferedImage image = ImageIO.read(
                    new ByteArrayInputStream(imageData)
            );

            if (image == null) {

                view.showNoProfilePhoto();
                return;
            }

            int width = view.getPhotoWidth();
            int height = view.getPhotoHeight();

            Image resized = image.getScaledInstance(
                    width,
                    height,
                    Image.SCALE_SMOOTH
            );

            view.displayProfilePhoto(
                    new ImageIcon(resized)
            );

        } catch (IOException e) {

            System.out.println(
                    "Account Photo Error: " + e.getMessage()
            );
        }
    }

    private void goBack() {

        new Settingforuser().setVisible(true);
        view.dispose();
    }

    private void showError(String message, String title) {

        JOptionPane.showMessageDialog(
                view,
                message,
                title,
                JOptionPane.ERROR_MESSAGE
        );
    }
}