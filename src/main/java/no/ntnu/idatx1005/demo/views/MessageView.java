package no.ntnu.idatx1005.demo.views;

import javafx.scene.layout.VBox;
import no.ntnu.idatx1005.demo.data.Message;

import javax.swing.text.View;
import java.util.ArrayList;
import java.util.List;

public class MessageView {

    private final ViewManager viewManager;

    /**
     * Constructor for the MessageView class.
     *
     * @param viewManager The view manager to use.
     */
    MessageView(ViewManager viewManager) {
        this.viewManager = viewManager;
    }


    /**
     * Creates the message view layout.
     *
     * @return A new VBox containing the message view layout.
     */
    public VBox createMessageView() {
        VBox root = new VBox(10);
        root.getStyleClass().add("message-view-root");




        return root;
    }

    /**
     * Sends a message
     *
     * @param message The message to send
     * @param user The user that sends the message
     */
    public void sendMessage(String message, String user) {

    }

    /**
     * Get all the messages
     */
    public List<Message> getMessages() {
        ArrayList<Message> messages = new ArrayList<>();

        return messages;
    }
}
