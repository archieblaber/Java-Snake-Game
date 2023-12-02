package MVC.Controllers;

import MVC.Main;
import MVC.Models.GameModel;
import MVC.Views.GameView;
import javafx.event.ActionEvent;

public class MenuController {
    GameModel gameModel;

    public MenuController() {
        this.gameModel = new GameModel();
    }



    public void startButtonClicked(ActionEvent actionEvent) throws Exception {
        new GameView().start(Main.primaryStage);
    }

    public void switchButtonClicked(ActionEvent actionEvent) {
        gameModel.changeCurrentBackground();
    }
}
