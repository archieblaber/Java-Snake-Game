package MVC.Views;

import MVC.Models.FoodModel;
import javafx.scene.canvas.GraphicsContext;

import java.awt.*;

public class FoodView {
    FoodModel foodModel;

    public FoodView(FoodModel foodModel) {
        this.foodModel = foodModel;
    }

    public void changeModel(FoodModel foodModel) {
        this.foodModel = foodModel;
    }



    public void draw(GraphicsContext g)
    {
        g.drawImage(foodModel.getI(), foodModel.getX(), foodModel.getY());
    }
}
