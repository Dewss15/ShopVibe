import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * CartManager Class
 * Manages shopping cart operations - add, remove, calculate totals
 */
public class CartManager {
    // Singleton instance
    private static CartManager instance;
    
    // Cart storage: Product -> Quantity
    private Map<Product, Integer> cartItems;
    
    // Private constructor for singleton pattern
    private CartManager() {
        cartItems = new HashMap<>();
    }
    
    // Get singleton instance
    public static CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }
    
    /**
     * Add product to cart
     * If product exists, increment quantity
     */
    public void addToCart(Product product) {
        if (cartItems.containsKey(product)) {
            cartItems.put(product, cartItems.get(product) + 1);
        } else {
            cartItems.put(product, 1);
        }
    }
    
    /**
     * Remove product from cart completely
     */
    public void removeFromCart(Product product) {
        cartItems.remove(product);
    }
    
    /**
     * Decrease product quantity by 1
     * If quantity becomes 0, remove from cart
     */
    public void decreaseQuantity(Product product) {
        if (cartItems.containsKey(product)) {
            int currentQty = cartItems.get(product);
            if (currentQty > 1) {
                cartItems.put(product, currentQty - 1);
            } else {
                cartItems.remove(product);
            }
        }
    }
    
    /**
     * Get all cart items
     */
    public Map<Product, Integer> getCartItems() {
        return cartItems;
    }
    
    /**
     * Get quantity of specific product
     */
    public int getQuantity(Product product) {
        return cartItems.getOrDefault(product, 0);
    }
    
    /**
     * Calculate total price of all items in cart
     */
    public double getTotal() {
        double total = 0.0;
        for (Map.Entry<Product, Integer> entry : cartItems.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }
    
    /**
     * Get total number of items in cart
     */
    public int getTotalItems() {
        int count = 0;
        for (int qty : cartItems.values()) {
            count += qty;
        }
        return count;
    }
    
    /**
     * Clear entire cart
     */
    public void clearCart() {
        cartItems.clear();
    }
    
    /**
     * Check if cart is empty
     */
    public boolean isEmpty() {
        return cartItems.isEmpty();
    }
}
