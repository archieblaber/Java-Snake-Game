package MVC;

import MVC.Views.MenuView;
import javafx.application.Application;
import javafx.stage.Stage;

import static javafx.application.Application.launch;

public class Main extends Application {

    public static Stage primaryStage;
    public static void main(String[] args) {
        launch(args);

    }

    @Override
    public void start(Stage stage) throws Exception {
        try {
            primaryStage = stage;

            new MenuView().start(primaryStage);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}