package MVC.Views;

import MVC.Models.BombModel;
import javafx.scene.canvas.GraphicsContext;

/**
 * The BombView class is responsible for rendering the bomb model on the canvas.
 * It provides the functionality to display the bomb in the game using graphical context.
 * @author Archie Blaber
 */
public class BombView {
    private BombModel bombModel;

    /**
     * Constructs a BombView with a specific BombModel.
     * This view will render the provided BombModel.
     *
     * @param bombModel The BombModel to be rendered by this view.
     */
    public BombView(BombModel bombModel) {
        this.bombModel = bombModel;
    }

    /**
     * Updates the BombModel associated with this view.
     * This method allows for changing the bomb being rendered without creating a new view.
     *
     * @param bombModel The new BombModel to render.
     */
    public void changeModel(BombModel bombModel) {
        this.bombModel = bombModel;
    }

    /**
     * Draws the bomb on the canvas.
     * Renders the bomb image at its position with its dimensions.
     *
     * @param g The GraphicsContext of the canvas on which the bomb is to be drawn.
     */
    public void draw(GraphicsContext g) {
        g.drawImage(bombModel.getI(), bombModel.getX(), bombModel.getY(), bombModel.getW() - 10, bombModel.getH() - 10);
    }

    /**
     * Gets the current BombModel associated with this view.
     *
     * @return The BombModel being rendered.
     */
    public BombModel getBombModel() {
        return bombModel;
    }
}
