package no.ntnu.idatx1005.demo.views;

import javafx.scene.layout.VBox;

import javax.swing.text.View;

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
}
