package MVC;

import MVC.Controllers.MenuController;
import MVC.Controllers.MusicController;
import MVC.Controllers.GameController;
import MVC.Models.*;
import MVC.Views.ExplosionView;
import MVC.Views.FoodView;
import MVC.Views.MenuView;
import MVC.Views.SnakeView;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;

/**
 * The GameStart class extends Application and is responsible for initialising and starting the Snake game.
 * It sets up the game model, views, and controllers, and starts the game loop.
 * @author Archie Blaber
 */
public class GameStart extends Application {

    SnakeModel snakeModel;
    SnakeView snakeView;
    GameController gameController;
    MusicController musicController;
    ExplosionModel explosionModel;
    ExplosionView explosionView;

    /**
     * Initialises the game with the specified difficulty level.
     *
     * @param difficulty The difficulty level of the game (1 for easy, 2 for medium, 3 for hard).
     */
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

    /**
     * Starts the game on the provided stage.
     * This method sets up the game scene, initialises controllers, and starts the game loop.
     *
     * @param stage The primary stage for the game.
     * @throws Exception If an error occurs during loading the FXML file or setting up the game.
     */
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

    /**
     * The startGameLoop class extends AnimationTimer and represents the main game loop.
     * It handles the rendering and updates of the game at each frame.
     */
    public class startGameLoop extends AnimationTimer {

        private final GraphicsContext g;
        double x = 0, y = 0;
        private long lastFrameTime = 0;
       // SnakeController snakeController = new SnakeController();

        /**
         * Constructs a new game loop with a specified GraphicsContext.
         *
         * @param g The GraphicsContext used for rendering the game.
         */
        public startGameLoop(GraphicsContext g) {
            this.g = g;
        }

        /**
         * The main game loop method called in each frame of the animation.
         * It handles game rendering and updates based on the game state.
         *
         * @param l The timestamp of the current frame given in nanoseconds.
         */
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
        /**
         * Stops the game loop.
         */
        public void stop() {
            super.stop();
        }
    }
}
