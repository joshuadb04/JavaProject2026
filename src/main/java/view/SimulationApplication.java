package view;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class SimulationApplication extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws Exception {
        primaryStage = stage;

        showSettingsScene();

        stage.setTitle("Supermarket Simulation");
        stage.show();
    }

    public static void showSettingsScene() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    SimulationApplication.class.getResource("/settings_view.fxml")
            );

            Parent root = loader.load();
            primaryStage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void showSimulationScene() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    SimulationApplication.class.getResource("/simulator_view.fxml")
            );

            Parent root = loader.load();
            primaryStage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}