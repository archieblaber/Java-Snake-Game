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

public class LeaderboardController {

    @FXML
    private TableView<LeaderboardModel> tableViewEasy;

    @FXML
    private TableColumn<LeaderboardModel, String> usernameColEasy;

    @FXML
    private TableColumn<LeaderboardModel, String> scoreColEasy;

    @FXML
    private TableView<LeaderboardModel> tableViewMedium;

    @FXML
    private TableColumn<LeaderboardModel, String> usernameColMedium;

    @FXML
    private TableColumn<LeaderboardModel, String> scoreColMedium;

    @FXML
    private TableView<LeaderboardModel> tableViewHard;

    @FXML
    private TableColumn<LeaderboardModel, String> usernameColHard;

    @FXML
    private TableColumn<LeaderboardModel, String> scoreColHard;


    String line, splitOn = ",";
    ObservableList<LeaderboardModel> dataEasy = FXCollections.observableArrayList();
    ObservableList<LeaderboardModel> dataMedium = FXCollections.observableArrayList();

    ObservableList<LeaderboardModel> dataHard = FXCollections.observableArrayList();



    public void initialise() {
        loadDataEasy();
        loadDataMedium();
        loadDataHard();


        // for each cell in usernameCol, get the value from leaderboardModel that is associated with that call using usernameColValue()
        usernameColEasy.setCellValueFactory(cellData -> cellData.getValue().usernameColValue());
        scoreColEasy.setCellValueFactory(cellData -> cellData.getValue().scoreColValue());
        usernameColEasy.setStyle("-fx-font-family: 'Press Start 2P Regular'; -fx-font-size: 14.0;");


        // Load data into the table
        tableViewEasy.setItems(dataEasy);

        usernameColMedium.setCellValueFactory(cellData -> cellData.getValue().usernameColValue());
        scoreColMedium.setCellValueFactory(cellData -> cellData.getValue().scoreColValue());
        usernameColMedium.setStyle("-fx-font-family: 'Press Start 2P Regular'; -fx-font-size: 14.0;");


        tableViewMedium.setItems(dataMedium);

        usernameColHard.setCellValueFactory(cellData -> cellData.getValue().usernameColValue());
        scoreColHard.setCellValueFactory(cellData -> cellData.getValue().scoreColValue());
        usernameColHard.setStyle("-fx-font-family: 'Press Start 2P Regular'; -fx-font-size: 14.0;");


        tableViewHard.setItems(dataHard);
    }

    private void loadDataEasy() {
        try (BufferedReader br = new BufferedReader(new FileReader(GameModel.csvFilePathEasy))) {
            while ((line = br.readLine()) != null) {
                String[] row = line.split(splitOn);
                LeaderboardModel lbModel = new LeaderboardModel(row[0], row[1]);
                dataEasy.add(lbModel);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadDataMedium() {
        try (BufferedReader br = new BufferedReader(new FileReader(GameModel.csvFilePathMedium))) {
            while ((line = br.readLine()) != null) {
                String[] row = line.split(splitOn);
                LeaderboardModel lbModel = new LeaderboardModel(row[0], row[1]);
                dataMedium.add(lbModel);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadDataHard() {
        try (BufferedReader br = new BufferedReader(new FileReader(GameModel.csvFilePathHard))) {
            while ((line = br.readLine()) != null) {
                String[] row = line.split(splitOn);
                LeaderboardModel lbModel = new LeaderboardModel(row[0], row[1]);
                dataHard.add(lbModel);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }
}
