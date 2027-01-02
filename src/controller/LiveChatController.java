
package controller;

import model.LiveChatModel;
import model.User;
import model.UserSession;
import view.Livechat_S;
import view.Settingforuser;

import javax.swing.JOptionPane;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class LiveChatController {

    private final Livechat_S view;
    private final LiveChatModel model;

    public LiveChatController(Livechat_S view) {

        this.view = view;
        this.model = new LiveChatModel();

        // Display automatic welcome message
        User user = UserSession.getCurrentUser();

        if (user != null) {
            view.displayWelcome(user.getFullName());
        } else {
            view.displayWelcome("Customer");
        }

        // Send button
        view.getSendButton().addActionListener(e -> sendMessage());

        // Press Enter to send
        view.getMessageInputField().addKeyListener(
            new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {

                    if (e.getKeyCode() == KeyEvent.VK_ENTER
                            && !e.isShiftDown()) {

                        e.consume();
                        sendMessage();
                    }
                }
            }
        );

        // Back button
        view.getBackButton().addActionListener(e -> goBack());
    }

    private void sendMessage() {

        String message = view.getMessage();

        if (message.isEmpty()) {
            JOptionPane.showMessageDialog(
                view,
                "Please enter your question."
            );
            return;
        }

        // Generate automatic answer
        String answer = model.getAnswer(message);

        // Add question and answer to conversation history
        view.appendConversation(message, answer);

        // Clear input for the next question
        view.clearMessage();
    }

    private void goBack() {

        new Settingforuser().setVisible(true);
        view.dispose();
    }
}
