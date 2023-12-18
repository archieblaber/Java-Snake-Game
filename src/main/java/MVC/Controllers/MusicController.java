package MVC.Controllers;

import MVC.Models.GameModel;
import MVC.Models.MusicModel;
import MVC.Models.SnakeModel;

/**
 * The MusicController class manages the background music for the game.
 * It operates in its own thread to ensure that music playback does not interfere with the game's main thread.
 * @author Archie Blaber
 */

public class MusicController extends Thread{

    private SnakeModel snakeModel;
    private MusicModel musicModel;

    /**
     * Initialises the music controller with the snake model.
     * The snake model is used to determine the state of the game for music playback.
     *
     * @param snakeModel The model representing the snake in the game.
     */
    public void init(SnakeModel snakeModel) {
        this.snakeModel = snakeModel;

    }

    /**
     * Plays the game music in a separate thread.
     * The music plays continuously while the game is active and the music setting is enabled.
     */
    public void play()
    {
        new Thread()
        {
            @Override
            public void run()
            {
                super.run();
                try {
                    while(snakeModel.isActive()) {
                        if (GameModel.isMusicPlaying()) {
                            musicModel = new MusicModel("src/main/resources/frogger.mp3");
                            musicModel.player.play();
                        }
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }.start();
    }


    /**
     * Stops the music playback.
     * This method is called when the game ends or when the player chooses to mute the music.
     */
    public void stopMusic() {
        if (musicModel != null) {
            musicModel.player.close();
        }
    }
}
