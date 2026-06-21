package com.assign;
import javafx.scene.control.Control;
import javafx.scene.control.Hyperlink;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBase;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class addSkill {
    public Scene createScene(Stage primaryStage) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

   

        
        StackPane root = new StackPane();
        root.setPadding(new Insets(40));

        BackgroundFill bgFill = new BackgroundFill(
                Color.web("#c9dce3"),
                CornerRadii.EMPTY,
                Insets.EMPTY
        );
        root.setBackground(new Background(bgFill));

        // ===== Card Container =====
        VBox card = new VBox(15);
        card.setPadding(new Insets(30));
        card.setMaxWidth(450);
        card.setAlignment(Pos.TOP_LEFT);

        card.setStyle("""
                -fx-background-color: #f3f5f6;
                -fx-background-radius: 20;
                -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 15, 0, 0, 5);
                """);

        // Button back = new Button("← Back");
        // back.setStyle("-fx-text-fill: #2c3e50; -fx-font-size: 14px;");
        // back.setOnAction(e -> {
            
        //       dashboad dashboadPage = new dashboad();
        // Scene dashboadScene = dashboadPage.createScene(primaryStage);
        // primaryStage.setScene(dashboadScene);
        // });
         Hyperlink back = new Hyperlink("← Back");
        back.setFont(Font.font(18));
        back.setTextFill(Color.web("#2F4F4F"));
        back.setOnAction(e -> {
            dashboad dashboadPage = new dashboad();
            Scene dashboadScene = dashboadPage.createScene(primaryStage);
            primaryStage.setScene(dashboadScene);
        });

       
        Label title = new Label("Add a Skill");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));

        Label subtitle = new Label("Share what you can teach");
        subtitle.setStyle("-fx-text-fill: #6c7a89; -fx-font-size: 14px;");

        
        Label skillLabel = new Label("Skill Name");

        TextField skillField = new TextField();
        skillField.setPromptText("e.g. Guitar, Python, Cooking");
        styleInput(skillField);

       
        Label descLabel = new Label("Description");

        TextArea descArea = new TextArea();
        descArea.setPromptText("Describe what you'll teach...");
        descArea.setPrefRowCount(4);
        styleInput(descArea);

        
        Label hoursLabel = new Label("Available Hours");

        TextField hoursField = new TextField("1");
        styleInput(hoursField);

        
      Button submitBtn = new Button("Add");
submitBtn.setPrefHeight(50);
submitBtn.setMaxWidth(Double.MAX_VALUE);
submitBtn.setFont(Font.font("Arial", FontWeight.BOLD, 16));

LinearGradient btnGrad = new LinearGradient(
    0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
    new Stop(0, Color.web("#48a794")),
    new Stop(1, Color.web("#9af0e0"))
);

submitBtn.setBackground(new Background(new BackgroundFill(
    btnGrad, new CornerRadii(10), Insets.EMPTY
)));
submitBtn.setTextFill(Color.WHITE);


submitBtn.setOnMouseEntered(e -> {
    submitBtn.setBackground(new Background(new BackgroundFill(
        new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#2dbd8b")),
            new Stop(1, Color.web("#4a9ccf"))),
        new CornerRadii(10), Insets.EMPTY
    )));
});

submitBtn.setOnMouseExited(e -> {
    submitBtn.setBackground(new Background(new BackgroundFill(
        btnGrad, new CornerRadii(10), Insets.EMPTY
    )));
});

// Click (press) effect — darker + shrink
submitBtn.setOnMousePressed(e -> {
    submitBtn.setBackground(new Background(new BackgroundFill(
        new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE,
            new Stop(0, Color.web("#2dbd8b")),
            new Stop(1, Color.web("#4a9ccf"))),
        new CornerRadii(10), Insets.EMPTY
    )));
    submitBtn.setScaleX(0.97);
    submitBtn.setScaleY(0.97);
});

submitBtn.setOnMouseReleased(e -> {
    submitBtn.setScaleX(1.0);
    submitBtn.setScaleY(1.0);
    submitBtn.setBackground(new Background(new BackgroundFill(
        btnGrad, new CornerRadii(10), Insets.EMPTY
    )));
});
        submitBtn.setOnAction(e -> {
    String skillName = skillField.getText().trim();
    String description = descArea.getText().trim();
    String hoursText = hoursField.getText().trim();

    // Validation
    if (skillName.isEmpty() || description.isEmpty() || hoursText.isEmpty()) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Missing Fields");
        alert.setHeaderText(null);
        alert.setContentText("Please fill in all fields.");
        alert.showAndWait();
        return;
    }

    int hours;
    try {
        hours = Integer.parseInt(hoursText);
        if (hours <= 0) throw new NumberFormatException();
    } catch (NumberFormatException ex) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Invalid Hours");
        alert.setHeaderText(null);
        alert.setContentText("Please enter a valid number for available hours.");
        alert.showAndWait();
        return;
    }

    // Get logged-in user ID from session
    int userId = Session.getCurrentUser().getId();

    // Save to database
    dao.SkillDAO skillDAO = new dao.SkillDAO();
    boolean success = skillDAO.addSkill(userId, skillName, description, hours);

    if (success) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText("Skill added successfully!");
        alert.showAndWait();

        // Go back to dashboard
        dashboad dashboadPage = new dashboad();
        Scene dashboadScene = dashboadPage.createScene(primaryStage);
        primaryStage.setScene(dashboadScene);
    } else {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Failed");
        alert.setHeaderText(null);
        alert.setContentText("Could not save skill. Please try again.");
        alert.showAndWait();
    }
});

        // ===== Add everything to card =====
        card.getChildren().addAll(
                title,
                subtitle,
                skillLabel,
                skillField,
                descLabel,
                descArea,
                hoursLabel,
                hoursField,
                submitBtn
        );

        VBox layout = new VBox(20, card, back);
        layout.setAlignment(Pos.TOP_CENTER);

        root.getChildren().add(layout);

        // Scene scene = new Scene(root, 900, 650);
        // stage.setTitle("TimeSplit - Add Skill");
        // stage.setScene(scene);
        // stage.show();
        return new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());
    }

    // ===== Reusable Input Styling =====
    private void styleInput(Control input) {
        input.setStyle("""
                -fx-background-radius: 10;
                -fx-border-radius: 10;
                -fx-border-color: #dcdcdc;
                -fx-background-color: white;
                -fx-padding: 10;
                """);
    }

    


    
}
