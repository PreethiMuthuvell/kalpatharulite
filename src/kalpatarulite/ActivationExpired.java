package kalpatarulite;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ActivationExpired {

    @FXML
    private Label lbl_error;

    @FXML
    private Button activate;

    @FXML
    void activate(ActionEvent event) {
        Platform.exit();
    }

    public void initVariable(String content) {
        lbl_error.setText("");
        lbl_error.setText(content);
    }

}
