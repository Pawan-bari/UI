package com.uui.view;

import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class page1 extends Application {
     Scene page2Scene,buttonScene,page3Scene;
     Stage primaryStage,page2Stage;
     static String user;
     @Override
    public void start(Stage arg0) throws Exception {

       
        Image im = new Image("Images/image (1).jpg");
        ImageView iv = new ImageView(im);
        iv.setFitWidth(200);
        iv.setPreserveRatio(true);

        Text tx = new Text("Welcome to Core2Web");
        tx.setFont(new Font(50));
        Text tx1 = new Text("Username");
        tx1.setFont(new Font(30));
        TextField tf = new TextField();
        tf.setPromptText("username");
        tf.setMaxWidth(300);
        Text tx2 = new Text("Password");
        tx2.setFont(new Font(30));
        tx2.getTextAlignment();
        tx2.setTextAlignment(TextAlignment.LEFT);
        TextField tf1 = new TextField();
        tf1.setPromptText("password");
        tf1.setMaxWidth(
            300);
        Text text = new Text();




        
        Button bt1 = new Button("Login ");
        bt1.setOnAction(new EventHandler<ActionEvent>() {
        @Override
        public void handle(ActionEvent arg0) {
              if (tf.getText().equals("admin") && tf1.getText().equals("admin")) {
                    text.setText("Login successful");
                    user = tf.getText();
                    initialize();
            primaryStage.setScene(page2Scene);

                } else {
                    text.setText("Login failed");
                }   
            
        }
        
       });
       Button bt2 = new Button("Explore page");
       bt2.setOnAction(new EventHandler<ActionEvent>() {

        @Override
        public void handle(ActionEvent arg0) {
            initialize1();
            primaryStage.setScene(page3Scene);

        }
        
       });
       
       
       bt1.setMaxWidth(200);
       bt1.setMaxHeight(100);
       
       bt2.setMaxWidth(200);
       bt2.setMaxHeight(100);
       VBox vb1 = new VBox(tx1,tf); 
       vb1.setAlignment(Pos.BASELINE_CENTER);
       VBox vb2 = new VBox(vb1);
       vb2.setAlignment(Pos.CENTER_LEFT);


       VBox vb = new VBox(10,iv,tx,vb2,tx2,tf1,bt1,bt2,text);
       vb.setPadding(new Insets(50));
       vb.setAlignment(Pos.CENTER);
       vb.setStyle("-fx-background-color: lightblue");
        Scene sc = new Scene(vb,1000,800);
        primaryStage = arg0;
        arg0.setScene(sc);
        buttonScene = sc;
       
        arg0.show();

    }
    private void initialize() {
        page2 page = new page2();
        page.setPage2Stage(primaryStage);
        page2Scene = new Scene(page.createScene(this::handle), 1000, 800);
        page.setPage2Scene(page2Scene);
        primaryStage.setTitle("Login Page");
        
    }
     private void initialize1() {
        page3 page = new page3();
        page.setPage3Stage(primaryStage);
        page3Scene = new Scene(page.createScene(this::handle2), 1000, 800);
        page.setPage3Scene(page3Scene);
        primaryStage.setTitle("Explore page");
        
        
    }
    private void handle(){
        primaryStage.setScene(buttonScene);
    }
     private void handle2(){
        primaryStage.setScene(buttonScene);
    }

}
