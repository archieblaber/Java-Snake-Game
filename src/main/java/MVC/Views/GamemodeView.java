package MVC.Views;

import MVC.Controllers.GamemodeController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The GamemodeView class is responsible for displaying the game mode selection screen in the game.
 * It loads and sets up the view from an FXML file and displays it on the given stage.
 * @author Archie Blaber
 */
public class GamemodeView {

    /**
     * Starts the game mode view on the provided stage.
     * This method loads the game mode selection screen from FXML, sets the scene on the stage,
     * and displays the title.
     *
     * @param stage The primary stage on which to set the game mode scene.
     * @throws Exception If an error occurs during loading the FXML file or setting up the view.
     */
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuView.class.getResource("gamemode-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 870, 560);
        GamemodeController gamemodeController = fxmlLoader.getController();

        stage.setTitle("Snake");
        stage.setScene(scene);
    }
}
