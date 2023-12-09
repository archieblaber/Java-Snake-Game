package MVC.Controllers;

import MVC.Main;
import MVC.Views.GameView;
import MVC.Views.MenuView;
import javafx.event.ActionEvent;

import java.io.IOException;

public class GamemodeController {
    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }

    public void easyButtonClicked(ActionEvent actionEvent) throws Exception {
        GameView gameView = new GameView();
        gameView.init(1);
        gameView.start(Main.primaryStage);
    }

    public void mediumButtonClicked(ActionEvent actionEvent) throws Exception {
        GameView gameView = new GameView();
        gameView.init(2);
        gameView.start(Main.primaryStage);
    }

    public void hardButtonClicked(ActionEvent actionEvent) throws Exception {
        GameView gameView = new GameView();
        gameView.init(3);
        gameView.start(Main.primaryStage);
    }
}
