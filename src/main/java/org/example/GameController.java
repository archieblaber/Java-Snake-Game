package org.example;

import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

public class GameController {

    SnakeModel snakeModel;

    public GameController() {
        SnakeModel snakeModel = new SnakeModel(100, 100);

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

                    newImgSnakeHead = (BufferedImage) GameUtil.rotateImage(IMG_SNAKE_HEAD, -90);
                }
                break;

            case KeyEvent.VK_DOWN:
                if (!snakeModel.isUp())
                {
                    snakeModel.setUp(false);
                    snakeModel.setDown(true);
                    snakeModel.setLeft(false);
                    snakeModel.setRight(false);

                    newImgSnakeHead = (BufferedImage) GameUtil.rotateImage(IMG_SNAKE_HEAD, 90);
                }
                break;

            case KeyEvent.VK_LEFT:
                if (!snakeModel.isRight())
                {
                    snakeModel.setUp(false);
                    snakeModel.setDown(false);
                    snakeModel.setLeft(true);
                    snakeModel.setRight(false);

                    newImgSnakeHead = (BufferedImage) GameUtil.rotateImage(IMG_SNAKE_HEAD, -180);

                }
                break;

            case KeyEvent.VK_RIGHT:
                if (!snakeModel.isLeft())
                {
                    snakeModel.setUp(false);
                    snakeModel.setDown(false);
                    snakeModel.setLeft(false);
                    snakeModel.setRight(true);

                    newImgSnakeHead = IMG_SNAKE_HEAD;
                }

            default:
                break;
        }
    }
}
