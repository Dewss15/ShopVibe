import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.image.*;
import javafx.animation.*;
import javafx.util.Duration;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductListScreen {
    private Scene scene;
    private Stage stage;
    private StackPane root;
    private List<Product> products;
    private ThemeManager themeManager;

    public ProductListScreen(Stage stage) {
        this.stage = stage;
        this.themeManager = ThemeManager.getInstance();
        initializeProducts();
        createScene();
    }

    private void initializeProducts() {
        products = new ArrayList<>();
        products.add(new Product(1, "Neon Hoodie", 1499, "/assets/hoodie.jpeg", "Premium glow-in-dark streetwear hoodie"));
        products.add(new Product(2, "Cyber Sneakers", 3499, "/assets/shoes.jpeg", "LED-powered futuristic running shoes"));
        products.add(new Product(3, "RGB Gaming Headphones", 2499, "/assets/headphone.jpeg", "7.1 surround sound with customizable RGB"));
        products.add(new Product(4, "Glow Backpack", 999, "/assets/bag.jpeg", "Water-resistant with LED strips"));
        products.add(new Product(5, "Smart Neon Watch", 1299, "/assets/watch.jpeg", "Fitness tracker with AMOLED display"));
        products.add(new Product(6, "Holographic Sunglasses", 799, "/assets/glasses.jpeg", "UV protection with holographic lenses"));
        products.add(new Product(7, "Wireless Earbuds Pro", 1599, "/assets/earbuds.jpeg", "ANC with 30hr battery life"));
        products.add(new Product(8, "Thermal Water Bottle", 1199, "/assets/bottle.jpeg", "Temperature display smart bottle"));
        products.add(new Product(9, "LED Desk Lamp", 899, "/assets/lamp.jpeg", "RGB mood lighting desk lamp"));
        products.add(new Product(10, "Anime Neon Light", 1599, "/assets/light.jpeg", "Customizable neon sign LED strip"));
        products.add(new Product(11, "Designer Phone Cases", 249, "/assets/glasses.jpeg", "Aesthetic protective phone cases"));
        products.add(new Product(12, "Portable Mini Projector", 2999, "/assets/headphone.jpeg", "1080p HD portable projector"));
        products.add(new Product(13, "USB Desk Fan", 499, "/assets/fan.jpeg", "Quiet cooling desk fan with LED"));
        products.add(new Product(14, "Bluetooth Speaker Bar", 1799, "/assets/speaker_bar.jpeg", "Premium sound bar with bass boost"));
    }

    private void createScene() {
        // Main content container with dynamic sizing
        VBox contentBox = new VBox(25);
        contentBox.getStyleClass().add("scene-container");
        contentBox.setAlignment(Pos.TOP_CENTER);
        contentBox.setPadding(new Insets(35));
        contentBox.setPrefHeight(Region.USE_COMPUTED_SIZE);
        contentBox.setMaxHeight(Region.USE_PREF_SIZE);

        // Header with Navigation
        HBox header = createHeader();

        // Title
        Label titleLabel = new Label("Our Products");
        titleLabel.getStyleClass().add("title-hero");

        // Products Grid - 4 columns
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(20);
        grid.setVgap(20);

        int col = 0;
        int row = 0;
        for (Product product : products) {
            VBox productCard = ProductCardFactory.createCard(product, () -> {
                CartManager.getInstance().addToCart(product);
                // Show confirmation feedback
                System.out.println("Added " + product.getName() + " to cart");
            });
            grid.add(productCard, col, row);
            col++;
            if (col == 4) {
                col = 0;
                row++;
            }
        }

        contentBox.getChildren().addAll(header, titleLabel, grid);
        
        // Wrap entire content in ScrollPane for proper overflow handling
        ScrollPane mainScrollPane = new ScrollPane(contentBox);
        mainScrollPane.setFitToWidth(true);
        mainScrollPane.setPannable(true);
        mainScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        mainScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        mainScrollPane.getStyleClass().add("app-scroll-pane");
        
        // Wrap in StackPane for toast overlay support
        root = new StackPane();
        root.getChildren().add(mainScrollPane);

        scene = new Scene(root, 1280, 800);
        themeManager.applyTheme(scene);

        animateEntrance(contentBox);
    }

    private HBox createHeader() {
        HBox header = new HBox(15);
        header.setAlignment(Pos.CENTER_LEFT);

        Button backButton = new Button("← Home");
        backButton.getStyleClass().add("button-secondary");
        backButton.setPrefHeight(40);
        backButton.setOnAction(e -> navigateToScreen(new HomeScreen(stage)));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button cartButton = new Button("🛒 Cart");
        cartButton.getStyleClass().add("button-primary");
        cartButton.setPrefHeight(40);
        cartButton.setOnAction(e -> navigateToScreen(new CartScreen(stage)));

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

        header.getChildren().addAll(backButton, spacer, cartButton, themeToggle, logoutButton);
        return header;
    }
    
    private void handleLogout() {
        // Clear cart and session data
        CartManager.getInstance().clearCart();
        
        // Navigate to login screen
        FadeTransition fadeOut = new FadeTransition(Duration.millis(300), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            stage.setScene(new LoginScreen(stage).getScene());
        });
        fadeOut.play();
    }

    // Product cards now created by ProductCardFactory

    private void animateEntrance(VBox contentBox) {
        contentBox.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(400), contentBox);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.play();
    }

    private void animateAddToCart(Button button) {
        String originalText = button.getText();
        button.setText("✓ Added!");
        
        Timeline reset = new Timeline(new KeyFrame(Duration.millis(1500), e -> button.setText(originalText)));
        reset.play();
    }

    private void navigateToScreen(Object screen) {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            if (screen instanceof HomeScreen) {
                stage.setScene(((HomeScreen) screen).getScene());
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

