package MVC.Views;

import MVC.Models.BombModel;
import MVC.Models.FoodModel;
import javafx.scene.canvas.GraphicsContext;

public class BombView {
    public BombModel getBombModel() {
        return bombModel;
    }

    public void setBombModel(BombModel bombModel) {
        this.bombModel = bombModel;
    }

    BombModel bombModel;

    public BombView(BombModel bombModel) { this.bombModel = bombModel; }

    public void changeModel(BombModel bombModel) {
        this.bombModel = bombModel;
    }



    public void draw(GraphicsContext g)
    {
        g.drawImage(bombModel.getI(), bombModel.getX(), bombModel.getY(), bombModel.getW() -10, bombModel.getH() -10);
    }
}
