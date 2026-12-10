package VillagePereNoel.ui;

import java.util.List;

import VillagePereNoel.Characters.Character;
import VillagePereNoel.buildings.Building;
import VillagePereNoel.buildings.ClockTower;
import VillagePereNoel.buildings.SantaClausHouse;
import VillagePereNoel.village.SantaClaus;
import VillagePereNoel.village.SantaVillage;
import VillagePereNoel.village.SantaVillageSimulation;
import VillagePereNoel.village.SantaVillageSimulation.Outcome;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.util.Duration;
import java.util.List;

public class MainController {

    private static final double TURN_SECONDS = 10.0;

    @FXML
    private Label statusLabel;
    @FXML
    private Label buildingInfo;
    @FXML
    private Label messageLabel;
    @FXML
    private ComboBox<Character> characterBox;
    @FXML
    private ComboBox<Building> destinationBox;

    private SantaVillage village;
    private SantaVillageSimulation simulation;
    private Timeline clock;
    private Building currentBuilding;
    private int turn;
    private Outcome outcome;

    public void startSimulation(SantaVillage village, SantaVillageSimulation simulation) {
        this.village = village;
        this.simulation = simulation;
        this.currentBuilding = SantaClausHouse.getInstance();
        this.turn = 0;
        this.outcome = null;
        fillChoices();

        refresh();

        clock = new Timeline(new KeyFrame(Duration.seconds(TURN_SECONDS), event -> nextTurn()));
        clock.setCycleCount(Timeline.INDEFINITE);
        clock.play();
    }

    public void stopSimulation() {
        if (clock != null) {
            clock.stop();
        }
    }

    private void nextTurn() {
        turn++;
        simulation.runTurn(village);

        outcome = simulation.evaluate(village);
        if (outcome == null && turn >= SantaVillageSimulation.MAX_TURNS) {
            outcome = Outcome.LOST;
        }
        if (outcome != null) {
            clock.stop();
        }
        refresh();
    }

    private void refresh() {
        statusLabel.setText(buildStatus());
        buildingInfo.setText(buildBuildingInfo());
    }

    private String buildStatus() {
        String text = "Tour " + turn + "/" + SantaVillageSimulation.MAX_TURNS
                + " | " + ClockTower.getInstance().getTime()
                + " | personnages : " + village.getCharacterCount()
                + " | actions : " + village.getSantaClaus().getActionsLeft()
                + "/" + SantaClaus.MAX_ACTIONS_PER_TURN
                + "\nMagie totale : " + village.getTotalMagic()
                + " | moyenne : " + simulation.getAverageMagic(village)
                + " (victoire à " + SantaVillageSimulation.WIN_AVERAGE_MAGIC
                + ", défaite à " + SantaVillageSimulation.LOSE_AVERAGE_MAGIC + ")";
                
        if (outcome == Outcome.WON) {
            text += "\nVictoire ! La tournée du Père Noël peut commencer !";
        } else if (outcome == Outcome.LOST) {
            text += "\nDéfaite... Noël est compromis.";
        }
        return text;
    }

    private String buildBuildingInfo() {
        StringBuilder text = new StringBuilder(currentBuilding.toString());
        for (Character c : currentBuilding.getPresentCharacters()) {
            text.append("\n").append(c);
        }
        return text.toString();
    }

    private void show(Building building) {
        currentBuilding = building;
        fillChoices();
        refresh();
    }

    private void fillChoices() {
        characterBox.getItems().setAll(currentBuilding.getPresentCharacters());
        destinationBox.getItems().setAll(village.getBuildings());
    }

    @FXML
    private void cleanCurrent() {
        try {
            village.getSantaClaus().requestMaintenance(currentBuilding);
            messageLabel.setText(currentBuilding.getName() + " a été nettoyé.");
        } catch (Exception e) {
            messageLabel.setText("Impossible : " + e.getMessage());
        }
        refresh();
    }

    @FXML
    private void transfer() {
        Character character = characterBox.getValue();
        Building destination = destinationBox.getValue();
        if (character == null || destination == null) {
            messageLabel.setText("Choisissez un personnage et une destination.");
            return;
        }
        try {
            village.getSantaClaus().transfer(character, currentBuilding, destination);
            messageLabel.setText(character.getName() + " est maintenant dans " + destination.getName() + ".");
        } catch (Exception e) {
            messageLabel.setText("Impossible : " + e.getMessage());
        }
        fillChoices();
        refresh();
    }

    @FXML
    private void showClockTower() {
        show(ClockTower.getInstance());
    }

    @FXML
    private void showSantaHouse() {
        show(SantaClausHouse.getInstance());
    }

    @FXML
    private void showPrevious() {
        shift(-1);
    }

    @FXML
    private void showNext() {
        shift(1);
    }

    @FXML
    private void restart() {
        stopSimulation();
        startSimulation(SantaVillage.createDefault(), new SantaVillageSimulation());
        messageLabel.setText("");
    }

    private void shift(int step) {
        List<Building> buildings = village.getBuildings();
        int index = buildings.indexOf(currentBuilding);
        show(buildings.get(Math.floorMod(index + step, buildings.size())));
    }
}