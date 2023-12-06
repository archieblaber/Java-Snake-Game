package MVC.Models;

import MVC.ImageUtil;
import javafx.scene.image.Image;

public class ExplosionModel {
    public static final int SPRITE_WIDTH = 256; // Adjust as needed
    public static final int SPRITE_HEIGHT = 256; // Adjust as needed
    public static final int SPRITESHEET_COLUMNS = 8; // Adjust as needed
    public static final int SPRITESHEET_ROWS = 3; // Adjust as needed
    public static final int FRAME_DURATION_MILLIS = 100; // Adjust as needed

    public int getCurrentFrame() {
        return currentFrame;
    }

    public void setCurrentFrame(int currentFrame) {
        this.currentFrame = currentFrame;
    }

    public Image getSpriteSheet() {
        return spriteSheet;
    }

    private int currentFrame = 0;
    private final Image spriteSheet = ImageUtil.images.get("explosion-sprite-sheet");;
}
