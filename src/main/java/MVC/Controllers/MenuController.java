package MVC.Controllers;

import MVC.Main;
import MVC.Models.GameModel;
import MVC.Views.*;
import javafx.event.ActionEvent;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

import java.io.IOException;
import java.util.Objects;

/**
 * The MenuController class handles the main menu's interactions in the game.
 * It manages user input for the username, navigation between different views like settings and leaderboard, and exiting the game.
 * @author Archie Blaber
 */
public class MenuController {
    public TextField username;
    public Label savedText;
    GameModel gameModel;


    /**
     * Initialises the menu controller with the game model.
     * Sets the username field if a player name is already set.
     *
     * @param gameModel The game model containing the current player and other game-related data.
     */
    public void init(GameModel gameModel) {
        this.gameModel = gameModel;

        if (!Objects.equals(GameModel.getCurrentPlayer(), "Guest")) {
            username.setText(GameModel.getCurrentPlayer());
            savedText.setVisible(true);
        }
        else {
            savedText.setVisible(false);
        }

    }

    /**
     * Handles the action when the start button is clicked.
     * Transitions to the game mode selection view.
     *
     * @param actionEvent The event triggered by clicking the start button.
     * @throws Exception If an error occurs during the transition.
     */
    public void startButtonClicked(ActionEvent actionEvent) throws Exception {
        new GamemodeView().start(Main.primaryStage);
    }

    /**
     * Handles the action when the exit button is clicked.
     * Exits the application.
     *
     * @param actionEvent The event triggered by clicking the exit button.
     */
    public void exitButtonClicked(ActionEvent actionEvent) {
        System.exit(0);
    }

    /**
     * Handles the action when the settings button is clicked.
     * Transitions to the settings view.
     *
     * @param actionEvent The event triggered by clicking the settings button.
     * @throws Exception If an error occurs during the transition.
     */
    public void settingsButtonClicked(ActionEvent actionEvent) throws Exception {
        SettingsView settingsView = new SettingsView();
        settingsView.init(gameModel);
        settingsView.start(Main.primaryStage);


    }

    /**
     * Handles the action when the leaderboard button is clicked.
     * Transitions to the leaderboard view.
     *
     * @param actionEvent The event triggered by clicking the leaderboard button.
     * @throws Exception If an error occurs during the transition.
     */
    public void leaderboardButtonClicked(ActionEvent actionEvent) throws Exception {
        new LeaderboardView().start(Main.primaryStage);
    }

    /**
     * Handles the action when the save button is clicked.
     * Saves the current username entered in the text field.
     *
     * @param actionEvent The event triggered by clicking the save button.
     */
    public void saveButtonClicked(ActionEvent actionEvent) {
        GameModel.setCurrentPlayer((username == null) ? "Guest" : username.getText());
        savedText.setVisible(true);
    }

    /**
     * Handles key press events within the menu, specifically for the enter key to save the username.
     *
     * @param e The key event triggered by the user's input.
     */
    public void keyPressed(KeyEvent e) {
        KeyCode keyCode = e.getCode();
        if (keyCode == KeyCode.ENTER) {
            GameModel.setCurrentPlayer((username == null) ? "Guest" : username.getText());
            savedText.setVisible(true);
        }
    }

}
