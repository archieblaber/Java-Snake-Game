package MVC.Controllers;


import MVC.GameUtil;
import MVC.Main;
import MVC.Models.BombModel;
import MVC.Models.FoodModel;
import MVC.Models.GameModel;
import MVC.Models.SnakeModel;
import MVC.Views.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.effect.GaussianBlur;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

import java.io.FileWriter;
import java.io.IOException;

import static java.lang.Math.abs;
import static java.lang.Math.absExact;

/**
 * The GameController class is responsible for managing the game logic and interactions in the MVC architecture.
 * It handles user inputs, game state updates, and rendering of the game view.
 *
 * @author Archie Blaber
 */

public class GameController {


    @FXML
    public Button backButton;
    public AnchorPane pauseMenu;
    public Canvas canvas;
    public Canvas canvas2;
    public ImageView mutedImage;
    public ImageView unmutedImage;
    public ImageView pauseButton;
    SnakeModel snakeModel;
    FoodModel foodModel;


    BombModel bombModel;
    SnakeView snakeView;
    FoodView foodView;

    public BombView getBombView() {
        return bombView;
    }

    public void setBombView(BombView bombView) {
        this.bombView = bombView;
    }

    BombView bombView;
    GaussianBlur blur;
    MusicController musicController;
    ExplosionView explosionView;


    /**
     * Initialises the game controller with the necessary models and views.
     * Sets up the game based on the difficulty level and initialises game components like food, bombs, etc.
     *
     * @param snakeModel       The model representing the snake in the game.
     * @param snakeView        The view responsible for rendering the snake.
     * @param musicController  The controller handling the game's music.
     * @param explosionView    The view responsible for rendering explosions.
     */
    public void init(SnakeModel snakeModel, SnakeView snakeView, MusicController musicController, ExplosionView explosionView) {
        this.snakeModel = snakeModel;
        this.snakeView = snakeView;
        this.foodModel = new FoodModel();
        this.foodView = new FoodView(this.foodModel);
        if (snakeModel.getDifficulty() == 2 || snakeModel.getDifficulty() == 3) {
            addBomb();
            this.bombView = new BombView(this.bombModel);
        }
        this.explosionView = explosionView;
        this.musicController = musicController;
        this.backButton.setVisible(false);

        pauseMenu.setVisible(false);
        if (GameModel.isMusicPlaying()) {
            unmutedImage.setVisible(true);
            mutedImage.setVisible(false);
        } else {
            unmutedImage.setVisible(false);
            mutedImage.setVisible(true);
        }
        blur = new GaussianBlur();
        blur.setRadius(10.0);

    }

    /**
     * Renders the game's current state to the screen. This includes the snake, food, bombs, and other game elements.
     * Also calls functions which perform a variety of checks such as has the snake eaten itself, has it hit a bomb etc.
     * @param g The graphics context used for rendering.
     */
    public void paint(GraphicsContext g) {

        g.drawImage(GameModel.currentBackground, 0, 0);
        // Ákveða stöðu leiksins.
        if (snakeModel.isActive()) {
            checkSnakeStatus();
            snakeView.draw(g);
            moveSnake();
            if (foodModel.isActive()) {
                foodView.draw(g);
                hasEatenFood();
            } else {
                foodModel = new FoodModel();
                foodView.changeModel(foodModel);
                if (snakeModel.getDifficulty() == 2 || snakeModel.getDifficulty() == 3) {
                    addBomb();
                    bombView.changeModel(bombModel);
                }
            }
            if (snakeModel.getDifficulty() == 2 || snakeModel.getDifficulty() == 3) {
                if (bombModel.isActive()) {
                    bombView.draw(g);
                    if (hasHitBomb()) {
                        if (snakeModel.getDifficulty() == 3) {
                            snakeModel.setActive(false);
                        }
                        snakeModel.setExploding(true);
                    }
                } else {
                    addBomb();
                    bombView.changeModel(bombModel);
                }
            }
            if (!snakeModel.isActive()) {
                writeToCSV();
            }
        } else {
            musicController.stopMusic();
            snakeModel.setEnd(true);
            g.drawImage(snakeModel.fail, 0, 0, 870, 560);
            this.backButton.setVisible(true);


        }
        snakeView.drawScore(g);
    }

