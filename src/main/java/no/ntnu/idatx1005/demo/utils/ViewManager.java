package no.ntnu.idatx1005.demo.utils;

import java.util.HashMap;
import java.util.Map;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ViewManager {
    private final Stage stage;
    private final Map<Route, Scene> views = new HashMap<>();

    public ViewManager(Stage stage) {
        this.stage = stage;
    }

    public void addView(Route route, Scene view) {
        views.put(route, view);
    }

    public void removeView(Route route) {
        views.remove(route);
    }

    public void setView(Route route) {
        Scene scene = views.get(route);
        if (scene != null) {
            stage.setScene(scene);
            stage.setTitle("H.O.M.E - " + route.toString());
        } else {
            throw new IllegalArgumentException("View not found for route: " + route);
        }
    }

    public Route getCurrentView() {
        Scene currentScene = stage.getScene();
        for (Map.Entry<Route, Scene> entry : views.entrySet()) {
            if (entry.getValue().equals(currentScene)) {
                return entry.getKey();
            }
        }
        return null;
    }
}