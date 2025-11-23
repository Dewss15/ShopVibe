import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.image.*;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.animation.*;
import javafx.util.Duration;
import javafx.scene.effect.*;
import javafx.scene.paint.Color;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * ProductCardFactory - Reusable factory for creating styled product cards
 * Ensures consistent styling and proper CSS class application
 */
public class ProductCardFactory {
    
    /**
     * Format price as Indian Rupee currency
     */
    private static String formatINR(double amount) {
        NumberFormat formatter = NumberFormat.getCurrencyInstance(Locale.of("en", "IN"));
        return formatter.format(amount).replace("₹", "₹").replaceAll("\\.00$", "");
    }
    
    /**
     * Create a styled product card with all proper CSS classes
     * 
     * @param product The product to display
     * @param onAddToCart Callback when "Add to Cart" button is clicked
     * @return VBox containing the styled product card
     */
    public static VBox createCard(Product product, Runnable onAddToCart) {
        // Main card container
        VBox card = new VBox(14);
        card.setAlignment(Pos.TOP_CENTER);
        card.setPadding(new Insets(16));
        card.setMinWidth(260);
        card.setMinHeight(360);
        card.getStyleClass().add("product-card");
        
        // Image Container
        VBox imageContainer = new VBox();
        imageContainer.getStyleClass().add("product-image-container");
        imageContainer.setAlignment(Pos.CENTER);
        imageContainer.setPrefHeight(180);
        imageContainer.setMaxHeight(180);
        
        // Try to load product image from resources
        try {
            Image image = new Image(ProductCardFactory.class.getResourceAsStream(product.getImagePath()));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(220);
            imageView.setFitHeight(160);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);
            imageContainer.getChildren().add(imageView);
        } catch (Exception e) {
            // Fallback to emoji placeholder if image not found
            Label placeholder = new Label("📦");
            placeholder.setStyle("-fx-font-size: 48px;");
            imageContainer.getChildren().add(placeholder);
        }
        
        // Product Name
        Label nameLabel = new Label(product.getName());
        nameLabel.getStyleClass().add("product-name");
        nameLabel.setWrapText(true);
        nameLabel.setMaxWidth(230);
        nameLabel.setAlignment(Pos.CENTER);
        
        // Product Description
        Label descLabel = new Label(product.getDescription());
        descLabel.getStyleClass().add("product-description");
        descLabel.setWrapText(true);
        descLabel.setMaxWidth(230);
        descLabel.setMaxHeight(45);
        descLabel.setAlignment(Pos.CENTER);
        
        // Price Label
        Label priceLabel = new Label(formatINR(product.getPrice()));
        priceLabel.getStyleClass().add("product-price");
        
        // Add to Cart Button
        Button addButton = new Button("Add to Cart");
        addButton.getStyleClass().add("button-primary");
        addButton.setPrefWidth(200);
        addButton.setPrefHeight(42);
        addButton.setOnAction(e -> {
            if (onAddToCart != null) {
                onAddToCart.run();
                // Show toast notification
                showToast(card, product.getName() + " has been added to your cart!");
            }
        });
        
        // Add hover scale animation to button
        addButtonHoverAnimation(addButton);
        
        // Add hover lift effect to entire card
        addCardHoverAnimation(card);
        
        // Add all elements to card
        card.getChildren().addAll(
            imageContainer,
            nameLabel,
            descLabel,
            priceLabel,
            addButton
        );
        
