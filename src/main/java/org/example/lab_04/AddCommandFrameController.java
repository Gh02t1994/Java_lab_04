package org.example.lab_04;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddCommandFrameController {
    @FXML
    TextField command_str;

    String text;

    public String getText() {
        return text;
    }

    @FXML
    void ok() {
        text = command_str.getText();
        Stage stage = (Stage) command_str.getScene().getWindow();
        stage.close();
    }
}
