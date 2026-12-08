package org.example.lab_04;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ErrorFrameController {
    @FXML
    Label errorText;

    public void setText(String text) {
        errorText.setText(text);
    }

    @FXML
    void ok() {
        Stage stage = (Stage) errorText.getScene().getWindow();
        stage.close();
    }
}
