package MVC;

import javafx.geometry.Rectangle2D;

import java.awt.*;

public abstract class SnakeObject
{
    int x;
    int y;
    Image i;
    int w;
    int h;

    public boolean active;


    public Rectangle2D getRectangle()
    {
        return new Rectangle2D(x, y, w, h);
    }
}
