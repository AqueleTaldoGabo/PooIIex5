package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
public class Main extends Application {
    private Button btn1;
    private Button btn2;
    private Button btn3;
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Vbox");
        VBox vbox = new VBox();
        vbox.setAlignment(Pos.BASELINE_CENTER);
        vbox.setSpacing(10);
        btn1 = new Button("1º Botao");
        btn2 = new Button("2º Botao");
        btn3 = new Button("3º Botao");
        Region spacer = new Region();
        spacer.setPadding(new Insets(10));
        vbox.getChildren().addAll(btn1, btn2, spacer, btn3);
        vbox.setPadding(new Insets(10));
        VBox.setVgrow(spacer, Priority.ALWAYS);
        Scene scene = new Scene(vbox, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}