package MVC.Models;

import MVC.ImageUtil;
import javafx.scene.image.Image;

/**
 * The ExplosionModel class represents the explosion animation in the game.
 * It handles the properties of the explosion animation, such as the sprite sheet, frame duration, and current frame.
 * @author Archie Blaber
 */
public class ExplosionModel {
    public static final int SPRITE_WIDTH = 256;
    public static final int SPRITE_HEIGHT = 256;
    public static final int SPRITESHEET_COLUMNS = 8;
    public static final int FRAME_DURATION_MILLIS = 50;

    /**
     * Gets the current frame of the explosion animation.
     *
     * @return The current frame number.
     */
    public int getCurrentFrame() {
        return currentFrame;
    }

    /**
     * Sets the current frame of the explosion animation.
     *
     * @param currentFrame The frame number to be set as the current frame.
     */
    public void setCurrentFrame(int currentFrame) {
        this.currentFrame = currentFrame;
    }

    /**
     * Gets the sprite sheet image used for the explosion animation.
     *
     * @return The sprite sheet image.
     */
    public Image getSpriteSheet() {
        return spriteSheet;
    }

    private int currentFrame = 0;
    private final Image spriteSheet = ImageUtil.images.get("explosion-sprite-sheet");;
}
