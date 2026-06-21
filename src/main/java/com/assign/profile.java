package com.assign;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.File;

public class profile {

    public Scene createScene(Stage primaryStage) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #C9D7DB;");

        Hyperlink back = new Hyperlink("← Back");
        back.setFont(Font.font(18));
        back.setTextFill(Color.web("#2F4F4F"));
        back.setOnAction(e -> {
            dashboad dashboadPage = new dashboad();
            primaryStage.setScene(dashboadPage.createScene(primaryStage));
        });

        VBox card = new VBox(30);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(40));
        card.setMaxWidth(600);
        card.setStyle(
            "-fx-background-color: #E8E8E8;" +
            "-fx-background-radius: 20;"
        );

        // ===== Profile Image (from session) =====
        model.User user = Session.getCurrentUser();
        String userName    = (user != null) ? user.getName()  : "Guest";
        String userEmail   = (user != null) ? user.getEmail() : "N/A";
        String userCredits = (user != null) ? String.valueOf(user.getTotalCredits()) : "0";
        String imagePath   = (user != null) ? user.getProfileImage() : null;

        // Build avatar — show uploaded image if available, else default icon
        StackPane profileIcon = buildAvatar(imagePath);

        Label username = new Label(userName);
        username.setFont(Font.font("Arial", FontWeight.BOLD, 22));

        VBox emailCard  = createInfoCard("✉ Email", userEmail);
        VBox creditCard = createInfoCard("⏱ Total Credits", userCredits);

        card.getChildren().addAll(profileIcon, username, emailCard, creditCard, back);

        StackPane centerWrapper = new StackPane(card);
        root.setCenter(centerWrapper);

        return new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());
    }

    // ===== Build Avatar with real image or fallback icon =====
    private StackPane buildAvatar(String imagePath) {
        Circle bgCircle = new Circle(60);
        bgCircle.setFill(Color.web("#BFD8D2"));

        // Try to load user's saved image
        if (imagePath != null && !imagePath.isEmpty()) {
            File imgFile = new File(imagePath);
            if (imgFile.exists()) {
                ImageView imageView = new ImageView(new Image(imgFile.toURI().toString()));
                imageView.setFitWidth(120);
                imageView.setFitHeight(120);
                imageView.setPreserveRatio(false);

                // Clip into circle
                Circle clip = new Circle(60, 60, 60);
                imageView.setClip(clip);

                return new StackPane(bgCircle, imageView);
            }
        }

        // Fallback: default emoji icon
        Label userIcon = new Label("👤");
        userIcon.setFont(Font.font(40));
        return new StackPane(bgCircle, userIcon);
    }

    private VBox createInfoCard(String title, String value) {
        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font(16));
        titleLabel.setTextFill(Color.web("#4B5563"));

        Label valueLabel = new Label(value);
        valueLabel.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        valueLabel.setTextFill(Color.web("#111827"));

        VBox box = new VBox(10, titleLabel, valueLabel);
        box.setPadding(new Insets(20));
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPrefWidth(500);
        box.setStyle(
            "-fx-background-color: #DDE3E4;" +
            "-fx-background-radius: 15;"
        );
        return box;
    }
}