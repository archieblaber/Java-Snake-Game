package MVC.Models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * The LeaderboardModel class represents the data model for leaderboard entries.
 * It contains properties for the username and score, which are observable for any changes.
 * @author Archie Blaber
 */
public class LeaderboardModel {
    private final SimpleStringProperty username; // Observable property for username
    private final SimpleIntegerProperty score; // Observable property for score

    /**
     * Constructs a LeaderboardModel with specified username and score.
     *
     * @param c1 The username associated with a leaderboard entry.
     * @param c2 The score associated with a leaderboard entry.
     */
    public LeaderboardModel(String c1, Integer c2) {
        this.username = new SimpleStringProperty(c1);
        this.score = new SimpleIntegerProperty(c2);
    }

    /**
     * Gets the property for the username. This property is observable and can be bound to UI components.
     *
     * @return The observable property for the username.
     */
    public StringProperty usernameColValue() {
        return username;
    }

    /**
     * Gets the property for the score. This property is observable and can be bound to UI components.
     *
     * @return The observable property for the score.
     */
    public IntegerProperty scoreColValue() {
        return score;
    }
}
