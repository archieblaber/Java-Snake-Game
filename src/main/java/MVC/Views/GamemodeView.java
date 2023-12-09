package MVC.Views;

import MVC.Controllers.GamemodeController;
import MVC.Controllers.SettingsController;
import MVC.Models.GameModel;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.stage.Stage;

public class GamemodeView {


    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuView.class.getResource("gamemode-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 870, 560);
        GamemodeController gamemodeController = fxmlLoader.getController();

        stage.setTitle("Snake");
        stage.setScene(scene);



    }
}
