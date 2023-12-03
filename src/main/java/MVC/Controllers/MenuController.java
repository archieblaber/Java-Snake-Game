package MVC.Controllers;

import MVC.Main;
import MVC.Models.GameModel;
import MVC.Views.GameView;
import MVC.Views.MenuView;
import MVC.Views.SettingsView;
import javafx.event.ActionEvent;
import javafx.scene.canvas.Canvas;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.Glow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;

import java.io.IOException;

public class MenuController {
    public ImageView backgroundImage1;
    public ImageView backgroundImage2;
    public VBox textContainer;
    public Text text1;
    public Text text2;
    public Canvas canvas;
    public Canvas canvas2;
    GameModel gameModel;
    SettingsView settingsView;


    public MenuController() {
        this.gameModel = new GameModel();
        this.settingsView = new SettingsView();
    }



    public void startButtonClicked(ActionEvent actionEvent) throws Exception {
        new GameView().start(Main.primaryStage);
    }

    public void exitButtonClicked(ActionEvent actionEvent) {
        System.exit(0);
    }

    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }

    public void settingsButtonClicked(ActionEvent actionEvent) throws Exception {
        new SettingsView().start(Main.primaryStage);

    }

    public void canvas1Clicked(MouseEvent mouseEvent) {
        settingsView.draw_glow(canvas, canvas2);
        gameModel.changeBackground(GameModel.getBackground1());
    }



    public void canvas2Clicked(MouseEvent mouseEvent) {
        settingsView.draw_glow(canvas2, canvas);
        gameModel.changeBackground(GameModel.getBackground2());

    }

    public void leaderboardButtonClicked(ActionEvent actionEvent) {
    }
}
