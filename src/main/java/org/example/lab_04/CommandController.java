package org.example.lab_04;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

import org.example.lab_04.command.Command;

public class CommandController {

    @FXML
    Label commandLabel;

    Model model = BModel.build();
    Command command;

    public void setCommand(Command command) {
        this.command = command;
        commandLabel.setText(command.getName() + " " + String.join(" ", command.getArguments()));
    }

    @FXML
    void deleteCommand() {
        model.removeCommand(command);
    }

    @FXML
    void raiseCommand() {
        model.raiseCommand(command);
    }

    @FXML
    void lowerCommand() {
        model.lowerCommand(command);
    }

    @FXML
    Label currentLabel;

    public void setCurrent(boolean current) {
        currentLabel.setVisible(current);
    }
}
