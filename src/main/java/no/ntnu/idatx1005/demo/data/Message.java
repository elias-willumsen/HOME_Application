package no.ntnu.idatx1005.demo.data;

import java.util.Date;

public class Message {

    private String username;
    private String messageText;
    private Date sentAt;

    /**
     * Constructor for the Message class.
     *
     * @param username The username of the message sender.
     * @param messageText The text of the message.
     * @param sentAt The date and time the message was sent.
     */
    public Message(String username, String messageText, Date sentAt) {
        this.username = username;
        this.messageText = messageText;
        this.sentAt = sentAt;
    }

    /**
     * Gets the username of the message sender.
     *
     * @return The username of the message sender.
     */
    public String getUsername() {
        return username;
    }

    /**
     * Gets the text of the message.
     *
     * @return The text of the message.
     */
    public String getMessageText() {
        return messageText;
    }

    /**
     * Gets the date and time the message was sent.
     *
     * @return The date and time the message was sent.
     */
    public Date getSentAt() {
        return sentAt;
    }

    /**
     * Sets the username of the message sender.
     *
     * @param username The username of the message sender.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Sets the text of the message.
     *
     * @param messageText The text of the message.
     */
    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }

    /**
     * Sets the date and time the message was sent.
     *
     * @param sentAt The date and time the message was sent.
     */
    public void setSentAt(Date sentAt) {
        this.sentAt = sentAt;
    }

}
