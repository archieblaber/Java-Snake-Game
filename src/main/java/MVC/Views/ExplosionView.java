package MVC.Views;

import MVC.Models.ExplosionModel;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ExplosionView {
    ExplosionModel explosionModel;
    GraphicsContext g;


    public void init(ExplosionModel explosionModel, GraphicsContext g) throws Exception {
        this.g = g;
        this.explosionModel = explosionModel;
    }


    public void start(double x, double y) {

        explosionModel.setCurrentFrame(0);
        AnimationTimer animationTimer = new AnimationTimer() {
            private long lastFrameTime = 0;

            @Override
            public void handle(long now) { // now is a parameter that represents the current timestamp in nanoseconds
                // now - lastFrameTime calculates the amount of time since the last frame in nanoseconds
                if (now - lastFrameTime > ExplosionModel.FRAME_DURATION_MILLIS * 1_000_000) {
                    renderExplosionFrame(g, x, y, true);
                    lastFrameTime = now;
                    if (explosionModel.getCurrentFrame() >= 28) {
                        System.out.println("hello");
                        stop();
                    }
                }
            }
        };
        animationTimer.start();

    }



    public void renderExplosionFrame(GraphicsContext gc, double coordX, double coordY, boolean next) {

        int columnIndex = explosionModel.getCurrentFrame() % ExplosionModel.SPRITESHEET_COLUMNS;
        int rowIndex = explosionModel.getCurrentFrame() / ExplosionModel.SPRITESHEET_COLUMNS;

        double sourceX = columnIndex * ExplosionModel.SPRITE_WIDTH;
        double sourceY = rowIndex * ExplosionModel.SPRITE_HEIGHT;


        gc.drawImage(explosionModel.getSpriteSheet(), sourceX, sourceY, ExplosionModel.SPRITE_WIDTH, ExplosionModel.SPRITE_HEIGHT, coordX, coordY, 50, 50);

        // Move to the next frame
        if (next) {
            System.out.println("meow");
            explosionModel.setCurrentFrame(explosionModel.getCurrentFrame() + 1);
        }
    }

}
