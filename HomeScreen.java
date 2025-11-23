import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;

public class HomeScreen {
    private Scene scene;
    private Stage stage;
    private VBox root;
    private ThemeManager themeManager;

    public HomeScreen(Stage stage) {
        this.stage = stage;
        this.themeManager = ThemeManager.getInstance();
        createScene();
    }

    private void createScene() {
        root = new VBox(35);
        root.getStyleClass().add("scene-container");
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(50));
        
        // Remove fixed height constraints for dynamic sizing
        root.setPrefHeight(Region.USE_COMPUTED_SIZE);
        root.setMaxHeight(Region.USE_PREF_SIZE);

        // Theme Toggle Button and Logout
        HBox topBar = new HBox(15);
        topBar.setAlignment(Pos.TOP_RIGHT);
        
        Button themeToggle = new Button(themeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
        themeToggle.getStyleClass().add("theme-toggle");
        themeToggle.setOnAction(e -> {
            themeManager.toggleTheme();
            themeToggle.setText(themeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
            themeManager.applyTheme(scene);
        });
        
        Button logoutButton = new Button("🚪 Logout");
        logoutButton.getStyleClass().add("logout-button");
        logoutButton.setOnAction(e -> handleLogout());
        
        topBar.getChildren().addAll(themeToggle, logoutButton);

        // Title - Gradient Typography
        Label titleLabel = new Label("ShopVibe");
        titleLabel.getStyleClass().addAll("title-hero", "title-gradient");

        // Subtitle
        Label subtitleLabel = new Label("Choose your shopping experience");
        subtitleLabel.getStyleClass().add("subtitle-text");

        // Navigation Cards Container
        HBox cardsContainer = new HBox(30);
        cardsContainer.setAlignment(Pos.CENTER);

        // Browse Products Card - Clean Design
        VBox browseCard = createNavCard("🛍️", "Browse Products", "Explore our collection");
        browseCard.setOnMouseClicked(e -> navigateToScreen(new ProductListScreen(stage)));
        addCardHoverAnimation(browseCard);

        // View Cart Card
        VBox cartCard = createNavCard("🛒", "View Cart", "Check your selections");
        cartCard.setOnMouseClicked(e -> navigateToScreen(new CartScreen(stage)));
        addCardHoverAnimation(cartCard);

        cardsContainer.getChildren().addAll(browseCard, cartCard);

        root.getChildren().addAll(topBar, titleLabel, subtitleLabel, cardsContainer);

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

    private VBox createNavCard(String emoji, String title, String subtitle) {
        VBox card = new VBox(18);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(45));
        card.setMinWidth(350);
        card.setMinHeight(280);
        card.getStyleClass().add("nav-card");

        // Icon - Clean and Simple
        Label iconLabel = new Label(emoji);
        iconLabel.setStyle("-fx-font-size: 56px;");

        // Title
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("section-header");

        // Subtitle
        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.getStyleClass().add("body-text");

        card.getChildren().addAll(iconLabel, titleLabel, subtitleLabel);

        return card;
    }

    private void handleLogout() {
        // Clear any session data
        CartManager.getInstance().clearCart();
        
        // Navigate to login screen with fade transition
        FadeTransition fadeOut = new FadeTransition(Duration.millis(300), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            stage.setScene(new LoginScreen(stage).getScene());
        });
        fadeOut.play();
    }

    private void animateEntrance() {
        root.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(500), root);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.play();
    }

    private void addCardHoverAnimation(VBox card) {
        ScaleTransition scaleUp = new ScaleTransition(Duration.millis(200), card);
        scaleUp.setToX(1.05);
        scaleUp.setToY(1.05);

        ScaleTransition scaleDown = new ScaleTransition(Duration.millis(200), card);
        scaleDown.setToX(1.0);
        scaleDown.setToY(1.0);

        card.setOnMouseEntered(e -> scaleUp.playFromStart());
        card.setOnMouseExited(e -> scaleDown.playFromStart());
    }

    private void navigateToScreen(Object screen) {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            if (screen instanceof ProductListScreen) {
                stage.setScene(((ProductListScreen) screen).getScene());
            } else if (screen instanceof CartScreen) {
                stage.setScene(((CartScreen) screen).getScene());
            }
        });
        fadeOut.play();
    }

    public Scene getScene() {
        return scene;
    }
}
