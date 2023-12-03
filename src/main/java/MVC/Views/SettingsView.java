package MVC.Views;

import MVC.Controllers.SettingsController;
import MVC.Models.GameModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class SettingsView extends Application {

    GameModel gameModel;

    DropShadow borderGlow = new DropShadow(BlurType.THREE_PASS_BOX, Color.WHITE, 30, 0.0, 0, 0);

    public void init(GameModel gameModel) {
        this.gameModel = gameModel;
    }

    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuView.class.getResource("settings-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 870, 560);
        SettingsController settingsController = fxmlLoader.getController();
        settingsController.init(gameModel);

        stage.setTitle("Snake");
        stage.setScene(scene);


        Canvas canvas = (Canvas) scene.lookup("#canvas");
        GraphicsContext g = canvas.getGraphicsContext2D();

        Canvas canvas2 = (Canvas) scene.lookup("#canvas2");
        GraphicsContext g2 = canvas2.getGraphicsContext2D();

        g.drawImage(GameModel.getBackground1(), 0, 0, 355, 260);
        g2.drawImage(GameModel.getBackground2(), 0, 0, 355, 260);
        canvas.setEffect(borderGlow);


    }

}
