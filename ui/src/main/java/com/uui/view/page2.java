package com.uui.view;

import javafx.event.EventHandler;

import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class page2 {
    Scene page2Scene;Scene page3Scene,buttonScene;
    
    Stage page2Stage;
    
    public void setPage2Scene(Scene page2Scene) {
        this.page2Scene = page2Scene;
    }
    public void setPage2Stage(Stage page2Stage) {
        this.page2Stage = page2Stage;
    }
     public VBox createScene(Runnable back){
   Text text = new Text("Welcome to Homepage " + page1.user);
    Button backButton = new Button("Back to Login Page");
    backButton.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent event) {
            back.run();
        }
    });
    text.setFont(new Font(50));
Button bt2 = new Button("Explore Page");
bt2.setOnAction(new EventHandler<ActionEvent>() {

    @Override
    public void handle(ActionEvent arg0) {
     initialize();
            page2Stage.setScene(page3Scene);
    }
    
});
 backButton.setMaxWidth(200);
       backButton.setMaxHeight(100);
 bt2.setMaxWidth(200);
       bt2.setMaxHeight(100);
    VBox vbox = new VBox(10, text, backButton,bt2);
    vbox.setStyle("-fx-padding: 20; -fx-alignment: center; -fx-background-color: lightblue");
    return vbox;
    }
    private void initialize() {
        page3 page = new page3();
        page.setPage3Stage(page2Stage);
        page3Scene = new Scene(page.createScene(this::handle), 1000, 800);
        page.setPage3Scene(page3Scene);
        page2Stage.setTitle("Login Page");
        
    }
    private void handle(){
        page2Stage.setScene(page2Scene);
    }
}
