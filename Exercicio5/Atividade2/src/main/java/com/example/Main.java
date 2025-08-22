package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.Button;

public class Main extends Application {
    private Button btn1;
    private Button btn2;
    private Button btn3;
    private Button btn4;
    private Button btn5;
    public static void main(String[] args) {
        launch(args);
    }
    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Borderpane");
        BorderPane borderpane = new BorderPane();
        btn1 = new Button("1º Botao");
        btn2 = new Button("2º Botao");
        btn3 = new Button("3º Botao");
        btn4 = new Button("4º Botao");
        btn5 = new Button("5º Botao");
        borderpane.setPadding(new Insets(10));
        BorderPane.setAlignment(btn1, Pos.TOP_CENTER);
        BorderPane.setAlignment(btn4, Pos.CENTER);
        BorderPane.setAlignment(btn5, Pos.BOTTOM_CENTER);
        borderpane.setTop(btn1);
        borderpane.setLeft(btn2);
        borderpane.setRight(btn3);
        borderpane.setCenter(btn4);
        borderpane.setBottom(btn5);
        Scene scene = new Scene(borderpane, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}