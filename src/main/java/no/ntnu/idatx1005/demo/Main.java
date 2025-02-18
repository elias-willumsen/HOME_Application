package no.ntnu.idatx1005.demo;

import javafx.application.Application;
import no.ntnu.idatx1005.demo.view.MyWindow;

/**
 * Use this class to start the application
 * @author nilstes
 */
public class Main extends Application {

    /**
     * Main method for my application
     */
    public static void main(String[] args) throws Exception {
        launch(args);
   }

    @Override
    public void start(javafx.stage.Stage primaryStage) throws Exception {


        MyWindow window = new MyWindow("The Window");
        window.setVisible(true);
    }
}
