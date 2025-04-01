package no.ntnu.idatx1005.demo;

import javafx.application.Application;
import javafx.stage.Stage;
import no.ntnu.idatx1005.demo.data.DataProvider;
import no.ntnu.idatx1005.demo.views.ViewManager;
import no.ntnu.idatx1005.demo.views.Route;

import java.util.logging.Logger;

/**
 * The Main class is the entry point of the application.
 */
public class Main extends Application {
  private static final Logger logger = Logger.getLogger(Main.class.getName());

  @Override
  public void start(Stage primaryStage) {
    logger.info("Starting JavaFX application");

    // DataProvider.loadData();
    logger.info("Loaded data");

    primaryStage.setTitle("H.O.M.E");

    primaryStage.setMinWidth(800);
    primaryStage.setMinHeight(600);

    ViewManager viewManager = new ViewManager(primaryStage);
    viewManager.setView(Route.LOGIN);
    primaryStage.show();
  }

  public static void main(String[] args) {
    logger.info("Launching application");
    launch(args);
  }
}
