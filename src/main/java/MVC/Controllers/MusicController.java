package MVC.Controllers;

import MVC.Models.MusicModel;
import MVC.Models.SnakeModel;

public class MusicController extends Thread{

    private final SnakeModel snakeModel;
    private MusicModel musicModel;

    public MusicController(MusicModel musicModel, SnakeModel snakeModel) {
        this.musicModel = musicModel;
        this.snakeModel = snakeModel;

    }

    public void play()
    {
        new Thread()
        {
            @Override
            public void run()
            {
                super.run();
                try {
                    while(snakeModel.active) {
                        musicModel.player.play();
                    }
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
        }.start();
    }
}
