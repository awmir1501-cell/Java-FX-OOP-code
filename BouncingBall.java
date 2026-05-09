package com.example.demo2;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BouncingBall extends Application {
    private final double radius=20;
    private double x=radius;
    private double y=radius;
    private double dx=1;
    private double dy=1;

    @Override
    public void start(Stage stage) throws Exception {

        Circle circle=new Circle(20);
        circle.setCenterY(30);
        circle.setCenterX(30);


        Pane pane=new Pane();
        pane.getChildren().add(circle);



        Timeline animation=new Timeline(new KeyFrame(Duration.millis(50),e->{
            if(x<radius || x>pane.getWidth()-radius){
                dx*=-1;
            }
            if(y<radius || y>pane.getHeight()-radius){
                dy*=-1;
            }
            x=x+dx;
            y=y+dy;
            circle.setCenterX(x);
            circle.setCenterY(y);
        }));
        pane.setOnMousePressed(e->{animation.pause();});
        pane.setOnMouseReleased(e->{animation.play();});
        pane.setOnKeyPressed(e->{
            if(e.getCode()== KeyCode.UP){
                animation.setRate(animation.getRate()+0.5);
            }
            if(e.getCode()== KeyCode.DOWN){
                animation.setRate(animation.getRate()-0.5);
            }
        });

        animation.setCycleCount(Timeline.INDEFINITE);
        animation.setAutoReverse(false);
        animation.play();

        Scene scene=new Scene(pane,500,500);
        stage.setScene(scene);
        stage.show();
        pane.requestFocus();


    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}
