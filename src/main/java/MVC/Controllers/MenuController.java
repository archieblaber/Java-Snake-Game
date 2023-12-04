package MVC.Controllers;

import MVC.Main;
import MVC.Models.GameModel;
import MVC.Views.GameView;
import MVC.Views.LeaderboardView;
import MVC.Views.MenuView;
import MVC.Views.SettingsView;
import javafx.event.ActionEvent;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.io.IOException;
import java.util.Objects;

public class MenuController {
    public ImageView backgroundImage1;
    public ImageView backgroundImage2;
    public VBox textContainer;
    public Text text1;
    public Text text2;
    public TextField username;
    public Label savedText;
    GameModel gameModel;



    public void init(GameModel gameModel) {
        this.gameModel = gameModel;

        if (!Objects.equals(GameModel.getCurrentPlayer(), "Guest")) {
            username.setText(GameModel.getCurrentPlayer());
            savedText.setVisible(true);
        }
        else {
            savedText.setVisible(false);
        }

    }



    public void startButtonClicked(ActionEvent actionEvent) throws Exception {
        new GameView().start(Main.primaryStage);
    }

    public void exitButtonClicked(ActionEvent actionEvent) {
        System.exit(0);
    }


    public void settingsButtonClicked(ActionEvent actionEvent) throws Exception {
        SettingsView settingsView = new SettingsView();
        settingsView.init(gameModel);
        settingsView.start(Main.primaryStage);


    }


    public void leaderboardButtonClicked(ActionEvent actionEvent) throws Exception {
        new LeaderboardView().start(Main.primaryStage);
    }

    public void saveButtonClicked(ActionEvent actionEvent) {
        GameModel.setCurrentPlayer((username == null) ? "Guest" : username.getText());
        savedText.setVisible(true);
    }

    public void keyPressed(KeyEvent e) {
        KeyCode keyCode = e.getCode();
        if (keyCode == KeyCode.ENTER) {
            GameModel.setCurrentPlayer((username == null) ? "Guest" : username.getText());
            savedText.setVisible(true);
        }
    }

}
