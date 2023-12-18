package MVC.Controllers;

import MVC.Main;
import MVC.Models.GameModel;
import MVC.Views.MenuView;
import MVC.Views.SettingsView;
import javafx.event.ActionEvent;
import javafx.scene.canvas.Canvas;
import javafx.scene.effect.BlurType;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * The SettingsController class manages interactions within the settings view of the game.
 * It handles the user's choices for settings such as background selection and sound muting.
 * @author Archie Blaber
 */
public class SettingsController {

    public ImageView unmutedImage;
    public ImageView mutedImage;
    GameModel gameModel;


    public Canvas canvas;
    public Canvas canvas2;

    DropShadow borderGlow = new DropShadow(BlurType.THREE_PASS_BOX, Color.WHITE, 30, 0.0, 0, 0);

    /**
     * Initialises the settings controller with the game model.
     * Sets up the initial view state of the mute/unmute icons based on the current game settings.
     *
     * @param gameModel The game model containing settings and state information.
     */
    public void init(GameModel gameModel) {
        if (GameModel.isMusicPlaying()) {
            unmutedImage.setVisible(true);
            mutedImage.setVisible(false);
        }
        else {
            unmutedImage.setVisible(false);
            mutedImage.setVisible(true);
        }
        this.gameModel = gameModel;
    }

    /**
     * Handles the action when the back button is clicked.
     * Transitions back to the main menu view.
     *
     * @param actionEvent The event triggered by clicking the back button.
     * @throws IOException If an input/output error occurs.
     */
    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }

    /**
     * Handles the selection of the first canvas background.
     * Applies a visual effect to indicate selection and updates the game model.
     *
     * @param mouseEvent The event triggered by clicking on the first canvas.
     */
    public void canvas1Clicked(MouseEvent mouseEvent) {
        canvas.setEffect(borderGlow);
        canvas2.setEffect(null);
        Main.gameModel.changeBackground(GameModel.getBackground1());
    }

    /**
     * Handles the selection of the second canvas background.
     * Applies a visual effect to indicate selection and updates the game model.
     *
     * @param mouseEvent The event triggered by clicking on the second canvas.
     */
    public void canvas2Clicked(MouseEvent mouseEvent) {
        canvas.setEffect(null);
        canvas2.setEffect(borderGlow);
        Main.gameModel.changeBackground(GameModel.getBackground2());

    }

    /**
     * Handles the action to unmute the game's music.
     * Updates the game model and the view state of the mute/unmute icons.
     *
     * @param mouseEvent The event triggered by clicking on the unmute icon.
     */
    public void handleUnmute(MouseEvent mouseEvent) {
        GameModel.setMusicPlaying(true);
        mutedImage.setVisible(false);
        unmutedImage.setVisible(true);
    }

    /**
     * Handles the action to mute the game's music.
     * Updates the game model and the view state of the mute/unmute icons.
     *
     * @param mouseEvent The event triggered by clicking on the mute icon.
     */
    public void handleMute(MouseEvent mouseEvent) {
        GameModel.setMusicPlaying(false);
        mutedImage.setVisible(true);
        unmutedImage.setVisible(false);
    }
}
