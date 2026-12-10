package VillagePereNoel.ui;

import VillagePereNoel.buildings.Building;
import VillagePereNoel.buildings.ClockTower;
import VillagePereNoel.buildings.SantaClausHouse;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    private Label buildingInfo;

    private Building currentBuilding;

    @FXML
    private void initialize() {
        currentBuilding = SantaClausHouse.getInstance();
        refresh();
    }

    private void refresh() {
        buildingInfo.setText(currentBuilding.toString());
    }

    @FXML
    private void showClockTower() {
        currentBuilding = ClockTower.getInstance();
        refresh();
    }

    @FXML
    private void showSantaHouse() {
        currentBuilding = SantaClausHouse.getInstance();
        refresh();
    }

    @FXML
    private void showPrevious(){

    }
    @FXML
    private void showNext(){
        
    }
}