package com.assign;

import com.assign.Session;
import javafx.application.Application;
import javafx.event.EventHandler;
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
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class login {
    firebaseAuth firebaseAuth=new firebaseAuth();



public Scene createScene(Stage primaryStage) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        // ===== Root Background =====
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #C9D7DB;");

        // ===== Main Card =====
        VBox card = new VBox(20);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(40));
        card.setMaxWidth(500);
        card.setStyle(
                "-fx-background-color: #E8E8E8;" +
                "-fx-background-radius: 20;"
        );

        // ===== App Icon =====
        // Circle circle = new Circle(40);
        // circle.setFill(Color.web("#2dbd8b"));

        // Label icon = new Label("🕒");
        // icon.setFont(Font.font(28));

                Image logoImage = new Image("Assets/images/logonew.png");
ImageView logoView = new ImageView(logoImage);
logoView.setFitWidth(250);
logoView.setFitHeight(250);
logoView.setPreserveRatio(true);

        StackPane iconContainer = new StackPane(logoView);

        // ===== Welcome Text =====
        Label welcome = new Label("Sign in to TimeSplit");
        welcome.setFont(Font.font("Arial", 18));
        welcome.setTextFill(Color.web("#1F2933"));

        Label subtitle = new Label("");
        subtitle.setFont(Font.font(18));
        subtitle.setTextFill(Color.web("#5B6B73"));

        // ===== Email Field =====
        Label emailLabel = new Label("Email");
        emailLabel.setFont(Font.font(16));

        TextField emailField = new TextField();
        emailField.setPromptText("you@example.com");
        emailField.setPrefHeight(45);
        emailField.setStyle(
                "-fx-background-radius: 12;" +
                "-fx-border-radius: 12;"
        );

        // ===== Password Field =====
        Label passLabel = new Label("Password");
        passLabel.setFont(Font.font(16));

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("••••••••");
        passwordField.setPrefHeight(45);
        passwordField.setStyle(
                "-fx-background-radius: 12;" +
                "-fx-border-radius: 12;"
        );

        // ===== Login Button =====
Button loginBtn = new Button("Login");
loginBtn.setPrefHeight(50);
loginBtn.setMaxWidth(Double.MAX_VALUE);
loginBtn.setFont(Font.font("Arial", FontWeight.BOLD, 16));

LinearGradient btnGrad = new LinearGradient(
    0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
    new Stop(0, Color.web("#48a794")),
    new Stop(1, Color.web("#9af0e0"))
);

loginBtn.setBackground(new Background(new BackgroundFill(
    btnGrad, new CornerRadii(10), Insets.EMPTY
)));
loginBtn.setTextFill(Color.WHITE);

// Hover — subtle brightness increase
loginBtn.setOnMouseEntered(e -> {
    loginBtn.setBackground(new Background(new BackgroundFill(
        new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#2dbd8b")),
            new Stop(1, Color.web("#4a9ccf"))),
        new CornerRadii(10), Insets.EMPTY
    )));
});

loginBtn.setOnMouseExited(e -> {
    loginBtn.setBackground(new Background(new BackgroundFill(
        btnGrad, new CornerRadii(10), Insets.EMPTY
    )));
});

// Click (press) effect — darker + shrink
loginBtn.setOnMousePressed(e -> {
    loginBtn.setBackground(new Background(new BackgroundFill(
        new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#2dbd8b")),
            new Stop(1, Color.web("#4a9ccf"))),
        new CornerRadii(10), Insets.EMPTY
    )));
    loginBtn.setScaleX(0.97);
    loginBtn.setScaleY(0.97);
});

loginBtn.setOnMouseReleased(e -> {
    loginBtn.setScaleX(1.0);
    loginBtn.setScaleY(1.0);
    loginBtn.setBackground(new Background(new BackgroundFill(
        btnGrad, new CornerRadii(10), Insets.EMPTY
    )));
});


    loginBtn.setOnAction(e -> {
    String email = emailField.getText().trim();
    String password = passwordField.getText().trim();

    // Basic validation
    if (email.isEmpty() || password.isEmpty()) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Missing Fields");
        alert.setHeaderText(null);
        alert.setContentText("Please enter both email and password.");
        alert.showAndWait();
        return;
    }

    // Check in database
    dao.UserDAO userDAO = new dao.UserDAO();
    model.User user = userDAO.login(email, password);

    if (user != null) {
        // Save logged-in user to session
        Session.setCurrentUser(user);

        // Go to dashboard
        dashboad dashboadPage = new dashboad();
        Scene dashboadScene = dashboadPage.createScene(primaryStage);
        primaryStage.setScene(dashboadScene);
    } else {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Login Failed");
        alert.setHeaderText(null);
        alert.setContentText("Invalid email or password. Please try again.");
        alert.showAndWait();
    }
});

        // ===== Sign Up Link =====
        Hyperlink signUp = new Hyperlink("Don't have an account? Sign Up");
        signUp.setFont(Font.font(15));
       // signUp.setTextFill(Color.web("#2dbd8b"));
        signUp.setOnAction(e -> {
            
              signUp signUpPage = new signUp();
        Scene signUpScene = signUpPage.createScene(primaryStage);
        primaryStage.setScene(signUpScene);
        });


        // ===== Add All Components =====
        card.getChildren().addAll(
                iconContainer,
                welcome,
                subtitle,
                emailLabel,
                emailField,
                passLabel,
                passwordField,
                loginBtn,
                signUp
        );

        root.getChildren().add(card);

        // Scene scene = new Scene(root,screenBounds.getWidth(), screenBounds.getHeight());
        // primaryStage.setTitle("Timesplit Login");
        // primaryStage.setScene(scene);
        // primaryStage.show();
        return new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());
    }


 


  
     





    
}
