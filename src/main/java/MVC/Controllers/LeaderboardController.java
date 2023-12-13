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
    private TableView<LeaderboardModel> tableView;

    @FXML
    private TableColumn<LeaderboardModel, String> usernameCol;

    @FXML
    private TableColumn<LeaderboardModel, String> scoreCol;


    String line, splitOn = ",";
    ObservableList<LeaderboardModel> data = FXCollections.observableArrayList();


    public void initialise() {
        loadData();

        // for each cell in usernameCol, get the value from leaderboardModel that is associated with that call using usernameColValue()
        usernameCol.setCellValueFactory(cellData -> cellData.getValue().usernameColValue());
        scoreCol.setCellValueFactory(cellData -> cellData.getValue().scoreColValue());
        usernameCol.setStyle("-fx-font-family: 'Press Start 2P Regular'; -fx-font-size: 14.0;");


        // Load data into the table
        tableView.setItems(data);
    }

    private void loadData() {
        try (BufferedReader br = new BufferedReader(new FileReader(GameModel.getCsvFilePath()))) {
            while ((line = br.readLine()) != null) {
                String[] row = line.split(splitOn);
                LeaderboardModel lbModel = new LeaderboardModel(row[0], row[1]);
                data.add(lbModel);

            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }
}
