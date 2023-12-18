package MVC;

import MVC.Models.GameModel;
import MVC.Views.MenuView;
import MVC.Views.SettingsView;
import javafx.application.Application;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

/**
 * The Main class extends Application and serves as the entry point for the Snake game.
 * It initialises and starts the primary stage of the game, setting up the initial view.
 * @author Archie Blaber-modified
 */
public class Main extends Application {

    public static Stage primaryStage;
    public static final GameModel gameModel = GameModel.getInstance();
   // SettingsView settingsView = new SettingsView();

    /**
     * The main method that launches the JavaFX application.
     *
     * @param args Command-line arguments passed to the application.
     */
    public static void main(String[] args) {
        launch(args);

    }

    /**
     * Starts the primary stage of the application.
     * Initialises the game model and loads the initial menu view.
     *
     * @param stage The primary stage for this application, onto which the application scene can be set.
     * @throws Exception If any exception occurs during the initialisation and starting of the primary stage.
     */
    @Override
    public void start(Stage stage) throws Exception {
        try {
            primaryStage = stage;
            Font.loadFont(getClass().getResourceAsStream("/fonts/PressStart2P-Regular.ttf"), 12);


            MenuView menuView = new MenuView();
            menuView.init(gameModel);
            menuView.start(primaryStage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}