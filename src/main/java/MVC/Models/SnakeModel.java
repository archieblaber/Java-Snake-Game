package MVC.Models;

import MVC.ImageUtil;

import javafx.geometry.Point2D;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;

import java.util.LinkedList;
import java.util.List;

public class SnakeModel {
    public int getSpeed_XY() {
        return speed_XY;
    }

    public void setSpeed_XY(int speed_XY) {
        this.speed_XY = speed_XY;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isUp() {
        return up;
    }

    public void setUp(boolean up) {
        this.up = up;
    }

    public boolean isDown() {
        return down;
    }

    public void setDown(boolean down) {
        this.down = down;
    }

    public boolean isLeft() {
        return left;
    }

    public void setLeft(boolean left) {
        this.left = left;
    }

    public boolean isRight() {
        return right;
    }

    public void setRight(boolean right) {
        this.right = right;
    }

    private int speed_XY;
    private int length;
    private int num; // ?

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int score = 0;

    int x;
    int y;


    public Image getI() {
        return i;
    }

    public void setI(Image i) {
        this.i = i;
    }

    Image i;

    public boolean isEnd() {
        return end;
    }

    public void setEnd(boolean end) {
        this.end = end;
    }

    boolean end;
    int w;
    int h;

    public int getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

    int difficulty;

    public static final Image IMG_SNAKE_HEAD = ImageUtil.images.get("snake-head-right");

    public static List<Point2D> bodyPoints = new LinkedList<>();

    public static final Image background = ImageUtil.images.get("UI-background2");

    public Image fail = ImageUtil.images.get("game-scene-01");


    public static Image getNewImgSnakeHead() {
        return newImgSnakeHead;
    }

    public static void setNewImgSnakeHead(Image newImgSnakeHead) {
        SnakeModel.newImgSnakeHead = newImgSnakeHead;
    }

    private static Image newImgSnakeHead;
    boolean up, down, left, right = true;

    public boolean isPaused() {
        return paused;
    }

    public boolean exploding;

    public void setPaused(boolean paused) {
        this.paused = paused;
    }

    boolean paused = false;

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean active;

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public boolean isExploding() {
        return exploding;
    }

    public void setExploding(boolean exploding) {
        this.exploding = exploding;
    }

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

    public int getLength()
    {
        return length;
    }

    public void setLength(int length)
    {
        this.length = length;
    }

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

    public  void reset() {
        this.setActive(true);
        this.length = 1;
        this.num = w / speed_XY;  // Set the default value for num
        bodyPoints.clear();  // Clear the list of body points
        newImgSnakeHead = IMG_SNAKE_HEAD;
    }


    public Rectangle2D getRectangle()
    {
        return new Rectangle2D(x, y, w, h);
    }
}
