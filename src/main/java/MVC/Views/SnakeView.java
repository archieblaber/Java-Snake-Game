package MVC.Views;

import MVC.Models.SnakeModel;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.canvas.Canvas;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;


import java.awt.*;

/**
 * The SnakeView class extends Canvas and is responsible for rendering the snake model on the canvas in the game.
 * It provides methods to draw the snake's body and head, as well as the game score.
 * @author Archie Blaber
 */
public class SnakeView extends Canvas {

    private final SnakeModel snakeModel;

    /**
     * Constructs a SnakeView with a specific SnakeModel.
     * This view will be responsible for rendering the provided SnakeModel.
     *
     * @param snakeModel The SnakeModel to be rendered by this view.
     */
    public SnakeView(SnakeModel snakeModel) {
        this.snakeModel = snakeModel;
    }

    /**
     * Draws the body of the snake on the canvas.
     * Renders each segment of the snake body at the positions stored in the bodyPoints list.
     *
     * @param g The GraphicsContext of the canvas on which the snake body is to be drawn.
     */
    public void drawBody(GraphicsContext g)
    {
        int length = SnakeModel.bodyPoints.size() - 1 - snakeModel.getNum();

        for (int i = length; i >= snakeModel.getNum(); i -= snakeModel.getNum())
        {
            Point2D point = SnakeModel.bodyPoints.get(i);
            g.drawImage(snakeModel.getI(), point.getX(), point.getY());
        }
    }

    /**
     * Draws the entire snake on the canvas, including its head and body.
     * Manages the snake body points and renders the snake based on its current position.
     *
     * @param g The GraphicsContext of the canvas on which the snake is to be drawn.
     */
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

    /**
     * Draws the game score on the canvas.
     * Displays the current score of the game in a styled font.
     *
     * @param g The GraphicsContext of the canvas on which the score is to be drawn.
     */
    public void drawScore(GraphicsContext g) {
        g.setFont(Font.font("Sans-serif", FontWeight.BOLD, 30));
        g.setFill(Color.MAGENTA);
        g.fillText("SCORE : " + snakeModel.getScore(), 20, 40);
    }
}
