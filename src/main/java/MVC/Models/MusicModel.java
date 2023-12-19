package MVC.Models;

import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * The MusicModel class is responsible for handling music playback in the game.
 * It utilises the JLayer library to play MP3 files.
 * @author Archie Blaber
 */
public class MusicModel {
    public Player player;

    /**
     * Constructs a MusicModel with a specified music file.
     * Initialises the Player object for playing the music file.
     *
     * @param filename The path to the music file.
     * @throws FileNotFoundException if the specified music file is not found.
     * @throws JavaLayerException if an error occurs in the JLayer library while initialising the Player.
     */
    public MusicModel(String filename) throws FileNotFoundException, JavaLayerException {
        player = new Player(new BufferedInputStream(new FileInputStream(filename)));

    }
}
