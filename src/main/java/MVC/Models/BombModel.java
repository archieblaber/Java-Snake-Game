package MVC.Models;

import MVC.ImageUtil;
import MVC.Models.FoodModel;
import javafx.geometry.Rectangle2D;
import javafx.scene.image.Image;
import javafx.scene.shape.Rectangle;


import java.util.Random;

public class BombModel {


    int x;
    int y;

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

    public Image getI() {
        return i;
    }

    public void setI(Image i) {
        this.i = i;
    }

    public int getW() {
        return w;
    }

    public void setW(int w) {
        this.w = w;
    }

    public int getH() {
        return h;
    }

    public void setH(int h) {
        this.h = h;
    }

    Image i;
    int w;
    int h;

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public boolean active;
    public BombModel()	{

        this.active = true;

        this.i = ImageUtil.images.get(String.valueOf("bomb"));

        this.w = 50;
        this.h = 50;

        this.x = (int) (Math.random() * (870 - w + 10));
        this.y = (int) (Math.random() * (560 - h - 40));
    }
    public Rectangle2D getRectangle()
    {
        return new Rectangle2D(x, y, w, h);
    }
}
