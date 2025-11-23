/**
 * Product Model Class
 * Represents a product in the online shopping system
 */
public class Product {
    // Product attributes
    private int id;
    private String name;
    private double price;
    private String imagePath;
    private String description;
    
    // Constructor
    public Product(int id, String name, double price, String imagePath, String description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.imagePath = imagePath;
        this.description = description;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public String getImagePath() {
        return imagePath;
    }
    
    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    // Override toString for easier debugging
    @Override
    public String toString() {
        return name + " - $" + price;
    }
}
