import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;
import java.text.NumberFormat;
import java.util.Locale;

public class CheckoutScreen {
    private Scene scene;
    private Stage stage;
    private VBox root;
    private ThemeManager themeManager;

    public CheckoutScreen(Stage stage) {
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

        // Theme Toggle and Logout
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

        // Title
        Label titleLabel = new Label("Checkout");
        titleLabel.getStyleClass().add("title-hero");

        Label subtitleLabel = new Label("Complete your order");
        subtitleLabel.getStyleClass().add("subtitle-text");

        // Form Container - Clean Card
        VBox formContainer = new VBox(20);
        formContainer.getStyleClass().add("glass-card");
        formContainer.setPadding(new Insets(35));
        formContainer.setMaxWidth(650);
        formContainer.setAlignment(Pos.CENTER);

        // Customer Information
        Label infoLabel = new Label("Customer Information");
        infoLabel.getStyleClass().add("section-header");

        // Name Field
        VBox nameBox = new VBox(8);
        Label nameLabel = new Label("Full Name");
        nameLabel.getStyleClass().add("body-text");
        nameLabel.setStyle("-fx-font-weight: 500;");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your full name");
        nameField.getStyleClass().add("modern-field");
        nameField.setPrefHeight(45);
        nameBox.getChildren().addAll(nameLabel, nameField);

        // Address Field
        VBox addressBox = new VBox(8);
        Label addressLabel = new Label("Delivery Address");
        addressLabel.getStyleClass().add("body-text");
        addressLabel.setStyle("-fx-font-weight: 500;");
        TextArea addressArea = new TextArea();
        addressArea.setPromptText("Enter your delivery address");
        addressArea.getStyleClass().add("modern-field");
        addressArea.setPrefRowCount(3);
        addressArea.setWrapText(true);
        addressBox.getChildren().addAll(addressLabel, addressArea);

        // Phone Field
        VBox phoneBox = new VBox(8);
        Label phoneLabel = new Label("Phone Number");
        phoneLabel.getStyleClass().add("body-text");
        phoneLabel.setStyle("-fx-font-weight: 500;");
        TextField phoneField = new TextField();
        phoneField.setPromptText("Enter your phone number");
        phoneField.getStyleClass().add("modern-field");
        phoneField.setPrefHeight(45);
        phoneBox.getChildren().addAll(phoneLabel, phoneField);

        // Order Summary - Clean Design
        VBox summaryBox = new VBox(15);
        summaryBox.setStyle("-fx-padding: 20px; -fx-background-color: transparent;");

        Label summaryLabel = new Label("Order Summary");
        summaryLabel.getStyleClass().add("section-header");
        summaryLabel.setStyle("-fx-font-size: 20px;");

        VBox itemsList = new VBox(10);
        CartManager cartManager = CartManager.getInstance();
        
        for (var entry : cartManager.getCartItems().entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            
            HBox itemRow = new HBox(15);
            itemRow.setAlignment(Pos.CENTER_LEFT);
            
            Label itemName = new Label(product.getName() + " x" + quantity);
            itemName.getStyleClass().add("body-text");
            
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);
            
            Label itemPrice = new Label(formatINR(product.getPrice() * quantity));
            itemPrice.getStyleClass().add("body-text");
            itemPrice.setStyle("-fx-font-weight: 600;");
            
            itemRow.getChildren().addAll(itemName, spacer, itemPrice);
            itemsList.getChildren().add(itemRow);
        }

        Separator separator = new Separator();
        separator.getStyleClass().add("separator");

        HBox totalRow = new HBox(15);
        totalRow.setAlignment(Pos.CENTER_LEFT);
        Label totalLabel = new Label("Total:");
        totalLabel.getStyleClass().add("section-header");
        totalLabel.setStyle("-fx-font-size: 22px;");
        Region totalSpacer = new Region();
        HBox.setHgrow(totalSpacer, Priority.ALWAYS);
        Label totalAmount = new Label(formatINR(cartManager.getTotal()));
        totalAmount.getStyleClass().add("price-label");
        totalAmount.setStyle("-fx-font-size: 26px;");
        totalRow.getChildren().addAll(totalLabel, totalSpacer, totalAmount);

        summaryBox.getChildren().addAll(summaryLabel, itemsList, separator, totalRow);

        // Error Label
        Label errorLabel = new Label();
        errorLabel.getStyleClass().add("error-text");
        errorLabel.setVisible(false);

        // Buttons
        HBox buttonBox = new HBox(15);
        buttonBox.setAlignment(Pos.CENTER);

        Button backButton = new Button("← Back to Cart");
        backButton.getStyleClass().add("button-secondary");
        backButton.setPrefHeight(48);
        backButton.setOnAction(e -> navigateToScreen(new CartScreen(stage)));

        Button placeOrderButton = new Button("Place Order");
        placeOrderButton.getStyleClass().add("button-primary");
        placeOrderButton.setPrefHeight(48);
        placeOrderButton.setPrefWidth(180);
        placeOrderButton.setOnAction(e -> {
            String name = nameField.getText().trim();
            String address = addressArea.getText().trim();
            String phone = phoneField.getText().trim();

            if (name.isEmpty() || address.isEmpty() || phone.isEmpty()) {
                errorLabel.setText("Please fill in all fields");
                errorLabel.setVisible(true);
                shakeNode(formContainer);
            } else if (!phone.matches("\\d{10}")) {
                errorLabel.setText("Phone number must be 10 digits");
                errorLabel.setVisible(true);
                shakeNode(phoneBox);
            } else {
                errorLabel.setVisible(false);
                navigateToScreen(new ReceiptScreen(stage, name, address, phone));
            }
        });

        buttonBox.getChildren().addAll(backButton, placeOrderButton);

        formContainer.getChildren().addAll(
            infoLabel,
            nameBox,
            addressBox,
            phoneBox,
            summaryBox,
            errorLabel,
            buttonBox
        );

        root.getChildren().addAll(topBar, titleLabel, subtitleLabel, formContainer);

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

    private void animateEntrance() {
        root.setOpacity(0);
        FadeTransition fade = new FadeTransition(Duration.millis(400), root);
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

    private void navigateToScreen(Object screen) {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            if (screen instanceof CartScreen) {
                stage.setScene(((CartScreen) screen).getScene());
            } else if (screen instanceof ReceiptScreen) {
                stage.setScene(((ReceiptScreen) screen).getScene());
            }
        });
        fadeOut.play();
    }

    public Scene getScene() {
        return scene;
    }
}
