package MVC.Views;

import MVC.Controllers.LeaderboardController;
import MVC.Controllers.SettingsController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class LeaderboardView extends Application {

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
