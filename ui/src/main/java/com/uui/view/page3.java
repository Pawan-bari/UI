package com.uui.view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class page3 {
    public void setPage3Scene(Scene page3Scene) {
        this.page3Scene = page3Scene;
    }
    public void setPage3Stage(Stage page3Stage) {
        this.page3Stage = page3Stage;
    }
    Scene page3Scene;
    Stage page3Stage;

     public VBox createScene(Runnable back){
   Text text = new Text("Welcome to Explore Page");
   text.setFont(new Font(50));
    Button backButton = new Button("Back");
    backButton.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent event) {
            back.run();
        }
    });
    backButton.setMaxHeight(200);
    backButton.setMaxWidth(200);
    VBox vbox = new VBox(10, text, backButton);
    vbox.setSpacing(50);
    vbox.setStyle("-fx-padding: 20; -fx-alignment: center; -fx-background-color: lightblue;");
    return vbox;
}
}
