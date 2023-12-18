package MVC.Views;

import MVC.Controllers.LeaderboardController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * The LeaderboardView class extends Application and is responsible for displaying the leaderboard screen in the game.
 * It loads the view from an FXML file and sets it up on the provided stage.
 * @author Archie Blaber
 */
public class LeaderboardView extends Application {

    /**
     * Starts the leaderboard view on the provided stage.
     * This method loads the leaderboard screen from an FXML file, initialises the controller, sets the scene on the stage,
     * and displays the title. It is the entry point for the JavaFX application.
     *
     * @param stage The primary stage on which to set the leaderboard scene.
     * @throws Exception If an error occurs during loading the FXML file or setting up the view.
     */
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuView.class.getResource("leaderboard-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 870, 560);
        LeaderboardController lbController = fxmlLoader.getController();
        lbController.initialise();

        stage.setTitle("Snake");
        stage.setScene(scene);
    }
}
