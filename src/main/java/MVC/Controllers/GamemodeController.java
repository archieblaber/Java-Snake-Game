package MVC.Controllers;

import MVC.Main;
import MVC.GameStart;
import MVC.Views.MenuView;
import javafx.event.ActionEvent;

import java.io.IOException;

/**
 * The GamemodeController class handles the actions related to selecting the game mode in the MVC architecture.
 * It includes methods for handling user interactions on the game mode selection screen, such as choosing difficulty levels or returning to the main menu.
 * @author Archie Blaber
 */

public class GamemodeController {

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
     * Initiates the game with an easy difficulty setting when the easy button is clicked.
     *
     * @param actionEvent The event triggered by clicking the easy difficulty button.
     * @throws Exception If an error occurs during game initialisation or start-up.
     */
    public void easyButtonClicked(ActionEvent actionEvent) throws Exception {
        GameStart gameStart = new GameStart();
        gameStart.init(1);
        gameStart.start(Main.primaryStage);
    }

    /**
     * Initiates the game with a medium difficulty setting when the medium button is clicked.
     *
     * @param actionEvent The event triggered by clicking the medium difficulty button.
     * @throws Exception If an error occurs during game initialisation or start-up.
     */
    public void mediumButtonClicked(ActionEvent actionEvent) throws Exception {
        GameStart gameStart = new GameStart();
        gameStart.init(2);
        gameStart.start(Main.primaryStage);
    }

    /**
     * Initiates the game with a hard difficulty setting when the hard button is clicked.
     *
     * @param actionEvent The event triggered by clicking the hard difficulty button.
     * @throws Exception If an error occurs during game initialisation or start-up.
     */
    public void hardButtonClicked(ActionEvent actionEvent) throws Exception {
        GameStart gameStart = new GameStart();
        gameStart.init(3);
        gameStart.start(Main.primaryStage);
    }
}
