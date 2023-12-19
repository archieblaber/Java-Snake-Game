package MVC.Models;

import MVC.ImageUtil;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;

import java.util.LinkedList;
import java.util.List;

/**
 * The SnakeModel class represents the snake entity in the game.
 * It includes properties for managing the snake's position, movement, and state, such as direction, length, score, and collision status.
 * @author Archie Blaber
 */
public class SnakeModel {

    public static final Image IMG_SNAKE_HEAD = ImageUtil.images.get("snake-head-right");
    public Image fail = ImageUtil.images.get("game-scene-01");
    public static List<Point2D> bodyPoints = new LinkedList<>();

    private static Image newImgSnakeHead;

    private int speed_XY;
    private int length;
    private int num; // ?
    private int score = 0;
    private int x;
    private int y;
    private int difficulty;
    private int w;
    private int h;

    private Image i;

    private boolean up;
    private boolean down;
    private boolean left;
    private boolean right = true;
    private boolean end;
    private boolean exploding;
    private boolean paused = false;
    private boolean active;

    /**
     * Retrieves the speed of the snake in both X and Y directions.
     *
     * @return The speed value of the snake.
     */
    public int getSpeed_XY() {
        return speed_XY;
    }

    /**
     * Sets the speed of the snake in both X and Y directions.
     *
     * @param speed_XY The new speed value to set for the snake.
     */
    public void setSpeed_XY(int speed_XY) {
        this.speed_XY = speed_XY;
    }

    /**
     * Retrieves the current X coordinate of the snake.
     *
     * @return The X coordinate value of the snake.
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the X coordinate of the snake.
     *
     * @param x The new X coordinate value for the snake.
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Retrieves the current Y coordinate of the snake.
     *
     * @return The Y coordinate value of the snake.
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the Y coordinate of the snake.
     *
     * @param y The new Y coordinate value for the snake.
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Checks if the snake is currently moving upwards.
     *
     * @return True if the snake is moving up, false otherwise.
     */
    public boolean isUp() {
        return up;
    }

    /**
     * Sets the upward movement state of the snake.
     *
     * @param up True to make the snake move up, false otherwise.
     */
    public void setUp(boolean up) {
        this.up = up;
    }

    /**
     * Checks if the snake is currently moving downwards.
     *
     * @return True if the snake is moving down, false otherwise.
     */
    public boolean isDown() {
        return down;
    }

    /**
     * Sets the downward movement state of the snake.
     *
     * @param down True to make the snake move down, false otherwise.
     */
    public void setDown(boolean down) {
        this.down = down;
    }

    /**
     * Checks if the snake is currently moving leftward.
     *
     * @return True if the snake is moving left, false otherwise.
     */
    public boolean isLeft() {
        return left;
    }

    /**
     * Sets the leftward movement state of the snake.
     *
     * @param left True to make the snake move left, false otherwise.
     */
    public void setLeft(boolean left) {
        this.left = left;
    }

    /**
     * Checks if the snake is currently moving rightward.
     *
     * @return True if the snake is moving right, false otherwise.
     */
    public boolean isRight() {
        return right;
    }

    /**
     * Sets the rightward movement state of the snake.
     *
     * @param right True to make the snake move right, false otherwise.
     */
    public void setRight(boolean right) {
        this.right = right;
    }

    /**
     * Retrieves the current score of the snake in the game.
     *
     * @return The current score.
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score of the snake in the game.
     *
     * @param score The new score value.
     */
    public void setScore(int score) {
        this.score = score;
    }




    /**
     * Retrieves the image representation of the snake.
     *
     * @return The image of the snake.
     */
    public Image getI() {
        return i;
    }

    /**
     * Checks if the game has ended.
     *
     * @return True if the game has ended, false otherwise.
     */
    public boolean isEnd() {
        return end;
    }

    /**
     * Sets the game end state.
     *
     * @param end True to indicate the game has ended, false otherwise.
     */
    public void setEnd(boolean end) {
        this.end = end;
    }

    /**
     * Retrieves the difficulty level of the game.
     *
     * @return The difficulty level.
     */
    public int getDifficulty() {
        return difficulty;
    }