        return card;
    }
    
    /**
     * Add hover scale animation to button
     */
    private static void addButtonHoverAnimation(Button button) {
        button.setOnMouseEntered(e -> {
            javafx.animation.ScaleTransition scale = new javafx.animation.ScaleTransition(javafx.util.Duration.millis(150), button);
            scale.setToX(1.05);
            scale.setToY(1.05);
            scale.play();
        });
        
        button.setOnMouseExited(e -> {
            javafx.animation.ScaleTransition scale = new javafx.animation.ScaleTransition(javafx.util.Duration.millis(150), button);
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });
    }
    
    /**
     * Add hover lift animation to card
     */
    private static void addCardHoverAnimation(VBox card) {
        card.setOnMouseEntered(e -> {
            javafx.animation.TranslateTransition lift = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(200), card);
            lift.setToY(-8);
            lift.play();
        });
        
        card.setOnMouseExited(e -> {
            javafx.animation.TranslateTransition lift = new javafx.animation.TranslateTransition(javafx.util.Duration.millis(200), card);
            lift.setToY(0);
            lift.play();
        });
    }
    
    /**
     * Create a product card and automatically add to cart on button click
     * 
     * @param product The product to display
     * @return VBox containing the styled product card
     */
    public static VBox createCard(Product product) {
        return createCard(product, () -> {
            CartManager.getInstance().addToCart(product);
        });
    }
    
    /**
     * Show a polished toast notification with glassmorphism effect
     * 
     * @param parent The parent node to attach the toast to
     * @param message The message to display
     */
    private static void showToast(VBox parent, String message) {
        try {
            // Find the root StackPane to overlay the toast
            javafx.scene.Parent root = parent.getScene().getRoot();
            
            System.out.println("🔍 Root type: " + root.getClass().getSimpleName());
            
            if (!(root instanceof StackPane)) {
                System.out.println("⚠️ Root is not StackPane, attempting to find one...");
                // If root is not StackPane, try to find one in the scene
                if (root instanceof Pane) {
                    root = findStackPaneRoot(root);
                }
            }
            
            if (root instanceof StackPane) {
                StackPane rootPane = (StackPane) root;
                
                System.out.println("✅ Found StackPane! Showing toast: " + message);
                
                // Create compact toast container
                HBox toastBox = new HBox(8);
                toastBox.setAlignment(Pos.CENTER);
                toastBox.setPadding(new Insets(10, 16, 10, 16));
                toastBox.setMaxWidth(320);
                toastBox.setStyle(
                    "-fx-background-color: rgba(59, 130, 246, 0.15);" +
                    "-fx-background-radius: 10;" +
                    "-fx-border-color: rgba(59, 130, 246, 0.5);" +
                    "-fx-border-width: 1.5;" +
                    "-fx-border-radius: 10;"
                );
                
                // Add subtle neon-blue glow effect
                DropShadow glow = new DropShadow();
                glow.setColor(Color.rgb(59, 130, 246, 0.6));
                glow.setRadius(20);
                glow.setSpread(0.3);
                toastBox.setEffect(glow);
                
                // Success icon - smaller
                Label iconLabel = new Label("✓");
                iconLabel.setStyle(
                    "-fx-font-size: 16px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-text-fill: #3B82F6;"
                );
                
                // Toast message label - smaller and more compact
                Label toastLabel = new Label(message);
                toastLabel.setStyle(
                    "-fx-font-size: 13px;" +
                    "-fx-font-weight: 600;" +
                    "-fx-text-fill: white;"
                );
                toastLabel.setWrapText(true);
                
                toastBox.getChildren().addAll(iconLabel, toastLabel);
                
                // Position at top center, above all content
                StackPane.setAlignment(toastBox, Pos.TOP_CENTER);
                StackPane.setMargin(toastBox, new Insets(15, 0, 0, 0));
                
                // Start invisible
                toastBox.setOpacity(0);
                toastBox.setTranslateY(-15);
                
                // Add to root
                rootPane.getChildren().add(toastBox);
                
                // Fade-in animation with slide down
                FadeTransition fadeIn = new FadeTransition(Duration.millis(250), toastBox);
                fadeIn.setFromValue(0);
                fadeIn.setToValue(1);
                
                TranslateTransition slideIn = new TranslateTransition(Duration.millis(250), toastBox);
                slideIn.setFromY(-15);
                slideIn.setToY(0);
                
                ParallelTransition showAnimation = new ParallelTransition(fadeIn, slideIn);
                
                // Fade-out animation after 2 seconds with slide up
                FadeTransition fadeOut = new FadeTransition(Duration.millis(300), toastBox);
                fadeOut.setFromValue(1);
                fadeOut.setToValue(0);
                fadeOut.setDelay(Duration.millis(2000));
                
                TranslateTransition slideOut = new TranslateTransition(Duration.millis(300), toastBox);
                slideOut.setFromY(0);
                slideOut.setToY(-15);
                slideOut.setDelay(Duration.millis(2000));
                
                ParallelTransition hideAnimation = new ParallelTransition(fadeOut, slideOut);
                hideAnimation.setOnFinished(e -> {
                    rootPane.getChildren().remove(toastBox);
                    System.out.println("🗑️ Toast removed");
                });
                
                // Play animations sequentially
                SequentialTransition sequence = new SequentialTransition(showAnimation, hideAnimation);
                sequence.play();
                
                System.out.println("🎬 Toast animation started");
                
            } else {
                System.err.println("❌ Could not find StackPane for toast overlay");
            }
        } catch (Exception e) {
            System.err.println("❌ Error showing toast: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * Helper method to find a StackPane in the scene hierarchy
     */
    private static javafx.scene.Parent findStackPaneRoot(javafx.scene.Parent node) {
        if (node instanceof StackPane) {
            return node;
        }
        if (node instanceof Pane) {
            Pane pane = (Pane) node;
            if (!pane.getChildren().isEmpty()) {
                for (javafx.scene.Node child : pane.getChildren()) {
                    if (child instanceof StackPane) {
                        return (StackPane) child;
                    }
                }
            }
        }
        return node;
    }
}
