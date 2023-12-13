package MVC.Controllers;

import MVC.Main;
import MVC.Models.GameModel;
import MVC.Views.MenuView;
import MVC.Views.SettingsView;
import javafx.event.ActionEvent;
import javafx.scene.canvas.Canvas;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;

public class SettingsController {

    GameModel gameModel;


    public Canvas canvas;
    public Canvas canvas2;

    DropShadow borderGlow = new DropShadow(BlurType.THREE_PASS_BOX, Color.WHITE, 30, 0.0, 0, 0);


    public void init(GameModel gameModel) {
        this.gameModel = gameModel;
    }

    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }

    public void canvas1Clicked(MouseEvent mouseEvent) {
        canvas.setEffect(borderGlow);
        canvas2.setEffect(null);
        Main.gameModel.changeBackground(GameModel.getBackground1());
    }



    public void canvas2Clicked(MouseEvent mouseEvent) {
        canvas.setEffect(null);
        canvas2.setEffect(borderGlow);
        Main.gameModel.changeBackground(GameModel.getBackground2());

    }

}
