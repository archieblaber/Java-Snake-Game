package MVC.Views;

import MVC.Controllers.MenuController;
import MVC.Controllers.MusicController;
import MVC.Controllers.GameController;
import MVC.Models.MusicModel;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;
import MVC.Models.FoodModel;
import MVC.Models.SnakeModel;

public class GameView extends Application {

    SnakeModel snakeModel;
    FoodModel foodModel;
    SnakeView snakeView;
    FoodView foodView;
    GameController gameController;
    MusicModel musicModel;
    MusicController musicController;
    MenuController menuController;



    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuView.class.getResource("game-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 870, 560);


        stage.setTitle("Snake");
        stage.setScene(scene);
        stage.show();

        Canvas canvas = (Canvas) scene.lookup("#canvas");
        GraphicsContext g = canvas.getGraphicsContext2D();

        snakeModel = new SnakeModel(100, 100);
        snakeModel.reset();
        foodModel = new FoodModel();
        
        musicController = new MusicController();
        musicController.init(snakeModel);
        snakeView = new SnakeView(snakeModel);
        foodView = new FoodView(foodModel);

        gameController = fxmlLoader.getController();
        gameController.init(snakeModel, foodModel, snakeView, foodView, musicController);


        musicController.play();
        canvas.requestFocus();
        scene.setOnKeyPressed(e -> gameController.keyPressed(e));




        new startGameLoop(g).start();


    }

    public class startGameLoop extends AnimationTimer {

        private final GraphicsContext g;
       // SnakeController snakeController = new SnakeController();

        public startGameLoop(GraphicsContext g) {
            this.g = g;
        }

        @Override
        public void handle(long l) {
            if (!snakeModel.isPaused()) {
                gameController.paint(this.g);
            }
            if (snakeModel.isEnd()) {
                stop();
            }



        }
        public void stop() {
            super.stop();
        }
    }
}
