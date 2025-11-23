import javafx.scene.Scene;
import java.util.ArrayList;
import java.util.List;

/**
 * ThemeManager - Premium theme management system with dual theme support
 * Manages Dark/Light mode switching across all application scenes
 */
public class ThemeManager {
    private static ThemeManager instance;
    private boolean isDarkMode = true; // Start with dark mode
    private List<Scene> registeredScenes = new ArrayList<>();
    
    // Premium CSS theme paths
    private static final String DARK_THEME = "/styles/shopvibe-dark.css";
    private static final String LIGHT_THEME = "/styles/shopvibe-light.css";
    
    private ThemeManager() {}
    
    /**
     * Get singleton instance
     */
    public static ThemeManager getInstance() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }
    
    /**
     * Check if dark mode is active
     */
    public boolean isDarkMode() {
        return isDarkMode;
    }
    
    /**
     * Get current theme name
     */
    public String getCurrentTheme() {
        return isDarkMode ? "Dark" : "Light";
    }
    
    /**
     * Toggle between dark and light themes and update all scenes
     */
    public void toggleTheme() {
        isDarkMode = !isDarkMode;
        // Update all registered scenes
        for (Scene scene : registeredScenes) {
            applyTheme(scene);
        }
    }
    
    /**
     * Apply the current theme to a scene
     * Automatically registers scene for theme updates
     */
    public void applyTheme(Scene scene) {
        if (scene == null) {
            System.err.println("ThemeManager: Cannot apply theme to null scene");
            return;
        }
        
        // Register scene if not already registered
        if (!registeredScenes.contains(scene)) {
            registeredScenes.add(scene);
        }
        
        // Clear all existing stylesheets
        scene.getStylesheets().clear();
        
        // Get the appropriate theme CSS file
        String themePath = isDarkMode ? DARK_THEME : LIGHT_THEME;
        
        try {
            // Load CSS from resources
            String cssUrl = getClass().getResource(themePath).toExternalForm();
            scene.getStylesheets().add(cssUrl);
            System.out.println("ThemeManager: Applied " + getCurrentTheme() + " theme");
        } catch (Exception e) {
            System.err.println("ThemeManager: Failed to load CSS from " + themePath);
            e.printStackTrace();
            
            // Fallback to theme.css in root if resource loading fails
            try {
                String fallbackCss = getClass().getResource("theme.css").toExternalForm();
                scene.getStylesheets().add(fallbackCss);
                System.out.println("ThemeManager: Using fallback theme.css");
            } catch (Exception ex) {
                System.err.println("ThemeManager: Critical - No CSS files found!");
            }
        }
        
        // Add scene-container class to root if not present
        if (!scene.getRoot().getStyleClass().contains("scene-container")) {
            scene.getRoot().getStyleClass().add("scene-container");
        }
    }
    
    /**
     * Unregister a scene (call when scene is disposed)
     */
    public void unregisterScene(Scene scene) {
        registeredScenes.remove(scene);
    }
    
    /**
     * Clear all registered scenes
     */
    public void clearRegisteredScenes() {
        registeredScenes.clear();
    }
}
