package MVC.Views;

import MVC.Controllers.SnakeController;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;

public class GameView extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuView.class.getResource("game-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 870, 560);
        stage.setTitle("Snake");
        stage.setScene(scene);
        stage.show();

        Canvas canvas = (Canvas) scene.lookup("#canvas");
        GraphicsContext g = canvas.getGraphicsContext2D();

        new startGameLoop(g).start();


    }

    private class startGameLoop extends AnimationTimer {

        private final GraphicsContext g;
        SnakeController snakeController = new SnakeController();

        public startGameLoop(GraphicsContext g) {
            this.g = g;
        }

        @Override
        public void handle(long l) {
            snakeCont

        }
    }
}
