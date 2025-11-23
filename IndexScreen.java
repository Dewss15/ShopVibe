import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.scene.image.*;

/**
 * IndexScreen - Premium Landing Page with background image
 * First screen shown when application launches
 */
public class IndexScreen {
    private Scene scene;
    private Stage stage;
    private StackPane root;
    private ThemeManager themeManager;

    public IndexScreen(Stage stage) {
        this.stage = stage;
        this.themeManager = ThemeManager.getInstance();
        createScene();
    }

    private void createScene() {
        // Root container
        root = new StackPane();
        root.getStyleClass().add("index-background");

        // Background Image - Full brightness, no overlays
        ImageView backgroundImageView = null;
        try {
            // Try multiple ways to load the image
            Image bgImage = null;
            try {
                // Method 1: Load from resources
                bgImage = new Image(getClass().getResourceAsStream("/assets/index-bg.jpeg"));
            } catch (Exception e1) {
                try {
                    // Method 2: Load from file path
                    bgImage = new Image("file:assets/index-bg.jpeg");
                } catch (Exception e2) {
                    // Method 3: Load with class loader
                    bgImage = new Image(IndexScreen.class.getResource("/assets/index-bg.jpeg").toExternalForm());
                }
            }
            
            if (bgImage != null && !bgImage.isError()) {
                backgroundImageView = new ImageView(bgImage);
                backgroundImageView.setPreserveRatio(false);
                backgroundImageView.setSmooth(true);
                backgroundImageView.setCache(true);
                
                // Bind to root dimensions for full coverage
                backgroundImageView.fitWidthProperty().bind(root.widthProperty());
                backgroundImageView.fitHeightProperty().bind(root.heightProperty());
                
                // Start at full opacity - no fade needed for vibrant look
                backgroundImageView.setOpacity(1.0);
                System.out.println("✅ Background image loaded successfully!");
            } else {
                System.err.println("❌ Background image is null or has errors");
            }
        } catch (Exception e) {
            System.err.println("❌ Failed to load background image: " + e.getMessage());
            e.printStackTrace();
        }

        // Main content container - perfectly centered
        VBox mainContainer = new VBox();
        mainContainer.setAlignment(Pos.CENTER);
        mainContainer.setMaxWidth(Double.MAX_VALUE);
        mainContainer.setMaxHeight(Double.MAX_VALUE);
        mainContainer.setPickOnBounds(false);

        // Main content container - centered content
        VBox mainContent = new VBox(30);
        mainContent.setAlignment(Pos.CENTER);
        mainContent.setMaxWidth(800);

        // Animated Title with gradient and glow
        Label titleLabel = new Label("ShopVibe");
        titleLabel.getStyleClass().add("index-title-large");
        
        // Tagline
        Label subtitleLabel = new Label("Elevate Your Shopping Experience");
        subtitleLabel.getStyleClass().add("index-tagline");

        // Button Container
        HBox buttonBox = new HBox(25);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(40, 0, 0, 0));

        // Login Button
        Button loginButton = new Button("Login");
        loginButton.getStyleClass().add("index-button-primary");
        loginButton.setOnAction(e -> {
            System.out.println("Login button clicked!");
            navigateToLogin();
        });
        addButtonHoverAnimation(loginButton);

        // Sign Up Button
        Button signupButton = new Button("Sign Up");
        signupButton.getStyleClass().add("index-button-secondary");
        signupButton.setOnAction(e -> {
            System.out.println("Sign Up button clicked!");
            navigateToSignUp();
        });
        addButtonHoverAnimation(signupButton);

        buttonBox.getChildren().addAll(loginButton, signupButton);
        mainContent.getChildren().addAll(titleLabel, subtitleLabel, buttonBox);

        // Add content to main container
        mainContainer.getChildren().add(mainContent);

        // Layer: background image -> content (no overlays)
        if (backgroundImageView != null) {
            root.getChildren().addAll(backgroundImageView, mainContainer);
        } else {
            // Fallback if image fails to load
            root.getChildren().add(mainContainer);
        }

        scene = new Scene(root, 1280, 800);
        themeManager.applyTheme(scene);

        // Animate content entrance
        animateEntrance(mainContent);
    }

    /**
     * Add hover scale animation to buttons
     */
    private void addButtonHoverAnimation(Button button) {
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), button);
        scaleUp.setToX(1.05);
        scaleUp.setToY(1.05);

        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), button);
        scaleDown.setToX(1.0);
        scaleDown.setToY(1.0);

        button.setOnMouseEntered(e -> scaleUp.playFromStart());
        button.setOnMouseExited(e -> scaleDown.playFromStart());
    }

    /**
     * Fade-in and scale animation for entrance
     */
    private void animateEntrance(VBox content) {
        content.setOpacity(0);
        content.setScaleX(0.9);
        content.setScaleY(0.9);

        // Fade in
        FadeTransition fade = new FadeTransition(Duration.millis(1000), content);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);

        // Scale up
        ScaleTransition scale = new ScaleTransition(Duration.millis(1000), content);
        scale.setFromX(0.9);
        scale.setFromY(0.9);
        scale.setToX(1.0);
        scale.setToY(1.0);

        // Play both animations
        ParallelTransition parallel = new ParallelTransition(fade, scale);
        parallel.setDelay(Duration.millis(300));
        parallel.play();
    }

    /**
     * Navigate to Login screen with fade transition
     */
    private void navigateToLogin() {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(300), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            stage.setScene(new LoginScreen(stage).getScene());
        });
        fadeOut.play();
    }

    /**
     * Navigate to SignUp screen with fade transition
     */
    private void navigateToSignUp() {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(300), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            stage.setScene(new SignUpScreen(stage).getScene());
        });
        fadeOut.play();
    }

    public Scene getScene() {
        return scene;
    }
}
