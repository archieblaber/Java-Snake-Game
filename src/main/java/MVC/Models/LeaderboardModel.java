package MVC.Models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class LeaderboardModel {
    private final SimpleStringProperty username; // basically just a string that can be observed to see if changes are made
    private final SimpleStringProperty score;

    public LeaderboardModel(String c1, String c2) {
        this.username = new SimpleStringProperty(c1);
        this.score = new SimpleStringProperty(c2);
    }


    public StringProperty usernameColValue() {
        return username;
    }

    public StringProperty scoreColValue() {
        return score;
    }
}
