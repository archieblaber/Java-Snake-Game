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

/**
 * The SettingsView class extends Application and is responsible for displaying the settings screen in the game.
 * It loads and sets up the view from an FXML file and displays it on the given stage.
 * @author Archie Blaber
 */
public class SettingsView extends Application {

    private GameModel gameModel;
    private DropShadow borderGlow = new DropShadow(BlurType.THREE_PASS_BOX, Color.WHITE, 30, 0.0, 0, 0);

    /**
     * Initialises the SettingsView with the GameModel.
     * This method sets up the view with necessary game model data.
     *
     * @param gameModel The game model containing settings and state information for the game.
     */
    public void init(GameModel gameModel) {
        this.gameModel = gameModel;
    }

    /**
     * Starts the settings view on the provided stage.
     * This method loads the settings screen from FXML, initialises the controller with the GameModel,
     * sets the scene on the stage, and prepares the canvas elements.
     *
     * @param stage The primary stage on which to set the settings scene.
     * @throws Exception If an error occurs during loading the FXML file or setting up the view.
     */
    @Override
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
