package MVC.Models;

import MVC.ImageUtil;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;

import java.util.Random;

/**
 * The FoodModel class represents the food objects in the game.
 * It includes properties and methods for handling the food's position, size, appearance, and state.
 * @author Archie Blaber
 */
public class FoodModel {

    private int x;
    private int y;
    private Image i;
    private int w;
    private int h;

    private boolean active;

    /**
     * Constructor for FoodModel. Initialises the food with a random position and image, and sets its active state.
     * @author Archie Blaber
     */
    public FoodModel() {
        this.active = true;
        this.i = ImageUtil.images.get(String.valueOf(new Random().nextInt(17)));
        this.w = (int) i.getWidth();
        this.h = (int) i.getHeight();
        this.x = (int) (Math.random() * (870 - w + 10));
        this.y = (int) (Math.random() * (560 - h - 40));
    }

    /**
     * Gets the X coordinate of the food.
     *
     * @return The X coordinate.
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the food.
     *
     * @return The Y coordinate.
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the image representation of the food.
     *
     * @return The food image.
     */
    public Image getI() {
        return i;
    }

    /**
     * Checks if the food is currently active in the game.
     *
     * @return True if active, false otherwise.
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Sets the active state of the food.
     *
     * @param active The boolean value to set the active state of the food. True for active, false for inactive.
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Gets the rectangular bounds of the food, used for collision detection.
     *
     * @return A Rectangle2D object representing the food's bounds.
     */
    public Rectangle2D getRectangle() {
        return new Rectangle2D(x, y, w, h);
    }
}
