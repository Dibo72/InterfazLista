package org.example;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Label;

public class InterfazLista extends Application {
    @Override
    public void start(Stage stage){

        ComboBox<String> campo1 = new ComboBox<>();
        campo1.getItems().addAll("A","B","C");

        Label etiqueta = new Label();

        Button boton = new Button("Mostrar");
        boton.setOnAction(e -> {etiqueta.setText("Seleccionado: " + campo1.getValue());});

        VBox root = new VBox(10, campo1, boton, etiqueta);

        Scene scene = new Scene(root, 300, 200);

        stage.setScene(scene);
        stage.setTitle("Ejercicio 10");
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}