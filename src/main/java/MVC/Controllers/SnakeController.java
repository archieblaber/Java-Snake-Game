package MVC.Controllers;

import MVC.Food;
import MVC.GameUtil;
import MVC.Models.FoodModel;
import MVC.Models.SnakeModel;
import MVC.Views.FoodView;
import MVC.Views.GameView;
import MVC.Views.SnakeView;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

public class SnakeController {
    SnakeModel snakeModel;
    FoodModel foodModel;

    GameView gameView;
    SnakeView snakeView;
    FoodView foodView;

    public SnakeController(SnakeModel snakeModel, FoodModel foodModel, GameView gameView, SnakeView snakeView) {
        this.snakeModel = snakeModel;
        this.foodModel = foodModel;
        this.gameView = gameView;
        this.snakeView = snakeView;

    }

    public void paint(GraphicsContext g)
    {
        g.drawImage(SnakeModel.background, 0, 0);

        // Ákveða stöðu leiksins.
        if (snakeModel.isActive())
        {
            isOOB();
            hasEatenBody();
            snakeView.draw(g);
            moveSnake();
            if (foodModel.isActive())
            {
                foodView.draw(g);
                hasEatenFood();
            } else
            {
                foodModel = new FoodModel();
            }
        } else
        {
            g.drawImage(snakeModel.fail, 0, 0);
        }
        snakeView.drawScore(g);
    }

    public void moveSnake()
    {
        // láta kvikindið hreyfa sig
        if (snakeModel.isUp())
        {
            snakeModel.setY(snakeModel.getY() - snakeModel.getSpeed_XY());
        } else if (snakeModel.isDown())
        {
            snakeModel.setY(snakeModel.getY() + snakeModel.getSpeed_XY());
        } else if (snakeModel.isLeft())
        {
            snakeModel.setX(snakeModel.getX() - snakeModel.getSpeed_XY());
        } else if (snakeModel.isRight())
        {
            snakeModel.setX(snakeModel.getX() + snakeModel.getSpeed_XY());
        }

    }

    public void hasEatenBody() {
        snakeModel.setActive(snakeModel.checkNotEatenBody());
    }

    public void isOOB() {
        snakeModel.setActive(snakeModel.checkNotOOB());
    }

    public void hasEatenFood()	{

        if (snakeModel.getRectangle().intersects(foodModel.getRectangle()) && foodModel.active && snakeModel.active)		{
            foodModel.active = false;
            snakeModel.setLength(snakeModel.getLength() + 1);
            snakeModel.setScore(snakeModel.getScore() + 521);
        }
    }

    public void keyPressed(KeyEvent e)
    {
        // athugaðu lykilinn
        switch (e.getKeyCode())
        {
            case KeyEvent.VK_UP:
                if (!snakeModel.isDown())
                {
                    snakeModel.setUp(true);
                    snakeModel.setDown(false);
                    snakeModel.setLeft(false);
                    snakeModel.setRight(false);

                   // SnakeModel.setNewImgSnakeHead(GameUtil.rotateImage(SnakeModel.IMG_SNAKE_HEAD, -90));
                }
                break;

            case KeyEvent.VK_DOWN:
                if (!snakeModel.isUp())
                {
                    snakeModel.setUp(false);
                    snakeModel.setDown(true);
                    snakeModel.setLeft(false);
                    snakeModel.setRight(false);

                 //   SnakeModel.setNewImgSnakeHead((BufferedImage) GameUtil.rotateImage(SnakeModel.IMG_SNAKE_HEAD, 90));
                }
                break;

            case KeyEvent.VK_LEFT:
                if (!snakeModel.isRight())
                {
                    snakeModel.setUp(false);
                    snakeModel.setDown(false);
                    snakeModel.setLeft(true);
                    snakeModel.setRight(false);

                //    SnakeModel.setNewImgSnakeHead((BufferedImage) GameUtil.rotateImage(SnakeModel.IMG_SNAKE_HEAD, -180));

                }
                break;

            case KeyEvent.VK_RIGHT:
                if (!snakeModel.isLeft())
                {
                    snakeModel.setUp(false);
                    snakeModel.setDown(false);
                    snakeModel.setLeft(false);
                    snakeModel.setRight(true);

              //      SnakeModel.setNewImgSnakeHead(SnakeModel.IMG_SNAKE_HEAD);
                }

            default:
                break;
        }
    }
}
