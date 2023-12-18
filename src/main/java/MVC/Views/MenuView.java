package MVC.Views;

import MVC.Controllers.MenuController;
import MVC.Models.GameModel;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * The MenuView class extends Application and is responsible for displaying the main menu screen in the game.
 * It loads and sets up the view from an FXML file and displays it on the given stage.
 * @author Archie Blaber
 */
public class MenuView extends Application {

    private GameModel gameModel;

    /**
     * Initialises the MenuView with the GameModel.
     * This method sets up the view with necessary game model data.
     *
     * @param gameModel The game model containing settings and state information for the game.
     */
    public void init(GameModel gameModel) {
        this.gameModel = gameModel;
    }

    /**
     * Starts the menu view on the provided stage.
     * This method loads the menu screen from FXML, initialises the controller with the GameModel,
     * sets the scene on the stage, and shows the stage.
     * It also sets up a key event handler for the scene.
     *
     * @param stage The primary stage on which to set the menu scene.
     * @throws IOException If an error occurs during loading the FXML file or setting up the view.
     */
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
