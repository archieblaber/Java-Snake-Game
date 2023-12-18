package MVC.Views;

import MVC.Models.FoodModel;
import javafx.scene.canvas.GraphicsContext;

/**
 * The FoodView class is responsible for rendering the food model on the canvas in the game.
 * It provides the functionality to display food using the graphical context based on the state of the FoodModel.
 * @author Archie Blaber
 */
public class FoodView {
    private FoodModel foodModel;

    /**
     * Constructs a FoodView with a specific FoodModel.
     * This view will be responsible for rendering the provided FoodModel.
     *
     * @param foodModel The FoodModel to be rendered by this view.
     */
    public FoodView(FoodModel foodModel) {
        this.foodModel = foodModel;
    }

    /**
     * Updates the FoodModel associated with this view.
     * Allows for changing the food being rendered without needing to create a new view.
     *
     * @param foodModel The new FoodModel to be rendered.
     */
    public void changeModel(FoodModel foodModel) {
        this.foodModel = foodModel;
    }

    /**
     * Draws the food on the canvas.
     * Renders the food image at its current position as specified in the FoodModel.
     *
     * @param g The GraphicsContext of the canvas on which the food is to be drawn.
     */
    public void draw(GraphicsContext g) {
        g.drawImage(foodModel.getI(), foodModel.getX(), foodModel.getY());
    }
}
