package com.assign;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;
import javafx.util.Duration;

public class landing extends Application{
    // @Override
    // public void start(Stage primaryStage) {
    //     Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
    //     // ===== Root Background =====
   

   


        
    //     // ===== App Icon (Clock Emoji for now) =====
    //     Label icon = new Label("🕒");
    //     icon.setFont(Font.font(60));

    //     // ===== App Name =====
    //     Label time = new Label("Time");
    //     time.setFont(Font.font("Arial", FontWeight.BOLD, 64));
    //     time.setStyle("-fx-text-fill: #1F2933;");

    //     Label split = new Label("Split");
    //     split.setFont(Font.font("Arial", FontWeight.BOLD, 64));
    //     split.setStyle("-fx-text-fill: #2CA58D;");

    //     VBox titleBox = new VBox();
    //     titleBox.setAlignment(Pos.CENTER);
    //     titleBox.getChildren().addAll(time, split);

    //     // ===== Subtitle =====
    //     Label subtitle = new Label("Trade Time. Learn Skills. Grow Together.");
    //     subtitle.setFont(Font.font(20));
    //     subtitle.setStyle("-fx-text-fill: #6B7280;");

    //     // ===== Get Started Button =====
    //     Button getStarted = new Button("Get Started  →");
    //     getStarted.setFont(Font.font("Arial", FontWeight.SEMI_BOLD, 18));
    //     getStarted.setPrefWidth(220);
    //     getStarted.setPrefHeight(50);

    //     getStarted.setStyle(
    //             "-fx-background-radius: 25;" +
    //             "-fx-background-color: linear-gradient(to right, #2CA58D, #3A86FF);" +
    //             "-fx-text-fill: white;"
    //     );

    //     // Button Action
    //     getStarted.setOnAction(e -> {
    //         System.out.println("Get Started Clicked!");
    //     });

    //     // ===== Main Layout =====
    //     VBox root = new VBox(25);
    //     root.setAlignment(Pos.CENTER);
    //     root.getChildren().addAll(icon, titleBox, subtitle, getStarted);

    //     root.setStyle("-fx-background-color: #D7E3E6;");

    //   //  Scene scene = new Scene(root, 900, 600);

    //     Scene scene = new Scene(root,screenBounds.getWidth(), screenBounds.getHeight());
    //     primaryStage.setTitle("Timesplit Login");
    //     primaryStage.setScene(scene);
    //     primaryStage.show();
    // }
  @Override
public void start(Stage primaryStage) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        // ===== Root with gradient background =====
        StackPane root = new StackPane();

        // Gradient background matching the screenshot
        LinearGradient bg = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#E8F4F0")),
            new Stop(0.5, Color.web("#EAF2F8")),
            new Stop(1, Color.web("#E8EFF5"))
        );
        BackgroundFill bgFill = new BackgroundFill(bg, CornerRadii.EMPTY, Insets.EMPTY);
        root.setBackground(new Background(bgFill));

        // ===== Center Content VBox =====
        VBox content = new VBox(28);
        content.setAlignment(Pos.CENTER);
        content.setMaxWidth(600);

        // ===== App Icon =====
        StackPane iconBox = new StackPane();
        Rectangle iconBg = new Rectangle(80, 80);
        iconBg.setArcWidth(22);
        iconBg.setArcHeight(22);
        LinearGradient iconGrad = new LinearGradient(
            0, 0, 1, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("white")),
            new Stop(1, Color.web("white"))
        );
        iconBg.setFill(iconGrad);

        //Drop shadow on icon
        DropShadow iconShadow = new DropShadow();
        iconShadow.setColor(Color.web("white", 0.4));
        iconShadow.setRadius(20);
        iconShadow.setOffsetY(6);
        iconBg.setEffect(iconShadow);

        //Clock SVG shape
        // Label clockEmoji = new Label("🕐");
        // clockEmoji.setFont(Font.font(36));
        // Image clockEmoji = new Image("Assets\\images\\shortlogo.webp");
        // ImageView logoView = new ImageView(logoImage);
        // logoView.setFitHeight(150);
        // logoView.setPreserveRatio(true);
        Image logoImage = new Image("Assets/images/rmlogo2.png");
