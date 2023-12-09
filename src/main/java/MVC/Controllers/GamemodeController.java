package MVC.Controllers;

import MVC.Main;
import MVC.Views.MenuView;
import javafx.event.ActionEvent;

import java.io.IOException;

public class GamemodeController {
    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }

    public void easyButtonClicked(ActionEvent actionEvent) {
    }

    public void mediumButtonClicked(ActionEvent actionEvent) {
    }

    public void hardButtonClicked(ActionEvent actionEvent) {
    }
}
