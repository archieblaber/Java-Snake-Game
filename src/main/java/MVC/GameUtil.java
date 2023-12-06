package MVC;

import javafx.scene.SnapshotParameters;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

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
		ImageView imageView = new ImageView(image);
		imageView.setRotate(degree);

		SnapshotParameters paras = new SnapshotParameters();
		paras.setFill(Color.TRANSPARENT);

		return(imageView.snapshot(paras, null));

	}
}
