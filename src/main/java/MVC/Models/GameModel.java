package MVC.Models;

import MVC.ImageUtil;
import javafx.scene.image.Image;

public class GameModel {
    private static final Image background1 = ImageUtil.images.get("UI-background");
    private static final Image background2 = ImageUtil.images.get("UI-background2");

    public static Image getBackground1() {
        return background1;
    }
    public static Image getBackground2() {
        return background2;
    }

    public static Image currentBackground = background1;

    public void changeCurrentBackground() {
        if (currentBackground == background1) {
            currentBackground = background2;
        }
        else {
            currentBackground = background1;
        }

    }


}
