package application;

import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class TopBox extends HBox {
    public TopBox() {
        setAlignment(Pos.CENTER);
        setStyle("-fx-border-color: red;");
        ImageView img = new ImageView(new Image(
            "https://upload.wikimedia.org/wikipedia/commons/1/12/Book_icon_2.png"
        ));
        img.setFitHeight(80);
        img.setPreserveRatio(true);
        getChildren().add(img);
    }
}
