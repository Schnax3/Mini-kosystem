package dev.sample.desktop;

import dev.sample.core.CryptoUtils;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class DesktopApp extends Application {
    private final ObservableList<String> tasks = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        TextField input = new TextField();
        input.setPromptText("Neue Aufgabe...");
        Button add = new Button("Add");
        Button hash = new Button("Hash");
        ListView<String> list = new ListView<>(tasks);

        add.setOnAction(e -> {
            if (!input.getText().isBlank()) {
                tasks.add(input.getText());
                input.clear();
            }
        });

        hash.setOnAction(e -> {
            if (!list.getItems().isEmpty()) {
                String last = list.getItems().get(list.getItems().size()-1);
                String h = CryptoUtils.sha256(last);
                Alert a = new Alert(Alert.AlertType.INFORMATION, "SHA-256: " + h, ButtonType.OK);
                a.setHeaderText("Hash der letzten Aufgabe");
                a.showAndWait();
            }
        });

        HBox controls = new HBox(10, input, add, hash);
        controls.setPadding(new Insets(10));
        VBox root = new VBox(10, controls, list);
        root.setPadding(new Insets(10));
        Scene scene = new Scene(root, 520, 380);
        stage.setTitle("Complicated Desktop (JavaFX)");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
