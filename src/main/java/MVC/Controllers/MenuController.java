package MVC.Controllers;

import MVC.Main;
import MVC.Views.GameView;
import javafx.event.ActionEvent;

public class MenuController {
    public void startButtonClicked(ActionEvent actionEvent) throws Exception {
        new GameView().start(Main.primaryStage);
    }

    public void exitButtonClicked(ActionEvent actionEvent) {
        System.exit(0);
    }
}
