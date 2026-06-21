package com.assign;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.FileChooser;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.io.File;

public class signUp {

    private String selectedImagePath = null; // ← stores chosen image path

    public Scene createScene(Stage primaryStage) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #c7d7dc;");

        VBox card = new VBox(15);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));
        card.setMaxWidth(400);
        card.setStyle("""
                -fx-background-color: white;
                -fx-background-radius: 20;
                -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 20, 0, 0, 5);
                """);

        Label title = new Label("Create Account");
        title.setFont(Font.font("Arial", 24));
        title.setStyle("-fx-font-weight: bold;");

        Label subtitle = new Label("Join TimeSplit today");
        subtitle.setTextFill(Color.GRAY);

        // ===== Profile Image Upload =====
        Circle clipCircle = new Circle(45);
        clipCircle.setCenterX(45);
        clipCircle.setCenterY(45);

        ImageView profilePreview = new ImageView();
        profilePreview.setFitWidth(90);
        profilePreview.setFitHeight(90);
        profilePreview.setPreserveRatio(false);
        profilePreview.setClip(clipCircle);

        // Default avatar icon shown before upload
        Label defaultIcon = new Label("👤");
        defaultIcon.setFont(Font.font(36));

        Circle bgCircle = new Circle(45);
        bgCircle.setFill(Color.web("#BFD8D2"));

        StackPane avatarPane = new StackPane(bgCircle, defaultIcon, profilePreview);
        avatarPane.setMaxSize(90, 90);
        profilePreview.setVisible(false); // hide until image chosen

        Button uploadBtn = new Button("Upload Photo");
        uploadBtn.setStyle("""
                -fx-background-color: transparent;
                -fx-border-color: #48a794;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-text-fill: #48a794;
                -fx-font-size: 12;
                """);

        // File chooser on click
        uploadBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Choose Profile Picture");
            fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
            );
            File file = fileChooser.showOpenDialog(primaryStage);
            if (file != null) {
                selectedImagePath = file.getAbsolutePath(); // save path
                Image img = new Image(file.toURI().toString());
                profilePreview.setImage(img);
                profilePreview.setVisible(true); // show uploaded image
                defaultIcon.setVisible(false);   // hide default icon
            }
        });

        VBox imageSection = new VBox(8, avatarPane, uploadBtn);
        imageSection.setAlignment(Pos.CENTER);

        // ===== Name Field =====
        Label nameLabel = new Label("Name");
        TextField nameField = new TextField();
        nameField.setPromptText("Your name");
        nameField.setPrefHeight(40);
        nameField.setStyle(fieldStyle());

        // ===== Email Field =====
        Label emailLabel = new Label("Email");
        TextField emailField = new TextField();
        emailField.setPromptText("you@example.com");
        emailField.setPrefHeight(40);
        emailField.setStyle(fieldStyle());

        // ===== Password Field =====
        Label passLabel = new Label("Password");
        PasswordField passField = new PasswordField();
        passField.setPrefHeight(40);
        passField.setStyle(fieldStyle());

        // ===== Confirm Password =====
        Label confirmLabel = new Label("Confirm Password");
        PasswordField confirmField = new PasswordField();
        confirmField.setPrefHeight(40);
        confirmField.setStyle(fieldStyle());

        // ===== Register Button =====
        Button registerBtn = new Button("Register");
        registerBtn.setPrefHeight(50);
        registerBtn.setMaxWidth(Double.MAX_VALUE);
        registerBtn.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        LinearGradient btnGrad = new LinearGradient(
            0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#48a794")),
            new Stop(1, Color.web("#9af0e0"))
        );
        registerBtn.setBackground(new Background(new BackgroundFill(
            btnGrad, new CornerRadii(10), Insets.EMPTY
        )));
        registerBtn.setTextFill(Color.WHITE);

        registerBtn.setOnMouseEntered(e -> registerBtn.setBackground(new Background(new BackgroundFill(
            new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#2dbd8b")), new Stop(1, Color.web("#4a9ccf"))),
            new CornerRadii(10), Insets.EMPTY))));
        registerBtn.setOnMouseExited(e -> registerBtn.setBackground(new Background(new BackgroundFill(
            btnGrad, new CornerRadii(10), Insets.EMPTY))));
        registerBtn.setOnMousePressed(e -> { registerBtn.setScaleX(0.97); registerBtn.setScaleY(0.97); });
        registerBtn.setOnMouseReleased(e -> { registerBtn.setScaleX(1.0); registerBtn.setScaleY(1.0); });

        registerBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String password = passField.getText().trim();
            String confirm = confirmField.getText().trim();

            if (name.isEmpty() || email.isEmpty() || password.isEmpty() || confirm.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Missing Fields", "Please fill in all fields.");
                return;
            }
            if (!password.equals(confirm)) {
                showAlert(Alert.AlertType.ERROR, "Password Mismatch", "Passwords do not match.");
                return;
            }

            // Pass imagePath (can be null if no image chosen)
            dao.UserDAO userDAO = new dao.UserDAO();
            boolean success = userDAO.register(name, email, password, selectedImagePath);

            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Account created! Please login.");
                login loginPage = new login();
                primaryStage.setScene(loginPage.createScene(primaryStage));
            } else {
                showAlert(Alert.AlertType.ERROR, "Registration Failed", "Email already exists. Try a different one.");
            }
        });

        // ===== Login Link =====
        Hyperlink loginLink = new Hyperlink("Already have an account? Login");
        loginLink.setBorder(Border.EMPTY);
        loginLink.setOnAction(e -> {
            login loginPage = new login();
            primaryStage.setScene(loginPage.createScene(primaryStage));
        });

        card.getChildren().addAll(
            title, subtitle,
            imageSection,           // ← profile upload section
            nameLabel, nameField,
            emailLabel, emailField,
            passLabel, passField,
            confirmLabel, confirmField,
            registerBtn, loginLink
        );

        root.getChildren().add(card);
        return new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());
    }

    // ===== Helper: show alert =====
    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private String fieldStyle() {
        return """
                -fx-background-radius: 10;
                -fx-border-radius: 10;
                -fx-border-color: #dddddd;
                -fx-padding: 5 10 5 10;
                """;
    }
}