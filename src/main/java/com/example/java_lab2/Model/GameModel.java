package Model;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;

import java.util.Random;

public class GameModel {
    private void moveBallToRandomPosition(Circle ball, Random random, Pane gamePane) {
        double newX = ball.getRadius() +
                random.nextDouble() * (gamePane.getWidth() - 2 * ball.getRadius());
        double newY = ball.getRadius() +
                random.nextDouble() * (gamePane.getHeight() - 2 * ball.getRadius());

        ball.setCenterX(newX);
        ball.setCenterY(newY);
    }

}
