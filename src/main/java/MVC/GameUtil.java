package MVC;

import javafx.scene.SnapshotParameters;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.io.InputStream;

/**
 * The GameUtil class provides utility methods for handling game-related operations,
 * such as loading and rotating images.
 * @author Archie Blaber-modified
 */
public class GameUtil {

	/**
	 * Loads an image from the specified path.
	 * This method attempts to load an image resource and returns it as an Image object.
	 * If the image cannot be found or loaded, it prints an error message and returns null.
	 *
	 * @param imagePath The path to the image resource.
	 * @return The loaded Image object, or null if the image cannot be loaded.
	 */
	public static Image getImage(String imagePath) {
		try (InputStream stream = GameUtil.class.getResourceAsStream(imagePath)) {
			if (stream != null) {
				return new Image(stream);
			} else {
				System.err.println("Error: Could not find the specified image!\n");
				return null;
			}
		} catch (IOException e) {
			System.err.println("Error: Could not find the specified image!\n");
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * Rotates the given image by the specified degree.
	 * Creates a new Image that represents the original image rotated by the given angle.
	 *
	 * @param image  The original image to be rotated.
	 * @param degree The degree of rotation.
	 * @return The rotated Image object.
	 */
	public static Image rotateImage(final Image image, final double degree) {
		ImageView imageView = new ImageView(image);
		imageView.setRotate(degree);

		SnapshotParameters params = new SnapshotParameters();
		params.setFill(Color.TRANSPARENT);

		return imageView.snapshot(params, null);
	}
}
