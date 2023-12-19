package MVC;

import javafx.scene.image.Image;
import java.util.HashMap;
import java.util.Map;

/**
 * The ImageUtil class is a utility class that preloads and stores commonly used images for the game.
 * It uses a static initialiser to load images into a static map, which can then be accessed throughout the application.
 * @author Archie Blaber-modified
 */
public class ImageUtil
{
	public static Map<String, Image> images = new HashMap<>();

	static
	{
		// snake
		images.put("snake-head-right", GameUtil.getImage("/snake-head-right.png"));
		images.put("snake-body", GameUtil.getImage("/snake-body.png"));
		// obstacles
		images.put("0", GameUtil.getImage("/food-kiwi.png"));
		images.put("1", GameUtil.getImage("/food-lemon.png"));
		images.put("2", GameUtil.getImage("/food-litchi.png"));
		images.put("3", GameUtil.getImage("/food-mango.png"));
		images.put("4", GameUtil.getImage("/food-apple.png"));
		images.put("5", GameUtil.getImage("/food-banana.png"));
		images.put("6", GameUtil.getImage("/food-blueberry.png"));
		images.put("7", GameUtil.getImage("/food-cherry.png"));
		images.put("8", GameUtil.getImage("/food-durian.png"));
		images.put("9", GameUtil.getImage("/food-grape.png"));
		images.put("10", GameUtil.getImage("/food-grapefruit.png"));
		images.put("11", GameUtil.getImage("/food-peach.png"));
		images.put("12", GameUtil.getImage("/food-pear.png"));
		images.put("13", GameUtil.getImage("/food-orange.png"));
		images.put("14", GameUtil.getImage("/food-pineapple.png"));
		images.put("15", GameUtil.getImage("/food-strawberry.png"));
		images.put("16", GameUtil.getImage("/food-watermelon.png"));
		images.put("UI-background", GameUtil.getImage("/UI-background.png"));
		images.put("UI-background2", GameUtil.getImage("/UI-background2.png"));
		images.put("game-scene-01", GameUtil.getImage("/game-scene-01.jpg"));
		images.put("bomb", GameUtil.getImage("/bomb-snake.png"));
		images.put("explosion-sprite-sheet", GameUtil.getImage("/explosion-sprite-sheet.png"));
	}
}
