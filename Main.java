import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Main Application Class
 * Entry point for the Online Shopping Simulation
 * Launches the JavaFX application and initializes the login screen
 */
public class Main extends Application {
    
    @Override
    public void start(Stage primaryStage) {
        // Set application title
        primaryStage.setTitle("ShopVibe - Online Shopping");
        
        // Create and set initial screen (IndexScreen - Landing Page)
        IndexScreen indexScreen = new IndexScreen(primaryStage);
        primaryStage.setScene(indexScreen.getScene());
        
        // Configure stage properties
        primaryStage.setResizable(true);
        primaryStage.setMinWidth(1000);
        primaryStage.setMinHeight(700);
        
        // Show the stage
        primaryStage.show();
    }
    
    /**
     * Main method - launches the JavaFX application
     */
    public static void main(String[] args) {
        launch(args);
    }
}
