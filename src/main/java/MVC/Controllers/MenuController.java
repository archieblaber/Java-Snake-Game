package MVC.Controllers;

import MVC.Main;
import MVC.Models.GameModel;
import MVC.Views.GameView;
import MVC.Views.SettingsView;
import javafx.event.ActionEvent;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class MenuController {
    public ImageView backgroundImage1;
    public ImageView backgroundImage2;
    public VBox textContainer;
    public Text text1;
    public Text text2;
    public Canvas canvas;
    public Canvas canvas2;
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

    public void settingsButtonClicked(ActionEvent actionEvent) throws Exception {
        new SettingsView().start(Main.primaryStage);
    }
}
