# 🛍️ ShopVibe - Modern E-Commerce Platform

<div align="center">

![ShopVibe](https://img.shields.io/badge/ShopVibe-E--Commerce-blueviolet?style=for-the-badge)
![JavaFX](https://img.shields.io/badge/JavaFX-21.0.9-orange?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-17+-red?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Production%20Ready-success?style=for-the-badge)

*A visually stunning, modern online shopping experience with Gen-Z aesthetics*

</div>

---

## 📸 Screenshots

### 🎨 Premium Landing Page
- Full-screen background with animated gradient overlays
- Bokeh lighting effects for premium aesthetic
- Smooth fade-in entrance animations
- High-contrast CTA buttons with shadow effects

### 🌓 Dual Theme System
- **Dark Mode**: Sleek space-inspired gradients (Electric Blue → Lavender Purple)
- **Light Mode**: Clean, airy design with accent colors
- Instant theme switching across all screens

### 🎭 Modern UI Features
- Glassmorphism cards with backdrop blur
- Gradient text and backgrounds
- Hover animations (scale, lift, glow effects)
- Responsive product cards with image previews

---

## ✨ Features

### 🎯 Core Functionality
- ✅ **User Authentication**: Secure login and signup with validation
- 🛒 **Shopping Cart**: Real-time cart management with quantity controls
- 💳 **Checkout System**: Form validation and order processing
- 🧾 **Receipt Generation**: Detailed order summaries
- 🎨 **Product Catalog**: 14+ trendy Gen-Z products with images
- 🌗 **Theme Toggle**: Seamless dark/light mode switching

### 🎨 Premium Design Elements
- **Animated Landing Page**: 
  - Staggered fade-in animations (800ms per layer)
  - Gradient overlay for readability
  - Radial bokeh glow effect
  - Enhanced text shadows for visibility

- **Modern CSS Styling**:
  - 546-line dark theme with custom gradients
  - 445-line light theme with matching aesthetics
  - Glassmorphism effects on cards
  - Smooth hover transitions

- **Interactive Components**:
  - Product cards with hover lift effect (-8px translateY)
  - Buttons with scale animations (1.05x on hover)
  - Gradient text with shadow effects
  - Responsive grid layouts

---

## 🏗️ Project Structure

```
Java mini project/
├── 📁 assets/                      # Product images & backgrounds
│   ├── hoodie.jpeg
│   ├── shoes.jpeg
│   ├── headphone.jpeg
│   ├── bag.jpeg
│   ├── watch.jpeg
│   ├── glasses.jpeg
│   ├── earbuds.jpeg
│   ├── bottle.jpeg
│   ├── lamp.jpeg
│   ├── lights.jpeg
│   ├── fan.jpeg
│   ├── speaker_bar.jpeg
│   └── index-bg.jpeg              # Landing page background
│
├── 📁 styles/                      # CSS themes
│   ├── shopvibe-dark.css          # 546 lines - Dark theme
│   └── shopvibe-light.css         # 445 lines - Light theme
│
├── 📁 .vscode/                     # VS Code configuration
│   ├── launch.json                # F5 debugging setup
│   └── settings.json              # JavaFX library paths
│
├── 📄 Main.java                    # Application entry point
├── 📄 IndexScreen.java             # Landing page with animations
├── 📄 SignUpScreen.java            # User registration
├── 📄 LoginScreen.java             # User authentication
├── 📄 HomeScreen.java              # Dashboard with navigation
├── 📄 ProductListScreen.java       # Product catalog (14 items)
├── 📄 CartScreen.java              # Shopping cart management
├── 📄 CheckoutScreen.java          # Order checkout form
├── 📄 ReceiptScreen.java           # Order confirmation
├── 📄 ThemeManager.java            # Theme switching system
├── 📄 ProductCardFactory.java      # Reusable product cards
├── 📄 Product.java                 # Product data model
└── 📄 CartManager.java             # Cart operations (Singleton)
```

---

## 🚀 Getting Started

### Prerequisites

1. **Java Development Kit (JDK) 17+**
   ```powershell
   java -version
   ```

2. **JavaFX SDK 21.0.9**
   - Download from: [https://gluonhq.com/products/javafx/](https://gluonhq.com/products/javafx/)
   - Extract to: `C:\javafx-sdk-21\javafx-sdk-21.0.9\`

3. **VS Code (Optional)**
   - Extension Pack for Java
   - Configured for F5 debugging

---

### 📦 Installation

1. **Clone or download the project**
   ```powershell
   cd "C:\Users\Dewpearl Gonsalves\Java mini project"
   ```

2. **Verify JavaFX SDK path**
   - Ensure JavaFX is at: `C:\javafx-sdk-21\javafx-sdk-21.0.9\lib`
   - Or update paths in `.vscode/launch.json` and `.vscode/settings.json`

3. **Compile the project**
   ```powershell
   javac --module-path "C:\javafx-sdk-21\javafx-sdk-21.0.9\lib" --add-modules javafx.controls,javafx.fxml *.java
   ```

4. **Run the application**
   ```powershell
   java --module-path "C:\javafx-sdk-21\javafx-sdk-21.0.9\lib" --add-modules javafx.controls,javafx.fxml Main
   ```

---

### 🎮 Quick Start (VS Code)

1. Open the project folder in VS Code
2. Press **F5** to launch with debugging
3. Or use the "Run ShopVibe" launch configuration

---

## 🎨 Design System

### Color Palette

#### Dark Theme
```css
Primary Gradient:   #667EEA → #764BA2 → #F093FB
Background:         #0F0C29 → #302B63 → #24243E
Text Primary:       #FFFFFF
Text Secondary:     #E0E7FF
Accent:             #F093FB (Hot Pink)
```

#### Light Theme
```css
Primary Gradient:   #667EEA → #764BA2 → #F093FB
Background:         #F0F4FF → #E9F0FF → #F5F8FF
Text Primary:       #1E293B
Text Secondary:     #475569
Accent:             #764BA2 (Lavender)
```

### Typography
- **Headings**: 900 weight, gradient fills
- **Body**: 400 weight, high contrast
- **Buttons**: 600 weight, uppercase

### Animations
- **Fade-in**: 800ms ease-out
- **Hover Scale**: 300ms ease-in-out (1.05x)
- **Hover Lift**: 300ms ease-in-out (-8px translateY)
- **Stagger Delay**: 200-400ms between layers

---

## 🛒 Product Catalog

| ID | Product | Price (INR) | Description |
|----|---------|-------------|-------------|
| 1  | Neon Hoodie | ₹1,499 | Premium glow-in-dark streetwear |
| 2  | Cyber Sneakers | ₹3,499 | LED-powered futuristic shoes |
| 3  | RGB Gaming Headphones | ₹2,499 | 7.1 surround sound with RGB |
| 4  | Glow Backpack | ₹999 | Water-resistant with LED strips |
| 5  | Smart Neon Watch | ₹1,299 | Fitness tracker with AMOLED |
| 6  | Holographic Sunglasses | ₹799 | UV protection with holo lenses |
| 7  | Wireless Earbuds Pro | ₹1,599 | ANC with 30hr battery |
| 8  | Thermal Water Bottle | ₹1,199 | Temperature display smart bottle |
| 9  | LED Desk Lamp | ₹899 | RGB mood lighting |
| 10 | Anime Neon Light | ₹1,599 | Customizable LED strip |
| 11 | Designer Phone Cases | ₹249 | Aesthetic protective cases |
| 12 | Portable Mini Projector | ₹2,999 | 1080p HD portable |
| 13 | USB Desk Fan | ₹499 | Quiet cooling with LED |
| 14 | Bluetooth Speaker Bar | ₹1,799 | Premium sound with bass boost |

---

## 🔧 Technical Details

### Architecture
- **Pattern**: MVC-inspired (Model-View separation)
- **State Management**: Singleton pattern (CartManager, ThemeManager)
- **Scene Management**: Multiple screen classes with navigation
- **Styling**: External CSS with programmatic theming

### Key Components

#### ThemeManager (Singleton)
```java
ThemeManager.getInstance()
    .toggleTheme()              // Switch between dark/light
    .applyTheme(scene)          // Apply theme + auto-register
    .isDarkMode()               // Get current theme state
```

#### CartManager (Singleton)
```java
CartManager.getInstance()
    .addProduct(product, qty)   // Add to cart
    .removeProduct(productId)   // Remove from cart
    .updateQuantity(id, qty)    // Update quantity
    .getTotal()                 // Calculate total price
    .clearCart()                // Empty cart
```

#### ProductCardFactory
```java
ProductCardFactory.createProductCard(
    product,                    // Product object
    onAddToCart,                // Add to cart callback
    themeManager                // Theme manager instance
)
```

### CSS Classes (Reusable)
- `.glass-card` - Glassmorphism effect
- `.product-card` - Product display cards
- `.button-primary` - Primary action buttons
- `.modern-field` - Styled text inputs
- `.gradient-text` - Gradient text effect
- `.nav-card` - Navigation cards
- `.index-title` - Landing page title
- `.index-button` - Landing page CTA buttons

---

## 🎯 User Flow

```
IndexScreen (Landing)
    ↓
    ├── Login → HomeScreen
    │              ↓
    │         ProductListScreen → CartScreen → CheckoutScreen → ReceiptScreen
    │
    └── Sign Up → SignUpScreen → LoginScreen
```

---

## 🐛 Troubleshooting

### Issue: VS Code shows errors but code compiles fine
**Solution**: Run `Java: Clean Java Language Server Workspace` command and reload VS Code.

### Issue: JavaFX modules not found
**Solution**: Verify JavaFX SDK path in `.vscode/settings.json`:
```json
"java.project.referencedLibraries": [
    "lib/**/*.jar",
    "C:\\javafx-sdk-21\\javafx-sdk-21.0.9\\lib\\**/*.jar"
]
```

### Issue: Images not loading
**Solution**: Ensure images exist in `/assets/` folder and paths use forward slashes:
```java
"/assets/hoodie.jpeg"  // ✅ Correct
"\\assets\\hoodie.jpeg" // ❌ Wrong
```

### Issue: CSS not applying
**Solution**: Check console for CSS parsing errors. All gradients must use JavaFX format:
```css
/* ✅ Correct */
linear-gradient(from 0% 0% to 100% 100%, #667EEA 0%, #764BA2 100%)

/* ❌ Wrong */
linear-gradient(135deg, #667EEA 0%, #764BA2 100%)
```

---

## 📝 Development Notes

### CSS Gradient Syntax
JavaFX requires specific gradient syntax:
```css
/* Web format (doesn't work in JavaFX) */
background: linear-gradient(135deg, #667EEA, #764BA2);

/* JavaFX format (correct) */
-fx-background-color: linear-gradient(from 0% 0% to 100% 100%, #667EEA 0%, #764BA2 100%);
```

### Animation Best Practices
- Use `setCache(true)` on animated nodes for performance
- Stagger animations with delays for professional feel
- Keep durations between 300-800ms for smooth UX
- Use `ease-in-out` interpolation for natural motion

### Theme Switching
- Register scenes with ThemeManager for automatic updates
- Use `.scene-container` class on root nodes
- Test both themes during development
- Ensure sufficient contrast for readability

---

## 🚀 Future Enhancements

- [ ] User account persistence (database integration)
- [ ] Product search and filtering
- [ ] Order history tracking
- [ ] Payment gateway integration
- [ ] Product reviews and ratings
- [ ] Wishlist functionality
- [ ] Mobile responsive design
- [ ] Multi-language support
- [ ] Email notifications
- [ ] Admin dashboard for product management

---

## 📄 License

This project is created for educational purposes as part of a Java mini project.

---

## 👨‍💻 Author

**Dewpearl Gonsalves**

---

## 🙏 Acknowledgments

- JavaFX community for excellent documentation
- Gluon for JavaFX SDK distribution
- Modern UI/UX inspiration from Gen-Z design trends

---

<div align="center">

### ⭐ If you like this project, give it a star!

Made with ❤️ using JavaFX

</div>
