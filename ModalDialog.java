import javafx.animation.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

/**
 * ModalDialog - Glassmorphism Modal with Neon Theme
 * Provides a premium, modern dialog overlay for ShopVibe
 */
public class ModalDialog {
    private StackPane overlay;
    private VBox modalBox;
    private Runnable onClose;

    /**
     * Create a modal dialog with glassmorphism design
     * @param title Main title text
     * @param subtitle Optional subtitle/description
     * @param buttonText Text for the action button
     * @param onClose Callback when dialog closes
     */
    public static ModalDialog create(String title, String subtitle, String buttonText, Runnable onClose) {
        return new ModalDialog(title, subtitle, buttonText, onClose);
    }

    private ModalDialog(String title, String subtitle, String buttonText, Runnable onClose) {
        this.onClose = onClose;
        createModal(title, subtitle, buttonText);
    }

    private void createModal(String title, String subtitle, String buttonText) {
        // Overlay container - transparent, NO background dimming
        overlay = new StackPane();
        overlay.setPickOnBounds(true);
        overlay.setStyle("-fx-background-color: transparent;");

        // Modal card with glassmorphism
        modalBox = new VBox(20);
        modalBox.getStyleClass().add("neon-modal");
        modalBox.setAlignment(Pos.CENTER);
        modalBox.setPadding(new Insets(30));
        modalBox.setMaxWidth(420);
        modalBox.setMaxHeight(Region.USE_PREF_SIZE);

        // Icon - Success checkmark with neon glow
        Label icon = new Label("✓");
        icon.setStyle(
            "-fx-font-size: 64px;" +
            "-fx-text-fill: white;" +
            "-fx-effect: dropshadow(gaussian, rgba(52, 152, 255, 0.9), 20, 0.7, 0, 0);"
        );

        // Title - Large, white, with shadow
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("modal-title");
        titleLabel.setWrapText(true);
        titleLabel.setAlignment(Pos.CENTER);
        titleLabel.setMaxWidth(360);

        // Subtitle - Smaller, softer white
        Label subtitleLabel = null;
        if (subtitle != null && !subtitle.isEmpty()) {
            subtitleLabel = new Label(subtitle);
            subtitleLabel.getStyleClass().add("modal-subtitle");
            subtitleLabel.setWrapText(true);
            subtitleLabel.setAlignment(Pos.CENTER);
            subtitleLabel.setMaxWidth(360);
        }

        // Action button - Primary style with neon glow
        Button actionButton = new Button(buttonText);
        actionButton.getStyleClass().addAll("button-primary", "modal-button");
        actionButton.setPrefHeight(48);
        actionButton.setPrefWidth(200);
        actionButton.setOnAction(e -> closeModal());

        // Add children
        if (subtitleLabel != null) {
            modalBox.getChildren().addAll(icon, titleLabel, subtitleLabel, actionButton);
        } else {
            modalBox.getChildren().addAll(icon, titleLabel, actionButton);
        }

        overlay.getChildren().add(modalBox);
        StackPane.setAlignment(modalBox, Pos.CENTER);

        // Initial state - hidden for animation
        overlay.setOpacity(0);
        modalBox.setScaleX(0.94);
        modalBox.setScaleY(0.94);
        modalBox.setTranslateY(10);
    }

    /**
     * Show the modal with smooth animations
     * @param parent StackPane to add the modal overlay to
     */
    public void show(StackPane parent) {
        parent.getChildren().add(overlay);

        // Fade in overlay
        FadeTransition fadeIn = new FadeTransition(Duration.millis(300), overlay);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);

        // Scale up modal
        ScaleTransition scaleIn = new ScaleTransition(Duration.millis(300), modalBox);
        scaleIn.setFromX(0.94);
        scaleIn.setFromY(0.94);
        scaleIn.setToX(1.0);
        scaleIn.setToY(1.0);

        // Slide up effect
        TranslateTransition slideUp = new TranslateTransition(Duration.millis(300), modalBox);
        slideUp.setFromY(10);
        slideUp.setToY(0);

        // Play all animations together
        ParallelTransition showAnimation = new ParallelTransition(fadeIn, scaleIn, slideUp);
        showAnimation.setInterpolator(Interpolator.EASE_OUT);
        showAnimation.play();
    }

    /**
     * Close the modal with smooth animations
     */
    private void closeModal() {
        // Fade out overlay
        FadeTransition fadeOut = new FadeTransition(Duration.millis(250), overlay);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);

        // Scale down modal
        ScaleTransition scaleOut = new ScaleTransition(Duration.millis(250), modalBox);
        scaleOut.setToX(0.94);
        scaleOut.setToY(0.94);

        // Slide down effect
        TranslateTransition slideDown = new TranslateTransition(Duration.millis(250), modalBox);
        slideDown.setToY(10);

        // Play all animations together
        ParallelTransition closeAnimation = new ParallelTransition(fadeOut, scaleOut, slideDown);
        closeAnimation.setInterpolator(Interpolator.EASE_IN);
        closeAnimation.setOnFinished(e -> {
            // Remove from parent and execute callback
            ((StackPane) overlay.getParent()).getChildren().remove(overlay);
            if (onClose != null) {
                onClose.run();
            }
        });
        closeAnimation.play();
    }

    /**
     * Get the overlay node (for adding to parent)
     */
    public StackPane getOverlay() {
        return overlay;
    }
}
