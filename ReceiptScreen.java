import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.text.NumberFormat;
import java.util.Locale;

public class ReceiptScreen {
    private Scene scene;
    private Stage stage;
    private StackPane root;
    private VBox contentRoot;
    private String customerName;
    private String customerAddress;
    private String customerPhone;
    private ThemeManager themeManager;

    public ReceiptScreen(Stage stage, String name, String address, String phone) {
        this.stage = stage;
        this.customerName = name;
        this.customerAddress = address;
        this.customerPhone = phone;
        this.themeManager = ThemeManager.getInstance();
        createScene();
    }

    private String formatINR(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.of("en", "IN"));
        return formatter.format(amount).replace("₹", "₹").replaceAll("\\.00$", "");
    }

    private void createScene() {
        // Main StackPane for overlay support
        root = new StackPane();
        
        // Content VBox with dynamic sizing
        contentRoot = new VBox(30);
        contentRoot.setAlignment(Pos.TOP_CENTER);
        contentRoot.setPadding(new Insets(45));
        contentRoot.setPrefHeight(Region.USE_COMPUTED_SIZE);
        contentRoot.setMaxHeight(Region.USE_PREF_SIZE);

        // Theme Toggle
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.TOP_RIGHT);
        
        Button themeToggle = new Button(themeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
        themeToggle.getStyleClass().add("theme-toggle");
        themeToggle.setOnAction(e -> {
            themeManager.toggleTheme();
            themeToggle.setText(themeManager.isDarkMode() ? "☀️ Light" : "🌙 Dark");
            themeManager.applyTheme(scene);
        });
        topBar.getChildren().add(themeToggle);

        // Receipt Container - Clean Card (NO success icon/message here)
        VBox receiptBox = new VBox(20);
        receiptBox.getStyleClass().add("glass-card");
        receiptBox.setPadding(new Insets(35));
        receiptBox.setMaxWidth(700);
        receiptBox.setAlignment(Pos.CENTER_LEFT);

        // Receipt Header
        Label receiptTitle = new Label("Order Receipt");
        receiptTitle.getStyleClass().add("section-header");
        receiptTitle.setStyle("-fx-font-size: 28px;");

        // Order ID
        String orderId = generateOrderId();
        Label orderIdLabel = new Label("Order ID: " + orderId);
        orderIdLabel.getStyleClass().add("body-text");
        orderIdLabel.setStyle("-fx-font-weight: 600; -fx-font-size: 15px;");

        // Date & Time
        String dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, yyyy - hh:mm a"));
        Label dateLabel = new Label(dateTime);
        dateLabel.getStyleClass().add("body-text");

        Separator sep1 = new Separator();
        sep1.getStyleClass().add("separator");

        // Customer Information
        VBox customerBox = new VBox(10);
        customerBox.setStyle("-fx-padding: 15px;");

        Label customerHeader = new Label("Customer Details");
        customerHeader.getStyleClass().add("section-header");
        customerHeader.setStyle("-fx-font-size: 18px;");

        Label nameLabel = new Label("Name: " + customerName);
        nameLabel.getStyleClass().add("body-text");

        Label addressLabel = new Label("Address: " + customerAddress);
        addressLabel.getStyleClass().add("body-text");
        addressLabel.setWrapText(true);

        Label phoneLabel = new Label("Phone: " + customerPhone);
        phoneLabel.getStyleClass().add("body-text");

        customerBox.getChildren().addAll(customerHeader, nameLabel, addressLabel, phoneLabel);

        Separator sep2 = new Separator();
        sep2.getStyleClass().add("separator");

        // Order Items
        VBox itemsBox = new VBox(12);
        itemsBox.setStyle("-fx-padding: 15px;");

        Label itemsHeader = new Label("Order Items");
        itemsHeader.getStyleClass().add("section-header");
        itemsHeader.setStyle("-fx-font-size: 18px;");
        itemsBox.getChildren().add(itemsHeader);

        CartManager cartManager = CartManager.getInstance();
        for (var entry : cartManager.getCartItems().entrySet()) {
            Product product = entry.getKey();
            int quantity = entry.getValue();
            
            HBox itemRow = new HBox(15);
            itemRow.setAlignment(Pos.CENTER_LEFT);
            
            Label itemLabel = new Label(product.getName() + " x" + quantity);
            itemLabel.getStyleClass().add("body-text");
            
            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);
            
            Label itemPrice = new Label(formatINR(product.getPrice() * quantity));
            itemPrice.getStyleClass().add("body-text");
            itemPrice.setStyle("-fx-font-weight: 600;");
            
            itemRow.getChildren().addAll(itemLabel, spacer, itemPrice);
            itemsBox.getChildren().add(itemRow);
        }

        Separator sep3 = new Separator();
        sep3.getStyleClass().add("separator");

        // Total
        HBox totalBox = new HBox(20);
        totalBox.setAlignment(Pos.CENTER);
        totalBox.setStyle("-fx-padding: 15px;");

        Label totalTextLabel = new Label("Total Paid:");
        totalTextLabel.getStyleClass().add("section-header");
        totalTextLabel.setStyle("-fx-font-size: 24px;");

        Label totalAmountLabel = new Label(formatINR(cartManager.getTotal()));
        totalAmountLabel.getStyleClass().add("price-label");
        totalAmountLabel.setStyle("-fx-font-size: 32px;");

        totalBox.getChildren().addAll(totalTextLabel, totalAmountLabel);

        receiptBox.getChildren().addAll(
            receiptTitle,
            orderIdLabel,
            dateLabel,
            sep1,
            customerBox,
            sep2,
            itemsBox,
            sep3,
            totalBox
        );

        // Back to Home Button
        Button homeButton = new Button("Back to Home");
        homeButton.getStyleClass().add("button-primary");
        homeButton.setPrefHeight(50);
        homeButton.setPrefWidth(240);
        homeButton.setOnAction(e -> {
            cartManager.clearCart();
            navigateToScreen(new HomeScreen(stage));
        });

        contentRoot.getChildren().addAll(topBar, receiptBox, homeButton);
        
        // Wrap content in ScrollPane for overflow handling
        ScrollPane scrollPane = new ScrollPane(contentRoot);
        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.getStyleClass().add("app-scroll-pane");
        
        root.getChildren().add(scrollPane);

        scene = new Scene(root, 1000, 800);
        themeManager.applyTheme(scene);

        // Show success modal AFTER scene is created
        showSuccessModal();
    }

    private String generateOrderId() {
        return "SV" + System.currentTimeMillis() % 100000;
    }

    private void showSuccessModal() {
        // Show success modal dialog with glassmorphism
        ModalDialog modal = ModalDialog.create(
            "Order Placed Successfully!",
            "Thank you for shopping with ShopVibe",
            "Continue",
            null // No action needed on close
        );
        
        // Small delay for smooth appearance
        PauseTransition delay = new PauseTransition(Duration.millis(300));
        delay.setOnFinished(e -> modal.show(root));
        delay.play();
    }

    private void navigateToScreen(Object screen) {
        FadeTransition fadeOut = new FadeTransition(Duration.millis(300), contentRoot);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setOnFinished(e -> {
            if (screen instanceof HomeScreen) {
                stage.setScene(((HomeScreen) screen).getScene());
            }
        });
        fadeOut.play();
    }

    public Scene getScene() {
        return scene;
    }
}
