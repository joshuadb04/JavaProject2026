package view;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

public class SimulationApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/simulator_view.fxml")
        );

        Parent root = fxmlLoader.load();

        Scene scene = new Scene(root);
        stage.setTitle("Supermarket Simulation");
        stage.setScene(scene);
        stage.show();
    }
}