package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

public class EmploymentForm extends GridPane {
    private final TextField tfName = new TextField();
    private final TextField tfEmail = new TextField();
    private final TextField tfPosition = new TextField();
    private final TextArea  taComments = new TextArea();
    private final TextArea  taOutput   = new TextArea();

    public EmploymentForm() {
        setPadding(new Insets(12));
        setHgap(8);
        setVgap(10);
        setAlignment(Pos.TOP_LEFT);
        setStyle("-fx-border-color: red;");

        add(new Label("Name:"), 0, 0);   add(tfName, 1, 0);
        add(new Label("Email:"), 0, 1);  add(tfEmail, 1, 1);
        add(new Label("Position:"), 0, 2); add(tfPosition, 1, 2);
        add(new Label("Comments:"), 0, 3); add(taComments, 1, 3);

        Button btnSend   = new Button("Send Application");
        Button btnInsert = new Button("Submit");
        Button btnRead   = new Button("Read");
        HBox buttons = new HBox(10, btnSend, btnInsert, btnRead);
        add(buttons, 1, 4);

        taOutput.setEditable(false);
        taOutput.setPrefRowCount(10);
        add(taOutput, 0, 5, 2, 1);

        // Required console message
        btnSend.setOnAction(e -> System.out.println("Application Sent"));

        // DB actions
        btnInsert.setOnAction(e -> {
            boolean ok = DB.insert(
                    tfName.getText().trim(),
                    tfEmail.getText().trim(),
                    tfPosition.getText().trim(),
                    taComments.getText().trim()
            );
            new Alert(ok ? Alert.AlertType.INFORMATION : Alert.AlertType.ERROR,
                    ok ? "Record Inserted" : "Insert failed (see console)").showAndWait();
        });

        btnRead.setOnAction(e -> taOutput.setText(DB.readAll()));
    }
}
