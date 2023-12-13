package MVC;

import MVC.Models.GameModel;
import MVC.Views.MenuView;
import MVC.Views.SettingsView;
import javafx.application.Application;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class Main extends Application {

    public static Stage primaryStage;
    public static final GameModel gameModel = new GameModel();
   // SettingsView settingsView = new SettingsView();
    public static void main(String[] args) {
        launch(args);

    }

    @Override
    public void start(Stage stage) throws Exception {
        try {
            primaryStage = stage;
            Font.loadFont(getClass().getResourceAsStream("@/fonts/PressStart2P-Regular.ttf"), 12);


            MenuView menuView = new MenuView();
            menuView.init(gameModel);
            menuView.start(primaryStage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}