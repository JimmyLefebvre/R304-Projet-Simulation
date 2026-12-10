package VillagePereNoel.ui;

import java.io.IOException;

import VillagePereNoel.village.SantaVillage;
import VillagePereNoel.village.SantaVillageSimulation;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
    private MainController controller;
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("main.fxml"));
        Parent root = loader.load();
        controller = loader.getController();
        controller.startSimulation(SantaVillage.createDefault(), new SantaVillageSimulation());
        stage.setTitle("Village du Père Noël");
        stage.setScene(new Scene(root));
        stage.show();
    }
    @Override
    public void stop() {
        if (controller != null) {
            controller.stopSimulation();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}