package MVC.Models;

import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class MusicModel {
    private String filename;
    public Player player;

    public MusicModel(String filename) throws FileNotFoundException, JavaLayerException {
        this.filename = filename;
        player = new Player(new BufferedInputStream(new FileInputStream(filename)));

    }

    public String getFilename() {
        return filename;
    }
}
