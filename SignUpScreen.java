import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;

/**
 * SignUpScreen - User registration with premium Gen-Z aesthetic
 */
public class SignUpScreen {
    private Scene scene;
    private Stage stage;
    private VBox root;
    private ThemeManager themeManager;

    public SignUpScreen(Stage stage) {
        this.stage = stage;
        this.themeManager = ThemeManager.getInstance();
        createScene();
    }

    private void createScene() {
        root = new VBox(25);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(50));
        root.getStyleClass().add("scene-container");
        root.setPrefHeight(Region.USE_COMPUTED_SIZE);
        root.setMaxHeight(Region.USE_PREF_SIZE);

        // Theme Toggle
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.TOP_RIGHT);
        Button themeToggle = new Button(themeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
        themeToggle.getStyleClass().add("theme-toggle");
        themeToggle.setOnAction(e -> {
            themeManager.toggleTheme();
            themeToggle.setText(themeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
        });
        topBar.getChildren().add(themeToggle);

        // Main signup card
        VBox signupCard = new VBox(25);
        signupCard.getStyleClass().add("glass-card");
        signupCard.setAlignment(Pos.CENTER);
        signupCard.setPadding(new Insets(50, 60, 50, 60));
        signupCard.setMaxWidth(550);

        // Title
        Label titleLabel = new Label("Create Account");
        titleLabel.getStyleClass().addAll("title-hero", "title-gradient");

        // Subtitle
        Label subtitleLabel = new Label("Join the ShopVibe community");
        subtitleLabel.getStyleClass().add("subtitle-text");

        // Username field
        VBox usernameBox = new VBox(10);
        Label usernameLabel = new Label("Username");
        usernameLabel.getStyleClass().add("field-label");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Choose your username");
        usernameField.getStyleClass().add("modern-field");
        usernameBox.getChildren().addAll(usernameLabel, usernameField);

        // Email field
        VBox emailBox = new VBox(10);
        Label emailLabel = new Label("Email");
        emailLabel.getStyleClass().add("field-label");
        TextField emailField = new TextField();
        emailField.setPromptText("your@email.com");
        emailField.getStyleClass().add("modern-field");
        emailBox.getChildren().addAll(emailLabel, emailField);

        // Password field
        VBox passwordBox = new VBox(10);
        Label passwordLabel = new Label("Password");
        passwordLabel.getStyleClass().add("field-label");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Create a secure password");
        passwordField.getStyleClass().add("modern-field");
        passwordBox.getChildren().addAll(passwordLabel, passwordField);

        // Confirm Password field
        VBox confirmPasswordBox = new VBox(10);
        Label confirmPasswordLabel = new Label("Confirm Password");
        confirmPasswordLabel.getStyleClass().add("field-label");
        PasswordField confirmPasswordField = new PasswordField();
        confirmPasswordField.setPromptText("Re-enter your password");
        confirmPasswordField.getStyleClass().add("modern-field");
        confirmPasswordBox.getChildren().addAll(confirmPasswordLabel, confirmPasswordField);

        // Message label
        Label messageLabel = new Label();
        messageLabel.getStyleClass().add("message-label");

        // Sign Up button
        Button signupButton = new Button("Sign Up");
        signupButton.getStyleClass().add("button-primary");
        signupButton.setMaxWidth(Double.MAX_VALUE);
        signupButton.setOnAction(e -> handleSignUp(usernameField, emailField, passwordField, confirmPasswordField, messageLabel));
        addButtonHoverAnimation(signupButton);

        // Already have account link
        HBox loginLinkBox = new HBox(8);
        loginLinkBox.setAlignment(Pos.CENTER);
        Label loginPrompt = new Label("Already have an account?");
        loginPrompt.getStyleClass().add("body-text");
        
        Hyperlink loginLink = new Hyperlink("Login");
        loginLink.getStyleClass().add("link-text");
        loginLink.setOnAction(e -> navigateToLogin());
        
        loginLinkBox.getChildren().addAll(loginPrompt, loginLink);

        // Back to Index button
        Button backButton = new Button("← Back to Home");
        backButton.getStyleClass().add("button-outlined");
        backButton.setOnAction(e -> navigateToIndex());
        addButtonHoverAnimation(backButton);

        signupCard.getChildren().addAll(
            titleLabel,
            subtitleLabel,
            usernameBox,
            emailBox,
            passwordBox,
            confirmPasswordBox,
            messageLabel,
            signupButton,
            loginLinkBox,
            backButton
        );

        root.getChildren().addAll(topBar, signupCard);
        VBox.setVgrow(signupCard, Priority.ALWAYS);

        // Wrap in ScrollPane for overflow handling
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("app-scroll-pane");

        scene = new Scene(scrollPane, 1280, 800);
        themeManager.applyTheme(scene);

        // Entrance animation
        animateEntrance(signupCard);
    }

    /**
     * Handle sign up action
     */
    private void handleSignUp(TextField usernameField, TextField emailField, 
                              PasswordField passwordField, PasswordField confirmPasswordField,
                              Label messageLabel) {
        String username = usernameField.getText().trim();
        String email = emailField.getText().trim();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        // Validation
        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            messageLabel.setText("⚠️ All fields are required");
            messageLabel.setStyle("-fx-text-fill: #F093FB;");
            return;
        }

        if (!email.contains("@")) {
            messageLabel.setText("⚠️ Invalid email format");
            messageLabel.setStyle("-fx-text-fill: #F093FB;");
            return;
        }

        if (password.length() < 6) {
            messageLabel.setText("⚠️ Password must be at least 6 characters");
            messageLabel.setStyle("-fx-text-fill: #F093FB;");
            return;
        }

        if (!password.equals(confirmPassword)) {
            messageLabel.setText("⚠️ Passwords do not match");
            messageLabel.setStyle("-fx-text-fill: #F093FB;");
            return;
        }

        // Success - navigate to login
        messageLabel.setText("✓ Account created successfully! Redirecting...");
        messageLabel.setStyle("-fx-text-fill: #667EEA;");
        
        PauseTransition pause = new PauseTransition(Duration.millis(1500));
        pause.setOnFinished(e -> navigateToLogin());
        pause.play();
    }

    /**
     * Add hover scale animation
     */
    private void addButtonHoverAnimation(Button button) {
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), button);
        scaleUp.setToX(1.03);
        scaleUp.setToY(1.03);

        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), button);
        scaleDown.setToX(1.0);
        scaleDown.setToY(1.0);

        button.setOnMouseEntered(e -> scaleUp.playFromStart());
        button.setOnMouseExited(e -> scaleDown.playFromStart());
    }

    /**
     * Fade-in animation
     */
    private void animateEntrance(VBox card) {
        card.setOpacity(0);
        card.setTranslateY(20);

        FadeTransition fade = new FadeTransition(Duration.millis(600), card);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);

        TranslateTransition slide = new TranslateTransition(Duration.millis(600), card);
        slide.setFromY(20);
        slide.setToY(0);

        ParallelTransition parallel = new ParallelTransition(fade, slide);
        parallel.play();
    }

    /**
     * Navigate to Login
     */
    private void navigateToLogin() {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> stage.setScene(new LoginScreen(stage).getScene()));
        fadeOut.play();
    }

    /**
     * Navigate to Index
     */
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
