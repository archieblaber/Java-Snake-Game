package MVC.Views;

import MVC.Controllers.SnakeController;
import MVC.Food;
import MVC.ImageUtil;
import MVC.Models.SnakeModel;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.awt.*;

public class SnakeView extends Canvas {

    private SnakeModel snakeModel;
    private SnakeController snakeController;

    public SnakeView(SnakeModel snakeModel, SnakeController snakeController ) {
        this.snakeModel = snakeModel;
        this.snakeController = snakeController;
    }




    public void drawBody(GraphicsContext g)
    {
        int length = SnakeModel.bodyPoints.size() - 1 - snakeModel.getNum();

        for (int i = length; i >= snakeModel.getNum(); i -= snakeModel.getNum())
        {
            Point point = SnakeModel.bodyPoints.get(i);
            g.drawImage(snakeModel.getI(), point.x, point.y);
        }
    }

    public void draw(GraphicsContext g)
    {
        snakeController.isOOB();
        snakeController.hasEatenBody();

        SnakeModel.bodyPoints.add(new Point(snakeModel.getX(), snakeModel.getY()));

        if (SnakeModel.bodyPoints.size() == (snakeModel.getLength() + 1) * snakeModel.getNum())
        {
            SnakeModel.bodyPoints.remove(0);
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
