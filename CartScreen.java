import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.beans.property.*;
import java.text.NumberFormat;
import java.util.Locale;

public class CartScreen {
    private Scene scene;
    private Stage stage;
    private VBox root;
    private TableView<CartItem> table;
    private Label totalLabel;
    private ThemeManager themeManager;

    public CartScreen(Stage stage) {
        this.stage = stage;
        this.themeManager = ThemeManager.getInstance();
        createScene();
    }

    private String formatINR(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.of("en", "IN"));
        return formatter.format(amount).replace("₹", "₹").replaceAll("\\.00$", "");
    }

    private void createScene() {
        root = new VBox(25);
        root.getStyleClass().add("scene-container");
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(35));
        
        // Remove fixed height constraints for dynamic sizing
        root.setPrefHeight(Region.USE_COMPUTED_SIZE);
        root.setMaxHeight(Region.USE_PREF_SIZE);

        // Header with Logout
        HBox header = createHeaderWithLogout();

        // Title
        Label titleLabel = new Label("Shopping Cart");
        titleLabel.getStyleClass().add("title-hero");

        // Cart Container - Clean Card
        VBox cartContainer = new VBox(20);
        cartContainer.getStyleClass().add("glass-card");
        cartContainer.setPadding(new Insets(30));
        cartContainer.setMaxWidth(800);

        // Table - Clean Styling (dynamic height)
        table = new TableView<>();
        table.getStyleClass().add("table-view");
        table.setPrefHeight(Region.USE_COMPUTED_SIZE);
        table.setMaxHeight(600); // Max height before scrolling

        // Columns
        TableColumn<CartItem, String> nameCol = new TableColumn<>("Product");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameCol.setMinWidth(280);

        TableColumn<CartItem, Double> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setMinWidth(140);

        TableColumn<CartItem, Integer> quantityCol = new TableColumn<>("Quantity");
        quantityCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        quantityCol.setMinWidth(140);

        TableColumn<CartItem, Double> subtotalCol = new TableColumn<>("Subtotal");
        subtotalCol.setCellValueFactory(new PropertyValueFactory<>("subtotal"));
        subtotalCol.setMinWidth(140);

        table.getColumns().add(nameCol);
        table.getColumns().add(priceCol);
        table.getColumns().add(quantityCol);
        table.getColumns().add(subtotalCol);
        loadCartItems();

        // Total Section - Clean Design
        HBox totalBox = new HBox(20);
        totalBox.setAlignment(Pos.CENTER_RIGHT);
        totalBox.setPadding(new Insets(15, 0, 0, 0));

        Label totalTextLabel = new Label("Total:");
        totalTextLabel.getStyleClass().add("section-header");

        totalLabel = new Label(formatINR(CartManager.getInstance().getTotal()));
        totalLabel.getStyleClass().add("price-label");
        totalLabel.setStyle("-fx-font-size: 28px;");

        totalBox.getChildren().addAll(totalTextLabel, totalLabel);

        // Buttons - Clean Layout
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(15, 0, 0, 0));

        Button removeButton = new Button("Remove Selected");
        removeButton.getStyleClass().add("button-secondary");
        removeButton.setPrefHeight(45);
        removeButton.setOnAction(e -> {
            CartItem selected = table.getSelectionModel().getSelectedItem();
            if (selected != null) {
                removeItem(selected);
            }
        });

        Button continueButton = new Button("← Continue Shopping");
        continueButton.getStyleClass().add("button-secondary");
        continueButton.setPrefHeight(45);
        continueButton.setOnAction(e -> navigateToScreen(new ProductListScreen(stage)));

        Button checkoutButton = new Button("Checkout");
        checkoutButton.getStyleClass().add("button-primary");
        checkoutButton.setPrefHeight(45);
        checkoutButton.setPrefWidth(180);
        checkoutButton.setOnAction(e -> navigateToScreen(new CheckoutScreen(stage)));

        buttonBox.getChildren().addAll(removeButton, continueButton, checkoutButton);

        cartContainer.getChildren().addAll(table, totalBox, buttonBox);
        root.getChildren().addAll(header, titleLabel, cartContainer);

        // Wrap in ScrollPane for overflow handling
        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("app-scroll-pane");

        scene = new Scene(scrollPane, 1000, 800);
        themeManager.applyTheme(scene);

        animateEntrance();
    }

    private HBox createHeaderWithLogout() {
        HBox header = new HBox(15);
        header.setAlignment(Pos.CENTER_LEFT);

        Button backButton = new Button("← Home");
        backButton.getStyleClass().add("button-secondary");
        backButton.setPrefHeight(40);
        backButton.setOnAction(e -> navigateToScreen(new HomeScreen(stage)));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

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

        header.getChildren().addAll(backButton, spacer, themeToggle, logoutButton);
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

    private void loadCartItems() {
        table.getItems().clear();
        CartManager cartManager = CartManager.getInstance();
        
        for (var entry : cartManager.getCartItems().entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            table.getItems().add(new CartItem(
                product.getName(),
                product.getPrice(),
                quantity,
                product.getPrice() * quantity,
                product
            ));
        }
    }

    private void removeItem(CartItem item) {
        CartManager.getInstance().removeFromCart(item.getProduct());
        loadCartItems();
        totalLabel.setText(formatINR(CartManager.getInstance().getTotal()));
    }

    private void animateEntrance() {
        root.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(400), root);
        fade.setFromValue(0.0);
        fade.setToValue(1.0);
        fade.play();
    }

    private void navigateToScreen(Object screen) {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            if (screen instanceof HomeScreen) {
                stage.setScene(((HomeScreen) screen).getScene());
            } else if (screen instanceof ProductListScreen) {
                stage.setScene(((ProductListScreen) screen).getScene());
            } else if (screen instanceof CheckoutScreen) {
                stage.setScene(((CheckoutScreen) screen).getScene());
            }
        });
        fadeOut.play();
    }

    public Scene getScene() {
        return scene;
    }

    public static class CartItem {
        private final StringProperty name;
        private final DoubleProperty price;
        private final IntegerProperty quantity;
        private final DoubleProperty subtotal;
        private final Product product;

        public CartItem(String name, double price, int quantity, double subtotal, Product product) {
            this.name = new SimpleStringProperty(name);
            this.price = new SimpleDoubleProperty(price);
            this.quantity = new SimpleIntegerProperty(quantity);
            this.subtotal = new SimpleDoubleProperty(subtotal);
            this.product = product;
        }

        public String getName() { return name.get(); }
        public double getPrice() { return price.get(); }
        public int getQuantity() { return quantity.get(); }
        public double getSubtotal() { return subtotal.get(); }
        public Product getProduct() { return product; }

        public StringProperty nameProperty() { return name; }
        public DoubleProperty priceProperty() { return price; }
        public IntegerProperty quantityProperty() { return quantity; }
        public DoubleProperty subtotalProperty() { return subtotal; }
    }
}
