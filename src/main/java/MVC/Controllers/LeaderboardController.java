package MVC.Controllers;

import MVC.Main;
import MVC.Models.GameModel;
import MVC.Models.LeaderboardModel;
import MVC.Views.MenuView;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;


/**
 * The LeaderboardController class is responsible for managing the leaderboard views in the game.
 * It handles the display of player scores across different difficulty levels (easy, medium, hard).
 * @author Archie Blaber
 */
public class LeaderboardController {

    @FXML
    private TableView<LeaderboardModel> tableViewEasy;

    @FXML
    private TableColumn<LeaderboardModel, String> usernameColEasy;

    @FXML
    private TableColumn<LeaderboardModel, Integer> scoreColEasy;

    @FXML
    private TableView<LeaderboardModel> tableViewMedium;

    @FXML
    private TableColumn<LeaderboardModel, String> usernameColMedium;

    @FXML
    private TableColumn<LeaderboardModel, Integer> scoreColMedium;

    @FXML
    private TableView<LeaderboardModel> tableViewHard;

    @FXML
    private TableColumn<LeaderboardModel, String> usernameColHard;

    @FXML
    private TableColumn<LeaderboardModel, Integer> scoreColHard;


    String line, splitOn = ",";
    ObservableList<LeaderboardModel> dataEasy = FXCollections.observableArrayList();
    ObservableList<LeaderboardModel> dataMedium = FXCollections.observableArrayList();

    ObservableList<LeaderboardModel> dataHard = FXCollections.observableArrayList();


    /**
     * Initialises the leaderboard controller. This method sets up the table views and loads the leaderboard data for each difficulty level.
     */
    public void initialise() {
        loadDataEasy();
        loadDataMedium();
        loadDataHard();


        // for each cell in usernameCol, get the value from leaderboardModel that is associated with that call using usernameColValue()
        usernameColEasy.setCellValueFactory(cellData -> cellData.getValue().usernameColValue());
        scoreColEasy.setCellValueFactory(cellData -> cellData.getValue().scoreColValue().asObject());
        usernameColEasy.setStyle("-fx-font-family: 'Press Start 2P Regular'; -fx-font-size: 14.0;");


        // Load data into the table
        tableViewEasy.setItems(dataEasy);

        usernameColMedium.setCellValueFactory(cellData -> cellData.getValue().usernameColValue());
        scoreColMedium.setCellValueFactory(cellData -> cellData.getValue().scoreColValue().asObject());
        usernameColMedium.setStyle("-fx-font-family: 'Press Start 2P Regular'; -fx-font-size: 14.0;");


        tableViewMedium.setItems(dataMedium);

        usernameColHard.setCellValueFactory(cellData -> cellData.getValue().usernameColValue());
        scoreColHard.setCellValueFactory(cellData -> cellData.getValue().scoreColValue().asObject());
        usernameColHard.setStyle("-fx-font-family: 'Press Start 2P Regular'; -fx-font-size: 14.0;");


        tableViewHard.setItems(dataHard);
    }

    /**
     * Loads the leaderboard data for the easy difficulty level and fills in the table view.
     */
    private void loadDataEasy() {
        try (BufferedReader br = new BufferedReader(new FileReader(GameModel.csvFilePathEasy))) {
            while ((line = br.readLine()) != null) {
                String[] row = line.split(splitOn);
                LeaderboardModel lbModel = new LeaderboardModel(row[0], Integer.parseInt(row[1].trim()));
                dataEasy.add(lbModel);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads the leaderboard data for the medium difficulty level and fills in the table view.
     */
    private void loadDataMedium() {
        try (BufferedReader br = new BufferedReader(new FileReader(GameModel.csvFilePathMedium))) {
            while ((line = br.readLine()) != null) {
                String[] row = line.split(splitOn);
                LeaderboardModel lbModel = new LeaderboardModel(row[0], Integer.parseInt(row[1].trim()));
                dataMedium.add(lbModel);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads the leaderboard data for the hard difficulty level and populates the respective table view.
     */
    private void loadDataHard() {
        try (BufferedReader br = new BufferedReader(new FileReader(GameModel.csvFilePathHard))) {
            while ((line = br.readLine()) != null) {
                String[] row = line.split(splitOn);
                LeaderboardModel lbModel = new LeaderboardModel(row[0], Integer.parseInt(row[1].trim()));
                dataHard.add(lbModel);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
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
}
