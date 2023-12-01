//package MVC;
//
//import java.awt.*;
//import java.util.Random;
//
//public class Food extends SnakeObject
//{
//
//	private static final long serialVersionUID = -3641221053272056036L;
//
//
//
//	public Food()	{
//		this.active = true;
//
//		this.i = ImageUtil.images.get(String.valueOf(new Random().nextInt(10)));
//
//		this.w = i.getWidth(null);
//		this.h = i.getHeight(null);
//
//		this.x = (int) (Math.random() * (870 - w + 10));
//		this.y = (int) (Math.random() * (560 - h - 40));
//	}
//
//	public void eaten(MySnake mySnake)	{
//
//		if (mySnake.getRectangle().intersects(this.getRectangle()) && active && mySnake.active)		{
//			this.active = false;
//			mySnake.changeLength(mySnake.getLength() + 1);
//			mySnake.score += 521;
//		}
//	}
//
//	public void draw(Graphics g)
//	{
//		g.drawImage(i, x, y, null);
//	}
//
//}
