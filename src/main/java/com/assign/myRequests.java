package com.assign;

import dao.RequestDAO;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;
import java.util.List;
import java.util.Map;

public class myRequests {

    public Scene createScene(Stage primaryStage) {

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #C9D7DB;");

        VBox mainContainer = new VBox(25);
        mainContainer.setPadding(new Insets(30, 60, 30, 60));
mainContainer.setStyle("-fx-background-color: transparent;");
        // ===== Back Button =====
        Hyperlink back = new Hyperlink("← Back");
        back.setFont(Font.font(18));
        back.setTextFill(Color.web("#2F4F4F"));
        back.setOnAction(e -> {
            dashboad dashboadPage = new dashboad();
            Scene dashboadScene = dashboadPage.createScene(primaryStage);
            primaryStage.setScene(dashboadScene);
        });

        // ===== Title =====
        Label title = new Label("My Requests");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 36));
        title.setTextFill(Color.web("#1F2933"));

        // ===== Fetch from Database =====
        int userId = Session.getCurrentUser().getId();
        RequestDAO requestDAO = new RequestDAO();
        List<Map<String, String>> received = requestDAO.getReceivedRequests(userId);
        List<Map<String, String>> sent = requestDAO.getSentRequests(userId);

        // ===== Received Requests Section =====
        Label receivedTitle = new Label("Received Requests");
        receivedTitle.setFont(Font.font(24));
        receivedTitle.setTextFill(Color.web("#1F2933"));

        VBox receivedBox = new VBox(15);
        if (received.isEmpty()) {
            Label noReceived = new Label("No received requests yet.");
            noReceived.setFont(Font.font(16));
            noReceived.setTextFill(Color.web("#5B6B73"));
            receivedBox.getChildren().add(noReceived);
        } else {
            for (Map<String, String> req : received) {
                VBox card = createReceivedCard(
                    req.get("id"),
                    req.get("skillName"),
                    req.get("fromName"),
                    req.get("status"),
                    requestDAO,
                    primaryStage
                );
                receivedBox.getChildren().add(card);
            }
        }

        // ===== Sent Requests Section =====
        Label sentTitle = new Label("Sent Requests");
        sentTitle.setFont(Font.font(24));
        sentTitle.setTextFill(Color.web("#1A2B2A"));

        VBox sentBox = new VBox(15);
        if (sent.isEmpty()) {
            Label noSent = new Label("No sent requests yet.");
            noSent.setFont(Font.font(16));
            noSent.setTextFill(Color.web("#5B6B73"));
            sentBox.getChildren().add(noSent);
        } else {
            for (Map<String, String> req : sent) {
                VBox card = createSentCard(
                    req.get("skillName"),
                    req.get("toName"),
                    req.get("status")
                );
                sentBox.getChildren().add(card);
            }
        }

        mainContainer.getChildren().addAll(
                back,
                title,
                receivedTitle,
                receivedBox,
                sentTitle,
                sentBox
        );

        ScrollPane scrollPane = new ScrollPane(mainContainer);
        scrollPane.setFitToWidth(true);
        //scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
scrollPane.setStyle(
    "-fx-background-color: transparent;" +
    "-fx-background: #C9D7DB;"
);
        root.setCenter(scrollPane);

        return new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());
    }

    // ===== Received Request Card =====
    private VBox createReceivedCard(String requestId, String skillName, String fromName,
                                     String status, RequestDAO requestDAO, Stage primaryStage) {

        Label skill = new Label(skillName);
        skill.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        skill.setTextFill(Color.web("#1F2933"));

        Label from = new Label("From: " + fromName);
        from.setFont(Font.font(16));
        from.setTextFill(Color.web("#1F2933"));

        VBox leftSide = new VBox(8, skill, from);

        // Status Badge
        Label statusLabel = new Label(status.equals("complete") ? "✓ Completed" : "Pending");
        statusLabel.setStyle(
                (status.equals("complete") ?
                    "-fx-background-color: #2CA58D;" :
                    "-fx-background-color: #4FA3D1;") +
                "-fx-text-fill: white;" +
                "-fx-padding: 5 15 5 15;" +
                "-fx-background-radius: 15;"
        );

        // Complete Button (only show if still pending)
        HBox rightSide = new HBox(15);
        rightSide.setAlignment(Pos.CENTER_RIGHT);
        rightSide.getChildren().add(statusLabel);

        if (status.equals("pending")) {
            Button completeBtn = new Button("✓ Complete");
            completeBtn.setStyle(
                    "-fx-background-color: #E5E7EB;" +
                    "-fx-background-radius: 15;" +
                    "-fx-padding: 8 18 8 18;"
            );
            completeBtn.setOnAction(e -> {
                boolean success = requestDAO.markComplete(Integer.parseInt(requestId));
                if (success) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.setTitle("Done");
                    alert.setHeaderText(null);
                    alert.setContentText("Request marked as complete!");
                    alert.showAndWait();
                    // Refresh the page
                    primaryStage.setScene(createScene(primaryStage));
                }
            });
            rightSide.getChildren().add(completeBtn);
        }

        HBox cardContent = new HBox();
        cardContent.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(leftSide, Priority.ALWAYS);
        cardContent.getChildren().addAll(leftSide, rightSide);

        VBox card = new VBox(cardContent);
        card.setPadding(new Insets(25));
        card.setMaxWidth(950);
        //card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
                "-fx-background-color: #E8E8E8;" +
                "-fx-background-radius: 20;"
        );

        return card;
    }

    // ===== Sent Request Card =====
    private VBox createSentCard(String skillName, String toName, String status) {

        Label skill = new Label(skillName);
        skill.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        skill.setTextFill(Color.web("#1F2933"));

        Label to = new Label("To: " + toName);
        to.setFont(Font.font(16));
        to.setTextFill(Color.web("#1F2933"));

        VBox leftSide = new VBox(8, skill, to);

        Label statusLabel = new Label(status.equals("complete") ? "✓ Completed" : "Pending");
        statusLabel.setStyle(
                (status.equals("complete") ?
                    "-fx-background-color: #2CA58D;" :
                    "-fx-background-color: #4FA3D1;") +
                "-fx-text-fill: white;" +
                "-fx-padding: 5 15 5 15;" +
                "-fx-background-radius: 15;"
        );

        HBox cardContent = new HBox();
        cardContent.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(leftSide, Priority.ALWAYS);
        cardContent.getChildren().addAll(leftSide, statusLabel);

        VBox card = new VBox(cardContent);
        card.setPadding(new Insets(25));
        card.setMaxWidth(950);
        //card.setMaxWidth(Double.MAX_VALUE); // let it fill properly
// OR set a fixed width
//card.setPrefWidth(screenBounds.getWidth() - 120);
        card.setStyle(
                "-fx-background-color: #E8E8E8;" +
                //   "-fx-background-color: white;" +
                "-fx-background-radius: 20;"
        );

        return card;
    }
}