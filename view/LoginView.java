package view;

import controller.LoginController;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class LoginView {

    private BorderPane root;
    private LoginController controller = new LoginController();

    public LoginView(Stage stage) {

        root = new BorderPane();

        // ================= LEFT SIDE (IMAGE + OVERLAY) =================
        StackPane leftPane = new StackPane();
        leftPane.setPrefWidth(500);

        // Load LOCAL image (place inside resources/images/hotel.jpg)
        Image image = new Image(getClass().getResource("hotel.jpg").toExternalForm());

        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(500);
        imageView.setFitHeight(700);
        imageView.setPreserveRatio(false);

        // Dark overlay
        Pane overlay = new Pane();
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.4);");

        // Text over image
        VBox textBox = new VBox(10);
        textBox.setAlignment(Pos.CENTER);

        Label welcome = new Label("Welcome");
        welcome.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:34px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label("Hotel Management System");
        subtitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:16px;"
        );

        textBox.getChildren().addAll(welcome, subtitle);

        leftPane.getChildren().addAll(imageView, overlay, textBox);

        // ================= RIGHT SIDE (FORM) =================
        VBox rightPane = new VBox(15);
        rightPane.setPadding(new Insets(40));
        rightPane.setAlignment(Pos.CENTER);
        rightPane.setPrefWidth(400);
        rightPane.setStyle("-fx-background-color:white;");

        Label title = new Label("Login");
        title.setStyle("-fx-font-size:26px; -fx-font-weight:bold;");

        Label subtitle2 = new Label("Enter your credentials");
        subtitle2.setStyle("-fx-text-fill:gray;");

        // Username
        Label userLabel = new Label("Username");
        TextField username = new TextField();
        username.setPromptText("Enter username");

        // Password
        Label passLabel = new Label("Password");
        PasswordField password = new PasswordField();
        password.setPromptText("Enter password");

        Label status = new Label();
        status.setStyle("-fx-text-fill:red;");

        Button loginBtn = new Button("Login");
        loginBtn.setMaxWidth(Double.MAX_VALUE);
        loginBtn.setStyle(
                "-fx-background-color:#667eea;" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:5;"
        );

        // Hover effect
        loginBtn.setOnMouseEntered(e ->
                loginBtn.setStyle(
                        "-fx-background-color:#5a67d8;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:5;"
                )
        );

        loginBtn.setOnMouseExited(e ->
                loginBtn.setStyle(
                        "-fx-background-color:#667eea;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:5;"
                )
        );

        loginBtn.setOnAction(e -> {
            String result = controller.validateLogin(username.getText(), password.getText());

            if (result.equals("SUCCESS")) {
                DashboardView dashboard = new DashboardView(stage);
                stage.setScene(new Scene(dashboard.getView(), 1100, 700));
            } else {
                status.setText(result);
            }
        });

        rightPane.getChildren().addAll(
                title,
                subtitle2,
                userLabel, username,
                passLabel, password,
                loginBtn,
                status
        );

        // ================= MAIN LAYOUT =================
        root.setLeft(leftPane);
        root.setCenter(rightPane);
    }

    public Parent getView() {
        return root;
    }
}