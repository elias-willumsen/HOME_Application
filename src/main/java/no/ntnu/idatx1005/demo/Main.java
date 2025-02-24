package no.ntnu.idatx1005.demo;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.logging.Logger;

public class Main extends Application {

  private static final Logger logger = Logger.getLogger(Main.class.getName());

  public static void main(String[] args) {
    logger.info("Starting application");
    launch(args);
  }

  @Override
  public void start(Stage primaryStage) throws Exception {
    logger.info("Starting JavaFX application");

    FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Home.fxml"));
    Parent root = loader.load();

    Scene scene = new Scene(root, 800, 600);
    primaryStage.setTitle("H.O.M.E. Project");
    primaryStage.setScene(scene);
    primaryStage.show();
  }
}