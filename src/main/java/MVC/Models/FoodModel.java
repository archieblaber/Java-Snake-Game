package MVC.Models;

import MVC.ImageUtil;
import MVC.SnakeObject;

import java.awt.*;
import java.util.Random;

public class FoodModel extends SnakeObject {

    int x;
    int y;
    Image i;
    int w;
    int h;

    public boolean active;
    public FoodModel()	{

        this.active = true;

        this.i = ImageUtil.images.get(String.valueOf(new Random().nextInt(10)));

        this.w = i.getWidth(null);
        this.h = i.getHeight(null);

        this.x = (int) (Math.random() * (870 - w + 10));
        this.y = (int) (Math.random() * (560 - h - 40));
    }
    public Rectangle getRectangle()
    {
        return new Rectangle(x, y, w, h);
    }
}
