package MVC.Models;

import MVC.ImageUtil;
import javafx.scene.image.Image;

public class GameModel {
    private static final Image background1 = ImageUtil.images.get("UI-background");
    private static final Image background2 = ImageUtil.images.get("UI-background2");

    public static String getCsvFilePath() {
        return csvFilePath;
    }

    private static String csvFilePath = "src/main/resources/leaderboard-data/data.csv";

    public static String getCurrentPlayer() {
        return currentPlayer;
    }

    public static void setCurrentPlayer(String currentPlayer) {
        GameModel.currentPlayer = currentPlayer;
    }

    private static String currentPlayer = "Guest";

    public static Image getBackground1() {
        return background1;
    }
    public static Image getBackground2() {
        return background2;
    }

    public static Image currentBackground = background1;

    public void changeBackground(Image background) {
       currentBackground = background;

    }


}
