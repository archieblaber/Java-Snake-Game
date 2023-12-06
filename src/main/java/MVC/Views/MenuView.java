package MVC.Views;

import MVC.Controllers.MenuController;
import MVC.Main;
import MVC.Models.GameModel;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

public class MenuView extends Application {

    GameModel gameModel;
    SettingsView settingsView;

    public void init(GameModel gameModel) {
        this.gameModel = gameModel;
    }
    @Override
    public void start(Stage stage) throws IOException {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(MenuView.class.getResource("menu-view.fxml"));
            Scene scene = new Scene(fxmlLoader.load(), 870, 560);
            MenuController menuController = fxmlLoader.getController();
            menuController.init(this.gameModel);
            stage.setTitle("Snake");
            stage.setScene(scene);
            stage.show();

            scene.setOnKeyPressed(e -> menuController.keyPressed(e));

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