    /**
     * Sets the difficulty level of the game.
     *
     * @param difficulty The difficulty level to set.
     */
    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    /**
     * Retrieves the current image of the snake's head.
     *
     * @return The image of the snake's head.
     */
    public static Image getNewImgSnakeHead() {
        return newImgSnakeHead;
    }

    /**
     * Sets the image of the snake's head.
     *
     * @param newImgSnakeHead The new image to set for the snake's head.
     */
    public static void setNewImgSnakeHead(Image newImgSnakeHead) {
        SnakeModel.newImgSnakeHead = newImgSnakeHead;
    }

    /**
     * Checks if the game is currently paused.
     *
     * @return True if the game is paused, false otherwise.
     */
    public boolean isPaused() {
        return paused;
    }

    /**
     * Sets the paused state of the game.
     *
     * @param paused True to pause the game, false to resume.
     */
    public void setPaused(boolean paused) {
        this.paused = paused;
    }



    /**
     * Checks if the snake is currently active in the game.
     *
     * @return True if the snake is active, false otherwise.
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Sets the active state of the snake in the game.
     *
     * @param active True to make the snake active, false otherwise.
     */
    public void setActive(boolean active) {
        this.active = active;
    }

    /**
     * Retrieves the number associated with the snake. This might be used for internal calculations.
     *
     * @return The numeric value associated with the snake.
     */
    public int getNum() {
        return num;
    }

    /**
     * Checks if the snake is currently in an exploding state.
     *
     * @return True if the snake is exploding, false otherwise.
     */
    public boolean isExploding() {
        return exploding;
    }

    /**
     * Sets the exploding state of the snake.
     *
     * @param exploding True to set the snake as exploding, false otherwise.
     */
    public void setExploding(boolean exploding) {
        this.exploding = exploding;
    }

    /**
     * Retrieves the current length of the snake.
     *
     * @return The length of the snake.
     */
    public int getLength() {
        return length;
    }

    /**
     * Sets the length of the snake.
     *
     * @param length The new length to set for the snake.
     */
    public void setLength(int length) {
        this.length = length;
    }

    /**
     * Constructs a new SnakeModel with specified initial coordinates.
     * Initialises the snake's state, position, image, and default properties like width, height, speed, and length.
     * The snake is set to be active, not at the end state, and not exploding.
     *
     * @param x The initial X coordinate of the snake.
     * @param y The initial Y coordinate of the snake.
     */
    public SnakeModel(int x, int y)
    {
        this.active = true;
        this.x = x;
        this.y = y;
        this.i = ImageUtil.images.get("snake-body");
        this.w = (int) i.getWidth();
        this.h = (int) i.getHeight();
        this.end = false;
        this.exploding = false;

        this.speed_XY = 5;
        this.length = 1;

        /*
         * Attention : ?
         */
        this.num = w / speed_XY;
        newImgSnakeHead = IMG_SNAKE_HEAD;

    }

    /**
     * Checks if the snake is within the game bounds.
     *
     * @return True if the snake is not out of bounds, false otherwise.
     */
    public boolean checkNotOOB() {
        boolean xOut = (x <= 0 || x >= (870 - w));
        boolean yOut = (y <= 0 || y >= (560 - h));
        if (xOut || yOut) {
            return false;
        }
        else {
            return true;
        }
    }

    /**
     * Checks if the snake has not eaten its own body.
     *
     * @return True if the snake has not eaten its body, false otherwise.
     */
    public boolean checkNotEatenBody()
    {
        for (Point2D point : bodyPoints)
        {
            for (Point2D point2 : bodyPoints)
            {
                if (point.equals(point2) && point != point2){
                    return false;
                }

            }
        }
        return true;
    }

    /**
     * Resets the snake to its initial state.
     */
    public  void reset() {
        this.setActive(true);
        this.length = 1;
        this.num = w / speed_XY;  // Set the default value for num
        bodyPoints.clear();  // Clear the list of body points
        newImgSnakeHead = IMG_SNAKE_HEAD;
    }

    /**
     * Gets the rectangular bounds of the snake's head, used for collision detection.
     *
     * @return A Rectangle2D object representing the snake's head bounds.
     */
    public Rectangle2D getRectangle()
    {
        return new Rectangle2D(x, y, w, h);
    }
}