ImageView logoView = new ImageView(logoImage);
logoView.setFitWidth(55);
logoView.setFitHeight(55);
logoView.setPreserveRatio(true);

        iconBox.getChildren().addAll(iconBg, logoView);

        
        HBox titleBox = new HBox(0);
        titleBox.setAlignment(Pos.CENTER);

        Label timePart = new Label("Time");
        timePart.setFont(Font.font("Georgia", FontWeight.BOLD, 58));
        timePart.setTextFill(Color.web("#1A2B2A"));

        Label splitPart = new Label("Split");
        splitPart.setFont(Font.font("Georgia", FontWeight.BOLD, 58));
        splitPart.setTextFill(Color.web("#2CA58D"));

        titleBox.getChildren().addAll(timePart, splitPart);

        
        Label tagline = new Label("Trade Time. Learn Skills. Grow Together.");
        tagline.setFont(Font.font("Verdana", 17));
        tagline.setTextFill(Color.web("#607D7B"));

       
        Button getStarted = new Button("Get Started  →");
        getStarted.setPrefWidth(230);
        getStarted.setPrefHeight(54);
        getStarted.setFont(Font.font("Verdana", FontWeight.BOLD, 16));

       
LinearGradient btnGrad = new LinearGradient(
    0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
    new Stop(0, Color.web("#3EC9A7")),  // lighter top
    new Stop(0.5, Color.web("#2CA58D")), // exact "Split" green middle
    new Stop(1, Color.web("#1E8A73"))    // darker bottom shade
);

getStarted.setStyle("""
                -fx-background-color: linear-gradient(to right, #2dbd8b, #4a9ccf);
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-background-radius: 10;
                """);
getStarted.setBackground(new Background(new BackgroundFill(
    btnGrad, new CornerRadii(30), Insets.EMPTY
)));

// Button shadow — green glow matching the color
DropShadow btnShadow = new DropShadow();
btnShadow.setColor(Color.web("#2CA58D", 0.5));
btnShadow.setRadius(22);
btnShadow.setOffsetY(7);
getStarted.setEffect(btnShadow);

// Hover — slightly brighter
getStarted.setOnMouseEntered(e -> {
    getStarted.setBackground(new Background(new BackgroundFill(
        new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#4DD4B0")),
            new Stop(0.5, Color.web("#34B89A")),
            new Stop(1, Color.web("#2A9E82"))),
        new CornerRadii(30), Insets.EMPTY
    )));
    DropShadow hoverShadow = new DropShadow();
    hoverShadow.setColor(Color.web("#2CA58D", 0.7));
    hoverShadow.setRadius(28);
    hoverShadow.setOffsetY(8);
    getStarted.setEffect(hoverShadow);
});

getStarted.setOnMouseExited(e -> {
    getStarted.setBackground(new Background(new BackgroundFill(
        btnGrad, new CornerRadii(30), Insets.EMPTY
    )));
    getStarted.setEffect(btnShadow);
});


getStarted.setOnMousePressed(e -> {
    getStarted.setBackground(new Background(new BackgroundFill(
        new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#1E8A73")),
            new Stop(0.5, Color.web("#197A65")),
            new Stop(1, Color.web("#136B58"))),
        new CornerRadii(30), Insets.EMPTY
    )));
    getStarted.setScaleX(0.96);
    getStarted.setScaleY(0.96);
    DropShadow pressShadow = new DropShadow();
    pressShadow.setColor(Color.web("#2CA58D", 0.3));
    pressShadow.setRadius(10);
    pressShadow.setOffsetY(3);
    getStarted.setEffect(pressShadow);
});

getStarted.setOnMouseReleased(e -> {
    getStarted.setScaleX(1.0);
    getStarted.setScaleY(1.0);
    getStarted.setBackground(new Background(new BackgroundFill(
        btnGrad, new CornerRadii(30), Insets.EMPTY
    )));
    getStarted.setEffect(btnShadow);
});

        
        getStarted.setOnAction(e -> {
            login loginPage = new login();
            primaryStage.setScene(loginPage.createScene(primaryStage));
        });

        content.getChildren().addAll(iconBox, titleBox, tagline, getStarted);
        root.getChildren().add(content);

        
        content.setOpacity(0);
        content.setTranslateY(30);

        FadeTransition fade = new FadeTransition(Duration.millis(900), content);
        fade.setFromValue(0);
        fade.setToValue(1);

        TranslateTransition slide = new TranslateTransition(Duration.millis(900), content);
        slide.setFromY(30);
        slide.setToY(0);

        ParallelTransition intro = new ParallelTransition(fade, slide);
        intro.play();

        
           Scene scene = new Scene(root,screenBounds.getWidth(), screenBounds.getHeight());
        primaryStage.setTitle("Timesplit Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

  



    

    
}
