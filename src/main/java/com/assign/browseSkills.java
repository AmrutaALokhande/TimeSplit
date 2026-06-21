package com.assign;

import dao.SkillDAO;
import model.Skill;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.util.List;

public class browseSkills {

    public Scene createScene(Stage primaryStage) {

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #C9D7DB;");

        
        VBox topSection = new VBox(15);
        topSection.setPadding(new Insets(30, 0, 0, 60));

        // Button back = new Button("← Back");
        // back.setFont(Font.font(18));
        // back.setTextFill(Color.web("#2F4F4F"));
        // back.setOnAction(e -> {
        //     dashboad dashboadPage = new dashboad();
        //     Scene dashboadScene = dashboadPage.createScene(primaryStage);
        //     primaryStage.setScene(dashboadScene);
        // });
         Hyperlink back = new Hyperlink("← Back");
        back.setFont(Font.font(18));
        back.setTextFill(Color.web("#2F4F4F"));
        back.setOnAction(e -> {
            dashboad dashboadPage = new dashboad();
            Scene dashboadScene = dashboadPage.createScene(primaryStage);
            primaryStage.setScene(dashboadScene);
        });

        Label title = new Label("Browse Skills"+"🔍");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setTextFill(Color.web("#1A2B2A"));

        topSection.getChildren().addAll(back, title);
        root.setTop(topSection);

        
        int currentUserId = Session.getCurrentUser().getId();
        SkillDAO skillDAO = new SkillDAO();
        List<Skill> skills = skillDAO.getAllSkills(currentUserId);

       
        VBox skillsList = new VBox(15);
        skillsList.setPadding(new Insets(20));

        if (skills.isEmpty()) {
            
            Label message = new Label("No skills available yet. Check back later!");
            message.setFont(Font.font(20));
            message.setTextFill(Color.web("#5B6B73"));
            skillsList.getChildren().add(message);
            skillsList.setAlignment(Pos.CENTER);

        } else {
            
            for (Skill skill : skills) {
                VBox skillCard = createSkillCard(skill, primaryStage);
                skillsList.getChildren().add(skillCard);
            }
        }

        
        javafx.scene.control.ScrollPane scrollPane = new javafx.scene.control.ScrollPane(skillsList);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        StackPane centerWrapper = new StackPane(scrollPane);
        centerWrapper.setPadding(new Insets(30, 60, 30, 60));

        root.setCenter(centerWrapper);

        return new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());
    }

   
   private VBox createSkillCard(Skill skill, Stage primaryStage) {

    Label skillName = new Label(skill.getSkillName());
    skillName.setFont(Font.font("Arial", FontWeight.BOLD, 18));
    skillName.setStyle("-fx-text-fill: #1F2933; -fx-font-weight: bold; -fx-font-size: 18px;");

    Label ownerLabel = new Label("By: " + skill.getOwnerName());
    ownerLabel.setStyle("-fx-text-fill: #5B6B73; -fx-font-size: 14px;");

    Label descLabel = new Label(skill.getDescription());
    descLabel.setStyle("-fx-text-fill: #3A3A3A; -fx-font-size: 14px;");
    descLabel.setWrapText(true);

    Label hoursLabel = new Label("⏱ " + skill.getAvailableHours() + " hour(s) available");
    hoursLabel.setStyle("-fx-text-fill: #2CA58D; -fx-font-size: 13px;");

    Button requestBtn = new Button("Request");
    requestBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #2CA58D, #3A86FF);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 13px;" +
            "-fx-padding: 8 20 8 20;"
    );

    requestBtn.setOnAction(e -> {
        int fromUserId = Session.getCurrentUser().getId();
        int toUserId = skill.getUserId();
        int skillId = skill.getId();

        dao.RequestDAO requestDAO = new dao.RequestDAO();
        boolean success = requestDAO.sendRequest(skillId, fromUserId, toUserId);

        javafx.scene.control.Alert alert;
        if (success) {
            alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
            alert.setTitle("Request Sent");
            alert.setHeaderText(null);
            alert.setContentText("Your request for \"" + skill.getSkillName() + "\" has been sent!");
        } else {
            alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
            alert.setTitle("Failed");
            alert.setHeaderText(null);
            alert.setContentText("Could not send request. Please try again.");
        }
        alert.showAndWait();
    });

   
    VBox card = new VBox(10, skillName, ownerLabel, descLabel, hoursLabel, requestBtn);
    card.setPadding(new Insets(20));
    card.setStyle(
            "-fx-background-color: #F0F4F8;" +
            "-fx-background-radius: 15;" +
            "-fx-border-color: #D0D7DE;" +
            "-fx-border-radius: 15;" +
            "-fx-border-width: 1;" +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 10, 0, 0, 3);"
    );

    return card;
}
}