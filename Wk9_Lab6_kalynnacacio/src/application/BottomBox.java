package application;

import java.time.LocalDate;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class BottomBox extends HBox {
    public BottomBox() {
        setAlignment(Pos.CENTER);
        setStyle("-fx-border-color: red;");
        getChildren().add(new Label("Today's Date: " + LocalDate.now()));
    }
}
