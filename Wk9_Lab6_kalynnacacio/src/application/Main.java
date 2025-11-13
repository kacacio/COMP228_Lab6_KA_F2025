package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage stage) {
        BorderPane pane = new BorderPane();
        pane.setTop(new TopBox());
        pane.setBottom(new BottomBox());
        pane.setCenter(new EmploymentForm());   // center = form

        Scene scene = new Scene(pane, 720, 640);
        stage.setTitle("ShowBorderPane");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) { launch(args); }
}
