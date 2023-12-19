package MVC.Models;

import MVC.ImageUtil;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;

/**
 * The BombModel class represents the bomb object in the game.
 * It includes properties and methods for handling the bomb's position, size, and state.
 */
public class BombModel {

    private int x;
    private int y;
    private Image i;
    private int w;
    private int h;
    private boolean active;

    /**
     * Constructor for BombModel. Initialises the bomb with a random position and sets its active state and dimensions.
     * @author Archie Blaber
     */
    public BombModel() {
        this.active = true;
        this.i = ImageUtil.images.get("bomb");
        this.w = 50;
        this.h = 50;
        this.x = (int) (Math.random() * (870 - w + 10));
        this.y = (int) (Math.random() * (560 - h - 40));
    }

    /**
     * Gets the X coordinate of the bomb.
     *
     * @return The X coordinate.
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the Y coordinate of the bomb.
     *
     * @return The Y coordinate.
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the image representation of the bomb.
     *
     * @return The bomb image.
     */
    public Image getI() {
        return i;
    }

    /**
     * Gets the width of the bomb.
     *
     * @return The width.
     */
    public int getW() {
        return w;
    }

    /**
     * Gets the height of the bomb.
     *
     * @return The height.
     */
    public int getH() {
        return h;
    }

    /**
     * Checks if the bomb is currently active in the game.
     *
     * @return True if active, false otherwise.
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Gets the rectangular bounds of the bomb, used for collision detection.
     *
     * @return A Rectangle2D object representing the bomb's bounds.
     */
    public Rectangle2D getRectangle() {
        return new Rectangle2D(x, y, w, h);
    }

    /**
     * Sets the active state of the bomb.
     *
     * @param b The boolean value to set the active state of the bomb. True for active, false for inactive.
     */
    public void setActive(boolean b) {
        active = b;
    }
}
