package MVC;

import javafx.scene.image.Image;

import javax.imageio.ImageIO;
import java.io.IOException;
import java.io.InputStream;

public class GameUtil {

	public static Image getImage(String imagePath) {
		try (InputStream stream = GameUtil.class.getResourceAsStream(imagePath)) {
			if (stream != null) {
				return new Image(stream);
			} else {
				System.err.println("VILLA: FINN EKKI TILTEKNA MYNDIN!\n");
				return null; // Handle the case where the image is not found
			}
		} catch (IOException e) {
			System.err.println("VILLA: FINN EKKI TILTEKNA MYNDIN!\n");
			e.printStackTrace();
			return null;
		}
	}

	public static Image rotateImage(final Image image, final double degree) {
		javafx.scene.canvas.Canvas canvas = new javafx.scene.canvas.Canvas();
		javafx.scene.canvas.GraphicsContext graphicsContext = canvas.getGraphicsContext2D();
		canvas.setWidth(image.getWidth());
		canvas.setHeight(image.getHeight());

		graphicsContext.rotate(degree);
		graphicsContext.drawImage(image, 0, 0);

		return canvas.snapshot(null, null);
	}
}
