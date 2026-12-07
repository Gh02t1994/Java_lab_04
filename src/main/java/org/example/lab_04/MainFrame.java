package org.example.lab_04;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import org.example.lab_04.buildings.Building;
import org.example.lab_04.command.Command;
import org.example.lab_04.command.Parser;
import org.example.lab_04.engine.GameCond;
import org.example.lab_04.engine.GameEngine;
import org.example.lab_04.script.GameScript;
import org.example.lab_04.subsribers.ConsoleLog;
import org.example.lab_04.units.Archer;
import org.example.lab_04.units.Unit;

import java.io.IOException;
import java.util.Map;

public class MainFrame implements IObserver {
    @FXML
    GridPane allCommands;
    @FXML
    Label statusLabel;
    @FXML
    Label turnLabel;
    @FXML
    Label mostPopularLabel;
    @FXML
    Label commandsStatsLabel;
    @FXML
    Label unitsLabel;
    @FXML
    Label attackLabel;
    @FXML
    Pane map;

    int cell = 40;

    Model model;
    Parser parser = new Parser();
    GameEngine engine;
    int currentIndex = 0;

    @FXML
    public void initialize() {
        model = BModel.build();

        engine = new GameEngine();
        engine.getCondition().getEventManager().subscribe(new ConsoleLog());
        currentIndex = 0;

        model.addObserver(this);

        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(map.widthProperty());
        clip.heightProperty().bind(map.heightProperty());
        map.setClip(clip);
    }

    @FXML
    void addCommand() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    MainFrame.class.getResource("AddCommandFrame.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Добавить команду");
            stage.showAndWait();

            AddCommandFrameController frame = loader.getController();
            String text = frame.getText();

            model.addCommand(text);
        } catch (Exception e) {
            showError("Ошибка: " + e.getMessage());
        }
    }

    @FXML
    void nextStep() {
        GameScript script = model.getGameScript();
        if (currentIndex >= script.size()) {
            System.out.println("Скрипт выполнен");
            return;
        }
        try {
            engine.exec(script.get(currentIndex));
        } catch (Exception e) {
            showError("Ошибка: " + e.getMessage());
        }
        currentIndex++;
        event(model);
    }

    @FXML
    void resetGame() {
        initialize();
        event(model);
    }

    @Override
    public void event(Model model) {
        allCommands.getChildren().clear();
        int index = 0;
        for (Command command : model.getGameScript()) {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    MainFrame.class.getResource("ViewCommand.fxml"));
            try {
                AnchorPane pane = fxmlLoader.load();
                CommandController pc = fxmlLoader.getController();
                pc.setCommand(command);
                pc.setCurrent(index == currentIndex);
                allCommands.addColumn(0, pane);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            index++;
        }
        showStats(model);
        showStatus();
        showMap();
    }

    void showStatus() {
        if (engine.getCondition().isStarted()) {
            statusLabel.setText("Статус: В игре");
        } else {
            statusLabel.setText("Статус: Не начата");
        }
        turnLabel.setText("Ход: " + engine.getCondition().getCurrentPlayer());
    }

    void showStats(Model model) {
        mostPopularLabel.setText(model.getMostPopular());
        commandsStatsLabel.setText(model.getCommandsStats());
        unitsLabel.setText(model.getUnits());
        if (model.hasAttack()) {
            attackLabel.setText("Да");
        } else {
            attackLabel.setText("Нет");
        }
    }

    void showError(String message) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    MainFrame.class.getResource("ErrorFrame.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Ошибка");

            ErrorFrameController frame = loader.getController();
            frame.setText(message);

            stage.showAndWait();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    void showMap() {
        map.getChildren().clear();
        GameCond condition = engine.getCondition();
        if (condition.getMap() == null) {
            return;
        }
        int width = condition.getMap().getWidth();
        int height = condition.getMap().getHeight();

        for (int x = 1; x <= width; x++) {
            Label label = new Label("" + x);
            label.setLayoutX(x * cell + 20);
            label.setLayoutY(15);
            map.getChildren().add(label);
        }
        for (int y = 1; y <= height; y++) {
            Label label = new Label("" + y);
            label.setLayoutX(20);
            label.setLayoutY(y * cell + 15);
            map.getChildren().add(label);
        }

        for (int y = 1; y <= height; y++) {
            for (int x = 1; x <= width; x++) {
                Rectangle rect = new Rectangle(cell, cell);
                rect.setLayoutX(x * cell);
                rect.setLayoutY(y * cell);
                rect.setFill(Color.ALICEBLUE);
                rect.setStroke(Color.LIGHTGRAY);
                map.getChildren().add(rect);
            }
        }

        for (Building building : condition.getBuildings()) {
            Rectangle rect = new Rectangle(cell - 4, cell - 4);
            rect.setLayoutX(building.getX() * cell + 2);
            rect.setLayoutY(building.getY() * cell + 2);
            rect.setFill(Color.SADDLEBROWN);
            map.getChildren().add(rect);

            Label label = new Label("Barr");
            label.setTextFill(Color.WHITE);
            label.setLayoutX(building.getX() * cell + 12);
            label.setLayoutY(building.getY() * cell + 15);
            map.getChildren().add(label);
        }

        int number = 0;
        for (Unit unit : condition.getUnits()) {
            number++;
            if (unit.getHealth() <= 0) {
                continue;
            }
            Circle circle = new Circle(cell / 2 - 2);
            circle.setLayoutX(unit.getX() * cell + cell / 2);
            circle.setLayoutY(unit.getY() * cell + cell / 2);

            String type;
            if (unit instanceof Archer) {
                circle.setFill(Color.FIREBRICK);
                type = "A";
            } else {
                circle.setFill(Color.STEELBLUE);
                type = "W";
            }
            map.getChildren().add(circle);

            Label label = new Label(type + " (" + number + ")");
            label.setTextFill(Color.WHITE);
            label.setLayoutX(unit.getX() * cell + 10);
            label.setLayoutY(unit.getY() * cell + 15);
            map.getChildren().add(label);
        }
    }
}
