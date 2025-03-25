package no.ntnu.idatx1005.demo.views.elements;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.text.SimpleDateFormat;
import java.util.Date;

public class MessageElement extends VBox {

    public MessageElement(String username, String messageText, Date sentAt) {
        Label usernameLabel = new Label(username);
        usernameLabel.getStyleClass().add("message-username");

        Label messageTextLabel = new Label(messageText);
        messageTextLabel.getStyleClass().add("message-text");

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm");
        Label sentAtLabel = new Label(dateFormat.format(sentAt));
        sentAtLabel.getStyleClass().add("message-sent-at");

        getChildren().addAll(usernameLabel, messageTextLabel, sentAtLabel);
        setSpacing(5);
        getStyleClass().add("message-element");
    }
}
