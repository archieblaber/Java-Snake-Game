package MVC.Views;

import MVC.Models.SnakeModel;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;


import java.awt.*;

public class SnakeView extends Canvas {

    private final SnakeModel snakeModel;

    public SnakeView(SnakeModel snakeModel) {
        this.snakeModel = snakeModel;
    }




    public void drawBody(GraphicsContext g)
    {
        int length = SnakeModel.bodyPoints.size() - 1 - snakeModel.getNum();

        for (int i = length; i >= snakeModel.getNum(); i -= snakeModel.getNum())
        {
            Point2D point = SnakeModel.bodyPoints.get(i);
            g.drawImage(snakeModel.getI(), point.getX(), point.getY());
        }
    }

    public void draw(GraphicsContext g)
    {

        SnakeModel.bodyPoints.add(new Point2D(snakeModel.getX(), snakeModel.getY()));

        if (SnakeModel.bodyPoints.size() == (snakeModel.getLength() + 1) * snakeModel.getNum())
        {
            SnakeModel.bodyPoints.remove(0);
        }
        else if (SnakeModel.bodyPoints.size() > (snakeModel.getLength() + 1) * snakeModel.getNum()) {
            SnakeModel.bodyPoints.remove(0);
            SnakeModel.bodyPoints.remove(1);
            SnakeModel.bodyPoints.remove(2);
            SnakeModel.bodyPoints.remove(3);
        }
        g.drawImage(SnakeModel.getNewImgSnakeHead(), snakeModel.getX(), snakeModel.getY());
        drawBody(g);

     //   move();
    }

    public void drawScore(GraphicsContext g) {
        g.setFont(Font.font("Sans-serif", FontWeight.BOLD, 30));
        g.setFill(Color.MAGENTA);
        g.fillText("SCORE : " + snakeModel.getScore(), 20, 40);
    }
}
