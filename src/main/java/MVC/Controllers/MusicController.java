package MVC.Controllers;

import MVC.Models.GameModel;
import MVC.Models.MusicModel;
import MVC.Models.SnakeModel;

public class MusicController extends Thread{

    private SnakeModel snakeModel;
    private MusicModel musicModel;

    public void init(SnakeModel snakeModel) {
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


    public void stopMusic() {
        if (musicModel != null) {
            musicModel.player.close();
        }
    }
}
