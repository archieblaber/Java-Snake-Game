package MVC.Models;

import MVC.ImageUtil;
import javafx.scene.image.Image;

/**
 * The GameModel class serves as the central model in the game, managing game-wide settings and states.
 * It handles background images, player data, music settings, and maintains a singleton instance for global access.
 * @author Archie Blaber
 */

public class GameModel {
    private static final Image background1 = ImageUtil.images.get("UI-background");
    private static final Image background2 = ImageUtil.images.get("UI-background2");

    public static final String csvFilePathEasy = "src/main/resources/leaderboard-data/easy-data.csv";
    public static final String csvFilePathMedium = "src/main/resources/leaderboard-data/medium-data.csv";
    public static final String csvFilePathHard = "src/main/resources/leaderboard-data/hard-data.csv";

    private static GameModel instance;

    private GameModel() {
    }

    /**
     * Provides global access to the singleton instance of the GameModel.
     * If not instantiated, it creates a new instance.
     *
     * @return The singleton instance of the GameModel.
     */
    public static GameModel getInstance() {
        if (instance == null) {
            synchronized (GameModel.class) {
                if (instance == null) {
                    instance = new GameModel();
                }
            }
        }
        return instance;
    }

    /**
     * Retrieves the current player's name.
     *
     * @return The name of the current player.
     */
    public static String getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Sets the name of the current player.
     *
     * @param currentPlayer The name to set for the current player.
     */
    public static void setCurrentPlayer(String currentPlayer) {
        GameModel.currentPlayer = currentPlayer;
    }

    private static String currentPlayer = "Guest";

    /**
     * Checks if the music is currently playing in the game.
     *
     * @return True if music is playing, false otherwise.
     */
    public static boolean isMusicPlaying() {
        return musicPlaying;
    }

    /**
     * Sets the music playing state in the game.
     *
     * @param musicPlaying True to play music, false to stop.
     */
    public static void setMusicPlaying(boolean musicPlaying) {
        GameModel.musicPlaying = musicPlaying;
    }

    private static volatile boolean musicPlaying = true;

    /**
     * Gets the first background image.
     *
     * @return The first background image.
     */
    public static Image getBackground1() {
        return background1;
    }

    /**
     * Gets the second background image.
     *
     * @return The second background image.
     */
    public static Image getBackground2() {
        return background2;
    }

    public static Image currentBackground = background1;

    /**
     * Changes the current background of the game.
     *
     * @param background The new background image to set.
     */
    public void changeBackground(Image background) {
       currentBackground = background;

    }


}
