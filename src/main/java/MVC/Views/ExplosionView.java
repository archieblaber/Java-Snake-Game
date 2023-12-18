package MVC.Views;

import MVC.Models.ExplosionModel;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * The ExplosionView class is responsible for rendering the explosion animation in the game.
 * It uses an ExplosionModel to determine the current frame of the animation and displays it on the canvas.
 * @author Archie Blaber
 */
public class ExplosionView {
    ExplosionModel explosionModel;
    GraphicsContext g;

    /**
     * Initialises the ExplosionView with the given ExplosionModel and GraphicsContext.
     * Sets up the view to render explosion animations.
     *
     * @param explosionModel The model containing the explosion animation data.
     * @param g The GraphicsContext on which the explosion will be rendered.
     * @throws Exception If an error occurs during initialisation.
     */
    public void init(ExplosionModel explosionModel, GraphicsContext g) throws Exception {
        this.g = g;
        this.explosionModel = explosionModel;
    }


    /**
     * Renders a single frame of the explosion animation at the specified coordinates.
     * If 'next' is true, advances to the next frame in the animation sequence.
     *
     * @param gc The GraphicsContext on which to draw the explosion frame.
     * @param coordX The X coordinate where the explosion should be drawn.
     * @param coordY The Y coordinate where the explosion should be drawn.
     * @param next Whether to advance to the next frame in the animation.
     */
    public void renderExplosionFrame(GraphicsContext gc, double coordX, double coordY, boolean next) {

        int columnIndex = explosionModel.getCurrentFrame() % ExplosionModel.SPRITESHEET_COLUMNS;
        int rowIndex = explosionModel.getCurrentFrame() / ExplosionModel.SPRITESHEET_COLUMNS;

        double sourceX = columnIndex * ExplosionModel.SPRITE_WIDTH;
        double sourceY = rowIndex * ExplosionModel.SPRITE_HEIGHT;


        gc.drawImage(explosionModel.getSpriteSheet(), sourceX, sourceY, ExplosionModel.SPRITE_WIDTH, ExplosionModel.SPRITE_HEIGHT, coordX, coordY, 50, 50);

        // Move to the next frame
        if (next) {
            explosionModel.setCurrentFrame(explosionModel.getCurrentFrame() + 1);
        }
    }

}
