package com.assign;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Cursor;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class dashboad {

    public Scene createScene(Stage primaryStage) {

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #c7d7dc;");

       
        HBox header = new HBox();
        header.setPadding(new Insets(10, 40, 10, 40));
        header.setAlignment(Pos.CENTER_LEFT);

        
        Image logoImage = new Image("Assets/images/logonew.png");
        ImageView logoView = new ImageView(logoImage);
        logoView.setFitWidth(250);
        logoView.setFitHeight(250);
        logoView.setPreserveRatio(true);

        Label tagline = new Label("Trade Time. Learn Skills. Grow Together");
        tagline.setFont(Font.font("Arial", FontPosture.ITALIC, 20));
        tagline.setTextFill(Color.web("#4a4a4a"));

        VBox logoBox = new VBox(2, logoView, tagline);
        logoBox.setAlignment(Pos.CENTER_LEFT);

        // Welcome + Credits
        model.User user = Session.getCurrentUser();
        String userName = (user != null) ? user.getName() : "Guest";
        int userCredits = (user != null) ? user.getTotalCredits() : 0;

        Label welcome = new Label("Welcome, " + userName );
        welcome.setFont(Font.font("Arial", FontWeight.NORMAL, 35));
        welcome.setTextFill(Color.web("#477d7a"));

        Label credits = new Label(userCredits + " Credits");
        credits.setFont(Font.font("Arial", FontWeight.NORMAL, 15));
        credits.setTextFill(Color.web("#1A2B2A"));

        VBox welcomeCredits = new VBox(10, welcome, credits);
        welcomeCredits.setAlignment(Pos.CENTER_LEFT);

        
       ;
   Hyperlink logout = new Hyperlink("Logout");
        logout.setBorder(Border.EMPTY);
       
logout.setFont(Font.font("Arial", 16));

        logout.setOnAction(e -> {
            
        login loginPage = new login();
        Scene loginScene = loginPage.createScene(primaryStage);
        primaryStage.setScene(loginScene);
        });

        Hyperlink aboutUs = new Hyperlink("About_us");
        aboutUs.setBorder(Border.EMPTY);
       
aboutUs.setFont(Font.font("Arial", 16));
//logout.setTextFill(Color.web("#1A2B2A"));
        // aboutUs.setOnAction(e -> {
            
        // login loginPage = new login();
        // Scene loginScene = loginPage.createScene(primaryStage);
        // primaryStage.setScene(loginScene);
        // });




        HBox rightsideBox=new HBox(welcomeCredits,aboutUs,logout);
        logout.setOnAction(e -> {
            Session.clear();
            login loginPage = new login();
            Scene loginScene = loginPage.createScene(primaryStage);
            primaryStage.setScene(loginScene);
        });

       
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        
        header.getChildren().addAll(logoBox, spacer, rightsideBox);

        
        VBox center = new VBox(30);
        center.setPadding(new Insets(40, 80, 40, 80));

        GridPane grid = new GridPane();
        grid.setHgap(30);
        grid.setVgap(30);

        grid.add(createCard("➕", "Add Skill", "Share your expertise", primaryStage), 0, 0);
        grid.add(createCard("🔍", "Browse Skills", "Find something to learn", primaryStage), 1, 0);
        grid.add(createCard("📄", "My Requests", "Track your exchanges", primaryStage), 0, 1);
        grid.add(createCard("👤", "Profile", "View your wallet", primaryStage), 1, 1);

        center.getChildren().addAll(grid);

        root.setTop(header);
        root.setCenter(center);

        return new Scene(root, screenBounds.getWidth(), screenBounds.getHeight());
    }


    private VBox createCard(String icon, String title, String subtitle, Stage primaryStage) {

        Label iconLabel = new Label(icon);
        iconLabel.setStyle("""
                -fx-background-color: #d4ebe3;
                -fx-font-size: 18px;
                -fx-alignment: center;
                -fx-min-width: 50px;
                -fx-min-height: 50px;
                -fx-background-radius: 15;
                """);

        Label titleLabel = new Label(title);
        titleLabel.setFont(Font.font("Arial", 16));
        titleLabel.setStyle("-fx-font-weight: bold;");

        Label subLabel = new Label(subtitle);
        subLabel.setTextFill(Color.GRAY);

        VBox textBox = new VBox(5, titleLabel, subLabel);
        HBox content = new HBox(15, iconLabel, textBox);
        content.setAlignment(Pos.CENTER_LEFT);

        VBox card = new VBox(content);
        card.setPadding(new Insets(25));
        card.setPrefWidth(350);
        card.setCursor(Cursor.HAND);

        card.setStyle("""
                -fx-background-color: white;
                -fx-background-radius: 20;
                -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.08), 20, 0, 0, 5);
                """);

        // ===== CLICK ACTIONS =====
        card.setOnMouseClicked(e -> {
            switch (title) {
                case "Add Skill":
                    addSkill addSkillPage = new addSkill();
                    primaryStage.setScene(addSkillPage.createScene(primaryStage));
                    break;
                case "Browse Skills":
                    browseSkills browsePage = new browseSkills();
                    primaryStage.setScene(browsePage.createScene(primaryStage));
                    break;
                case "My Requests":
                    myRequests requestPage = new myRequests();
                    primaryStage.setScene(requestPage.createScene(primaryStage));
                    break;
                case "Profile":
                    profile profilePage = new profile();
                    primaryStage.setScene(profilePage.createScene(primaryStage));
                    break;
            }
        });

        return card;
    }
}