package MVC.Models;

import MVC.ImageUtil;
import javafx.scene.image.Image;

public class GameModel {
    private static final Image background1 = ImageUtil.images.get("UI-background");
    private static final Image background2 = ImageUtil.images.get("UI-background2");

    public static final String csvFilePathEasy = "src/main/resources/leaderboard-data/easy-data.csv";
    public static final String csvFilePathMedium = "src/main/resources/leaderboard-data/medium-data.csv";
    public static final String csvFilePathHard = "src/main/resources/leaderboard-data/hard-data.csv";

    public static String getCurrentPlayer() {
        return currentPlayer;
    }

    public static void setCurrentPlayer(String currentPlayer) {
        GameModel.currentPlayer = currentPlayer;
    }

    private static String currentPlayer = "Guest";

    public static boolean isMusicPlaying() {
        return musicPlaying;
    }

    public static void setMusicPlaying(boolean musicPlaying) {
        GameModel.musicPlaying = musicPlaying;
    }

    private static volatile boolean musicPlaying = true;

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
