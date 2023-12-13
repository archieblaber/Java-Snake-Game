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
          //  if (!snakeModel.isActive()) {
          //      writeToCSV();
         //   }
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
        } else {
            writeToCSV();
            musicController.stopMusic();
            snakeModel.setEnd(true);
            g.drawImage(snakeModel.fail, 0, 0, 870, 560);
            this.backButton.setVisible(true);


        }
        snakeView.drawScore(g);
    }

    public void addBomb() {
        boolean added = false;
        while (!added) {
            BombModel bomb = new BombModel();
            if ((abs(snakeModel.getX() - bomb.getX()) < 100 && abs(snakeModel.getY() - bomb.getY()) < 100) || (abs(foodModel.getY() - bomb.getY()) < 30 && abs(snakeModel.getX() - bomb.getX()) < 30)) {
                System.out.println("skipped");
                continue;
            } else {
                bombModel = bomb;
                added = true;
            }
        }
    }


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

    public void checkSnakeStatus() {
        if (!snakeModel.checkNotEatenBody() || !snakeModel.checkNotOOB()) {
            snakeModel.setActive(false);
        }
    }


    public boolean hasHitBomb() {

        if (snakeModel.getRectangle().intersects(bombModel.getRectangle()) && bombModel.active && snakeModel.active) {
            bombModel.active = false;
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

    public void hasEatenFood() {

        if (snakeModel.getRectangle().intersects(foodModel.getRectangle()) && foodModel.active && snakeModel.active) {
            foodModel.active = false;
            snakeModel.setLength(snakeModel.getLength() + 1);
            snakeModel.setScore(snakeModel.getScore() + 10);
        }
    }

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


    public void backButtonClicked(ActionEvent actionEvent) throws IOException {
        new MenuView().start(Main.primaryStage);
    }

    public void resumeButtonClicked(ActionEvent actionEvent) throws Exception {
        snakeModel.setPaused(false);
        canvas.setEffect(null);
        pauseMenu.setVisible(false);
        pauseButton.setVisible(true);
    }

    public void restartButtonClicked(ActionEvent actionEvent) throws Exception {
        snakeModel.setActive(false);
        snakeModel.setEnd(true);
        musicController.stopMusic();

        new GamemodeView().start(Main.primaryStage);
    }

    public void menuButtonClicked(ActionEvent actionEvent) throws IOException {
        snakeModel.setActive(false);
        snakeModel.setEnd(true);
        musicController.stopMusic();
        new MenuView().start(Main.primaryStage);
    }

    public void handleUnmute(MouseEvent mouseEvent) {
        GameModel.setMusicPlaying(true);
        mutedImage.setVisible(false);
        unmutedImage.setVisible(true);
    }

    public void handleMute(MouseEvent mouseEvent) {
        GameModel.setMusicPlaying(false);
        mutedImage.setVisible(true);
        unmutedImage.setVisible(false);
        musicController.stopMusic();
    }

    public void handlePause(MouseEvent mouseEvent) {
        canvas.setEffect(blur);
        snakeModel.setPaused(true);
        pauseMenu.setVisible(true);
        pauseButton.setVisible(false);
    }
}

