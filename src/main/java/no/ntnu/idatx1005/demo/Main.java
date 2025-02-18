package no.ntnu.idatx1005.demo;

import javafx.application.Application;
import no.ntnu.idatx1005.demo.utils.ViewManager;
import no.ntnu.idatx1005.demo.view.MyWindow;

import java.util.logging.Logger;

/**
 * Use this class to start the application
 * @author nilstes
 */
public class Main extends Application {

    private static Logger logger = Logger.getLogger(Main.class.getName());
    /**
     * Main method for my application
     */
    public static void main(String[] args) throws Exception {
        logger.info("Starting application");
        launch(args);
   }

    @Override
    public void start(javafx.stage.Stage primaryStage) throws Exception {
        Logger.getLogger(Main.class.getName()).info("Starting JavaFX application");
        ViewManager viewManager = new ViewManager(primaryStage);

        MyWindow window = new MyWindow("The Window");
        window.setVisible(true);
    }
}
