import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;

public class LoginScreen {
    private Scene scene;
    private Stage stage;
    private VBox root;
    private ThemeManager themeManager;

    public LoginScreen(Stage stage) {
        this.stage = stage;
        this.themeManager = ThemeManager.getInstance();
        createScene();
    }

    private void createScene() {
        root = new VBox(30);
        root.getStyleClass().add("scene-container");
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.setPrefHeight(Region.USE_COMPUTED_SIZE);
        root.setMaxHeight(Region.USE_PREF_SIZE);

        // Theme Toggle Button
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.TOP_RIGHT);
        topBar.setPadding(new Insets(0, 0, 20, 0));
        
        Button themeToggle = new Button(themeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
        themeToggle.getStyleClass().add("theme-toggle");
        themeToggle.setOnAction(e -> {
            themeManager.toggleTheme();
            themeToggle.setText(themeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
            themeManager.applyTheme(scene);
        });
        topBar.getChildren().add(themeToggle);

        // Logo/Icon - Simple and Clean
        Label iconLabel = new Label("🛒");
        iconLabel.setStyle("-fx-font-size: 64px;");

        // Title - Clean Typography
        Label titleLabel = new Label("ShopVibe");
        titleLabel.getStyleClass().add("title-hero");

        // Subtitle
        Label subtitleLabel = new Label("Sign in to continue");
        subtitleLabel.getStyleClass().add("subtitle-text");

        // Login Container - Clean Card
        VBox loginBox = new VBox(20);
        loginBox.getStyleClass().add("glass-card");
        loginBox.setMaxWidth(420);
        loginBox.setAlignment(Pos.CENTER);
        loginBox.setPadding(new Insets(40));

        Label loginTitle = new Label("Welcome Back");
        loginTitle.getStyleClass().add("section-header");

        // Username Field - Clean Input
        VBox usernameBox = new VBox(8);
        Label usernameLabel = new Label("Username");
        usernameLabel.getStyleClass().add("body-text");
        usernameLabel.setStyle("-fx-font-weight: 500;");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter your username");
        usernameField.getStyleClass().add("modern-field");
        usernameField.setPrefHeight(45);
        usernameBox.getChildren().addAll(usernameLabel, usernameField);

        // Password Field
        VBox passwordBox = new VBox(8);
        Label passwordLabel = new Label("Password");
        passwordLabel.getStyleClass().add("body-text");
        passwordLabel.setStyle("-fx-font-weight: 500;");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter your password");
        passwordField.getStyleClass().add("modern-field");
        passwordField.setPrefHeight(45);
        passwordBox.getChildren().addAll(passwordLabel, passwordField);

        // Error Label - Clean Styling
        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error-text");
        errorLabel.setVisible(false);

        // Login Button - Clean Primary Button
        Button loginButton = new Button("Sign In");
        loginButton.getStyleClass().add("button-primary");
        loginButton.setPrefWidth(340);
        loginButton.setPrefHeight(48);

        loginButton.setOnAction(e -> {
            String username = usernameField.getText().trim();
            String password = passwordField.getText().trim();

            if (username.isEmpty() || password.isEmpty()) {
                errorLabel.setText("Please fill in all fields");
                errorLabel.setVisible(true);
                shakeNode(loginBox);
            } else {
                errorLabel.setVisible(false);
                fadeToHome();
            }
        });

        // Sign Up Link
        HBox signupLinkBox = new HBox(8);
        signupLinkBox.setAlignment(Pos.CENTER);
        Label signupPrompt = new Label("Don't have an account?");
        signupPrompt.getStyleClass().add("body-text");
        
        Hyperlink signupLink = new Hyperlink("Sign Up");
        signupLink.getStyleClass().add("link-text");
        signupLink.setOnAction(e -> navigateToSignUp());
        
        signupLinkBox.getChildren().addAll(signupPrompt, signupLink);

        // Back to Index button
        Button backButton = new Button("← Back to Home");
        backButton.getStyleClass().add("button-outlined");
        backButton.setOnAction(e -> navigateToIndex());

        loginBox.getChildren().addAll(loginTitle, usernameBox, passwordBox, errorLabel, loginButton, signupLinkBox, backButton);

        VBox centerContent = new VBox(35);
        centerContent.setAlignment(Pos.CENTER);
        centerContent.getChildren().addAll(iconLabel, titleLabel, subtitleLabel, loginBox);

        root.getChildren().addAll(topBar, centerContent);

        // Wrap in ScrollPane for overflow handling
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPannable(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().addAll("app-scroll-pane", "scene-container");

        scene = new Scene(scrollPane, 1000, 800);
        themeManager.applyTheme(scene);

        animateEntrance();
    }

    private void animateEntrance() {
        root.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(600), root);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.play();
    }

    private void shakeNode(javafx.scene.Node node) {
        TranslateTransition shake = new TranslateTransition(Duration.millis(50), node);
        shake.setFromX(0);
        shake.setByX(10);
        shake.setCycleCount(6);
        shake.setAutoReverse(true);
        shake.play();
    }

    private void fadeToHome() {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(300), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            stage.setScene(new HomeScreen(stage).getScene());
        });
        fadeOut.play();
    }

    private void navigateToSignUp() {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> stage.setScene(new SignUpScreen(stage).getScene()));
        fadeOut.play();
    }

    private void navigateToIndex() {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> stage.setScene(new IndexScreen(stage).getScene()));
        fadeOut.play();
    }

    public Scene getScene() {
        return scene;
    }
}
