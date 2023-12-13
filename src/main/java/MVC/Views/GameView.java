package MVC.Views;

import MVC.Controllers.MenuController;
import MVC.Controllers.MusicController;
import MVC.Controllers.GameController;
import MVC.Models.*;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;

public class GameView extends Application {

    SnakeModel snakeModel;
    FoodModel foodModel;
    SnakeView snakeView;
    FoodView foodView;
    GameController gameController;
    MusicModel musicModel;
    MusicController musicController;
    MenuController menuController;
    ExplosionModel explosionModel;
    ExplosionView explosionView;


    public void init(Integer difficulty){
        if (difficulty == 1) {
            snakeModel = new SnakeModel(100, 100);
            snakeModel.setSpeed_XY(3);
            snakeModel.setDifficulty(1);
        }
        else if (difficulty == 2) {
            snakeModel = new SnakeModel(100, 100);
            snakeModel.setSpeed_XY(6);
            snakeModel.setDifficulty(2);
        }
        else if (difficulty == 3) {
            snakeModel = new SnakeModel(100, 100);
            snakeModel.setSpeed_XY(10);
            snakeModel.setDifficulty(3);
        }
    }

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuView.class.getResource("game-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 870, 560);


        stage.setTitle("Snake");
        stage.setScene(scene);
        stage.show();

        Canvas canvas = (Canvas) scene.lookup("#canvas");
        GraphicsContext g = canvas.getGraphicsContext2D();

        snakeModel.reset();
        
        musicController = new MusicController();
        musicController.init(snakeModel);
        snakeView = new SnakeView(snakeModel);

        explosionModel = new ExplosionModel();
        explosionView = new ExplosionView();
        explosionView.init(explosionModel, g);


        gameController = fxmlLoader.getController();
        gameController.init(snakeModel, snakeView, musicController, explosionView);


        musicController.play();
        canvas.requestFocus();
        scene.setOnKeyPressed(e -> gameController.keyPressed(e));




        new startGameLoop(g).start();


    }

    public class startGameLoop extends AnimationTimer {

        private final GraphicsContext g;
        double x = 0, y = 0;
        private long lastFrameTime = 0;
       // SnakeController snakeController = new SnakeController();

        public startGameLoop(GraphicsContext g) {
            this.g = g;
        }

        @Override
        public void handle(long l) {
            if (!snakeModel.isPaused()) {
                gameController.paint(this.g);
            }
            if (snakeModel.getDifficulty() == 2 || snakeModel.getDifficulty() == 3) {


                if (!gameController.getBombView().getBombModel().isActive() && !snakeModel.isEnd()) {
                    x = gameController.getBombView().getBombModel().getX();
                    y = gameController.getBombView().getBombModel().getY();
                    explosionModel.setCurrentFrame(0);


                }
                if (snakeModel.isExploding()) {
                    boolean next = false;


                    if (l - lastFrameTime > ExplosionModel.FRAME_DURATION_MILLIS * 1_000_000) {
                        next = true;
                        lastFrameTime = l;
                    }


                    explosionView.renderExplosionFrame(g, x, y, next);
                    if (explosionModel.getCurrentFrame() >= 29) {
                        snakeModel.setExploding(false);

                    }
                }
                if (snakeModel.isEnd() && !snakeModel.isExploding()) {
                    gameController.paint(this.g);
                    stop();
                }
            }
            else if (snakeModel.isEnd()) {
                stop();
            }



        }
        public void stop() {
            super.stop();
        }
    }
}