    /**
     * Adds a new bomb to the game at a random location.
     */
    public void addBomb() {
        boolean added = false;
        while (!added) {
            BombModel bomb = new BombModel();
            if ((abs(snakeModel.getX() - bomb.getX()) < 100 && abs(snakeModel.getY() - bomb.getY()) < 100) || (abs(foodModel.getY() - bomb.getY()) < 30 && abs(snakeModel.getX() - bomb.getX()) < 30)) {
            } else {
                bombModel = bomb;
                added = true;
            }
        }
    }

    /**
     * Writes the current game score and player data to a CSV file.
     */
    public void writeToCSV() {
        String path;
        if (snakeModel.getDifficulty() == 1) {
            path = GameModel.csvFilePathEasy;
        }
        else if (snakeModel.getDifficulty() == 2) {
            path = GameModel.csvFilePathMedium;
        }
        else {
            path = GameModel.csvFilePathHard;
        }
        try (FileWriter writer = new FileWriter(path, true)) {
            writer.append(GameModel.getCurrentPlayer()).append(", ").append(String.valueOf(snakeModel.getScore())).append("\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Updates the position of the snake based on its current direction.
     */
    public void moveSnake() {
        // láta kvikindið hreyfa sig
        if (snakeModel.isUp()) {
            snakeModel.setY(snakeModel.getY() - snakeModel.getSpeed_XY());
        } else if (snakeModel.isDown()) {
            snakeModel.setY(snakeModel.getY() + snakeModel.getSpeed_XY());
        } else if (snakeModel.isLeft()) {
            snakeModel.setX(snakeModel.getX() - snakeModel.getSpeed_XY());
        } else if (snakeModel.isRight()) {
            snakeModel.setX(snakeModel.getX() + snakeModel.getSpeed_XY());
        }

    }

    /**
     * Checks the current status of the snake, including whether it has eaten itself or gone out of bounds.
     * Updates the game state accordingly.
     */
    public void checkSnakeStatus() {
        if (!snakeModel.checkNotEatenBody() || !snakeModel.checkNotOOB()) {
            snakeModel.setActive(false);
        }
    }

    /**
     * Determines if the snake has collided with a bomb.
     * Adjusts the snake's length and score if a collision occurs, and handles game state changes.
     *
     * @return true if the snake has hit a bomb, false otherwise.
     */
    public boolean hasHitBomb() {

        if (snakeModel.getRectangle().intersects(bombModel.getRectangle()) && bombModel.isActive() && snakeModel.isActive()) {
            bombModel.setActive(false);
            if (snakeModel.getLength() > 3) {
                snakeModel.setLength(snakeModel.getLength() - 3);
                snakeModel.setScore(snakeModel.getScore() - 30);
            } else {
                snakeModel.setActive(false);
            }
            return true;
        } else {
            return false;
        }
    }

    /**
     * Checks if the snake has eaten food.
     * Updates the snake's length and score accordingly.
     */
    public void hasEatenFood() {

        if (snakeModel.getRectangle().intersects(foodModel.getRectangle()) && foodModel.isActive() && snakeModel.isActive()) {
            foodModel.setActive(false);
            snakeModel.setLength(snakeModel.getLength() + 1);
            snakeModel.setScore(snakeModel.getScore() + 10);
        }
    }

    /**
     * Handles key press events to control the snake's movement.
     * Ensures that the snake cannot move in the opposite direction to its current motion.
     *
     * @param e The key event triggered by the user's input.
     */
    public void keyPressed(KeyEvent e) {
        // athugaðu lykilinn
        KeyCode keyCode = e.getCode();

        switch (keyCode) {
            case UP:
                if (!snakeModel.isDown()) {
                    snakeModel.setUp(true);
                    snakeModel.setDown(false);
                    snakeModel.setLeft(false);
                    snakeModel.setRight(false);
                    SnakeModel.setNewImgSnakeHead(GameUtil.rotateImage(SnakeModel.IMG_SNAKE_HEAD, -90));
                }
                break;

            case DOWN:
                if (!snakeModel.isUp()) {
                    snakeModel.setUp(false);
                    snakeModel.setDown(true);
                    snakeModel.setLeft(false);
                    snakeModel.setRight(false);
                    SnakeModel.setNewImgSnakeHead(GameUtil.rotateImage(SnakeModel.IMG_SNAKE_HEAD, 90));
                }
                break;

            case LEFT:
                if (!snakeModel.isRight()) {
                    snakeModel.setUp(false);
                    snakeModel.setDown(false);
                    snakeModel.setLeft(true);
                    snakeModel.setRight(false);
                    SnakeModel.setNewImgSnakeHead(GameUtil.rotateImage(SnakeModel.IMG_SNAKE_HEAD, -180));
                }
                break;

            case RIGHT:
                if (!snakeModel.isLeft()) {
                    snakeModel.setUp(false);
                    snakeModel.setDown(false);
                    snakeModel.setLeft(false);
                    snakeModel.setRight(true);
                    SnakeModel.setNewImgSnakeHead(SnakeModel.IMG_SNAKE_HEAD);
                }
                break;
            case ESCAPE:
                if (snakeModel.isPaused()) {
                    snakeModel.setPaused(false);
                    canvas.setEffect(null);
                    pauseMenu.setVisible(false);
                    pauseButton.setVisible(true);
                } else {
                    canvas.setEffect(blur);
                    snakeModel.setPaused(true);
                    pauseMenu.setVisible(true);
                    pauseButton.setVisible(false);
                }

            default:
                break;
        }
        e.consume();
    }

    /**
     * Handles the action when the back button is clicked.
     * Transitions the game back to the main menu.
     *
     * @param actionEvent The event triggered by clicking the back button.
     * @throws IOException If an input/output error occurs.
     */
    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }

    /**
     * Resumes the game from a paused state when the resume button is clicked.
     *
     * @param actionEvent The event triggered by clicking the resume button.
     * @throws Exception If an error occurs during the game's state transition.
     */
    public void resumeButtonClicked(ActionEvent actionEvent) throws Exception {
        snakeModel.setPaused(false);
        canvas.setEffect(null);
        pauseMenu.setVisible(false);
        pauseButton.setVisible(true);
    }

    /**
     * Restarts the game when the restart button is clicked.
     * Resets the game state and transitions to the game mode view.
     *
     * @param actionEvent The event triggered by clicking the restart button.
     * @throws Exception If an error occurs during the game's restart process.
     */
    public void restartButtonClicked(ActionEvent actionEvent) throws Exception {
        snakeModel.setActive(false);
        snakeModel.setEnd(true);
        musicController.stopMusic();

        new GamemodeView().start(Main.primaryStage);
    }

    /**
     * Handles the action when the menu button is clicked.
     * Transitions the game back to the main menu and stops the game.
     *
     * @param actionEvent The event triggered by clicking the menu button.
     * @throws IOException If an input/output error occurs.
     */
    public void menuButtonClicked(ActionEvent actionEvent) throws IOException {
        snakeModel.setActive(false);
        snakeModel.setEnd(true);
        musicController.stopMusic();
        new MenuView().start(Main.primaryStage);
    }

    /**
     * Unmutes the game's music when the unmute icon is clicked.
     *
     * @param mouseEvent The event triggered by clicking the unmute icon.
     */
    public void handleUnmute(MouseEvent mouseEvent) {
        GameModel.setMusicPlaying(true);
        mutedImage.setVisible(false);
        unmutedImage.setVisible(true);
    }

    /**
     * Mutes the game's music when the mute icon is clicked.
     *
     * @param mouseEvent The event triggered by clicking the mute icon.
     */
    public void handleMute(MouseEvent mouseEvent) {
        GameModel.setMusicPlaying(false);
        mutedImage.setVisible(true);
        unmutedImage.setVisible(false);
        musicController.stopMusic();
    }

    /**
     * Pauses the game when the pause icon is clicked.
     * Applies a blur effect to the game canvas and displays the pause menu.
     *
     * @param mouseEvent The event triggered by clicking the pause icon.
     */
    public void handlePause(MouseEvent mouseEvent) {
        canvas.setEffect(blur);
        snakeModel.setPaused(true);
        pauseMenu.setVisible(true);
        pauseButton.setVisible(false);
    }
}

