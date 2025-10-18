package io.github.wallder059.sensorgame;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import java.util.ArrayList;
import java.util.List;

public class Main extends ApplicationAdapter {
    private SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private BitmapFont font;

    private float ballX, ballY;
    private float ballRadius = 25;
    private float screenWidth, screenHeight;
    private boolean gameStarted = false;
    private boolean gameOver = false;
    private boolean levelCompleted = false;
    private int currentLevel = 1;
    private int score = 0;
    private float gameTime = 0;

    private float accelX = 0;
    private float accelY = 0;
    private float velocityX = 0;
    private float velocityY = 0;

    private List<Checkpoint> checkpoints;
    private int currentCheckpoint = 0;
    private float targetX, targetY;
    private float targetRadius = 40;
    private boolean targetReached = false;
    private static class Checkpoint {
        float x, y;

        Checkpoint(float x, float y) {
            this.x = x;
            this.y = y;
        }
    }

    @Override
    public void create() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        font = new BitmapFont();
        font.getData().setScale(2);

        screenWidth = Gdx.graphics.getWidth();
        screenHeight = Gdx.graphics.getHeight();

        initializeLevel();
    }

    private void initializeLevel() {
        ballX = 50;
        ballY = screenHeight / 2;

        checkpoints = new ArrayList<>();

        if (currentLevel == 1) {
            checkpoints.add(new Checkpoint(150, screenHeight / 2));
            checkpoints.add(new Checkpoint(300, screenHeight / 2));
            checkpoints.add(new Checkpoint(450, screenHeight / 2));
            targetX = screenWidth - 100;
            targetY = screenHeight / 2;
        } else if (currentLevel == 2) {
            checkpoints.add(new Checkpoint(150, screenHeight - 150));
            checkpoints.add(new Checkpoint(300, 150));
            checkpoints.add(new Checkpoint(450, screenHeight - 150));
            targetX = screenWidth - 100;
            targetY = 150;
        } else {
            checkpoints.add(new Checkpoint(150, screenHeight - 200));
            checkpoints.add(new Checkpoint(300, 200));
            checkpoints.add(new Checkpoint(450, screenHeight - 200));
            checkpoints.add(new Checkpoint(600, 200));
            targetX = screenWidth - 100;
            targetY = screenHeight - 200;
        }

        currentCheckpoint = 0;
        targetReached = false;
        levelCompleted = false;
    }

    @Override
    public void render() {
        ScreenUtils.clear(0.1f, 0.1f, 0.3f, 1f);

        updateAccelerometer();

        updateGame();

        drawGame();
    }

    private void updateAccelerometer() {

        accelX = Gdx.input.getAccelerometerX();
        accelY = Gdx.input.getAccelerometerY();

        
        float deadZone = 0.3f;
        float sensitivity = 0.2f;
        float adjustedAccelX = 0;
        float adjustedAccelY = 0;

        if (Math.abs(accelX) > deadZone) {
            adjustedAccelX = (accelX - Math.signum(accelX) * deadZone) * sensitivity;
        }

        if (Math.abs(accelY) > deadZone) {
            adjustedAccelY = (accelY - Math.signum(accelY) * deadZone) * sensitivity;
        }

        velocityX += adjustedAccelX;
        velocityY += adjustedAccelY;
        float maxVelocity = 8.0f;
        if (Math.abs(velocityX) > maxVelocity) {
            velocityX = Math.signum(velocityX) * maxVelocity;
        }
        if (Math.abs(velocityY) > maxVelocity) {
            velocityY = Math.signum(velocityY) * maxVelocity;
        }

        velocityX *= 0.95f;
        velocityY *= 0.95f;
    }

    private void updateGame() {
        if (!gameStarted) {
            return;
        }

        if (gameOver || levelCompleted) {
            return;
        }

        ballX += velocityX;
        ballY += velocityY;
        if (ballX - ballRadius < 0) {
            ballX = ballRadius;
            velocityX = -velocityX * 0.5f;
        }
        if (ballX + ballRadius > screenWidth) {
            ballX = screenWidth - ballRadius;
            velocityX = -velocityX * 0.5f;
        }
        if (ballY - ballRadius < 0) {
            ballY = ballRadius;
            velocityY = -velocityY * 0.5f;
        }
        if (ballY + ballRadius > screenHeight) {
            ballY = screenHeight - ballRadius;
            velocityY = -velocityY * 0.5f;
        }

        checkCheckpoints();

        checkTargetReached();

        gameTime += Gdx.graphics.getDeltaTime();
    }

    private void checkCheckpoints() {
        if (currentCheckpoint < checkpoints.size()) {
            Checkpoint checkpoint = checkpoints.get(currentCheckpoint);
            float distance = (float) Math.sqrt(
                Math.pow(ballX - checkpoint.x, 2) + Math.pow(ballY - checkpoint.y, 2)
            );

            if (distance < 50) {
                currentCheckpoint++;
                score += 10;
            }
        }
    }

    private void checkTargetReached() {
        if (currentCheckpoint >= checkpoints.size()) {
            float distance = (float) Math.sqrt(
                Math.pow(ballX - targetX, 2) + Math.pow(ballY - targetY, 2)
            );

            if (distance < targetRadius) {
                targetReached = true;
                levelCompleted = true;
                score += 50;
            }
        }
    }

    private void drawGame() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        if (checkpoints.size() > 1) {
            shapeRenderer.setColor(Color.WHITE);
            shapeRenderer.rectLine(50, screenHeight / 2, checkpoints.get(0).x, checkpoints.get(0).y, 8);

            for (int i = 0; i < checkpoints.size() - 1; i++) {
                Checkpoint current = checkpoints.get(i);
                Checkpoint next = checkpoints.get(i + 1);
                shapeRenderer.rectLine(current.x, current.y, next.x, next.y, 8);
            }

            if (checkpoints.size() > 0) {
                Checkpoint last = checkpoints.get(checkpoints.size() - 1);
                shapeRenderer.rectLine(last.x, last.y, targetX, targetY, 8);
            }
        }

        for (int i = 0; i < checkpoints.size(); i++) {
            Checkpoint checkpoint = checkpoints.get(i);
            if (i < currentCheckpoint) {
                shapeRenderer.setColor(Color.YELLOW);
            } else if (i == currentCheckpoint) {
                shapeRenderer.setColor(Color.CYAN);
            } else {
                shapeRenderer.setColor(Color.GREEN);
            }
            shapeRenderer.circle(checkpoint.x, checkpoint.y, 25);
        }

        if (currentCheckpoint >= checkpoints.size()) {
            if (targetReached) {
                shapeRenderer.setColor(Color.YELLOW);
            } else {
                shapeRenderer.setColor(Color.ORANGE);
            }
            shapeRenderer.circle(targetX, targetY, targetRadius);
        }

        shapeRenderer.setColor(Color.RED);
        shapeRenderer.circle(ballX, ballY, ballRadius);

        shapeRenderer.end();

        batch.begin();

        if (!gameStarted) {
            font.getData().setScale(3.5f);
            font.setColor(Color.WHITE);

            float centerX = screenWidth / 2;
            float centerY = screenHeight / 2;

            font.draw(batch, "¡BIENVENIDO!", centerX - 200, centerY + 100);

            font.getData().setScale(2.0f);
            font.draw(batch, "Inclina tu dispositivo para mover la pelota", centerX - 300, centerY + 50);
            font.draw(batch, "Sigue el camino verde hasta el objetivo naranja", centerX - 350, centerY);
            font.draw(batch, "Toca la pantalla para comenzar", centerX - 200, centerY - 50);

            font.getData().setScale(2);

            if (Gdx.input.justTouched()) {
                gameStarted = true;
            }
        } else if (levelCompleted) {
            font.setColor(Color.GREEN);
            font.draw(batch, "¡Nivel " + currentLevel + " Completado!", 50, screenHeight - 100);
            font.draw(batch, "Puntuación: " + score, 50, screenHeight - 150);
            font.draw(batch, "Tiempo: " + String.format("%.1f", gameTime) + "s", 50, screenHeight - 200);
            font.draw(batch, "Toca para siguiente nivel", 50, screenHeight - 250);

            if (Gdx.input.justTouched()) {
                nextLevel();
            }
        } else if (gameOver) {
            font.setColor(Color.YELLOW);
            font.draw(batch, "¡Juego Terminado!", 50, screenHeight - 100);
            font.draw(batch, "Puntuación: " + score, 50, screenHeight - 150);
            font.draw(batch, "Tiempo: " + String.format("%.1f", gameTime) + "s", 50, screenHeight - 200);
            font.draw(batch, "Toca para reiniciar", 50, screenHeight - 250);

            if (Gdx.input.justTouched()) {
                resetGame();
            }
        } else {
            font.setColor(Color.WHITE);
            font.draw(batch, "Nivel: " + currentLevel, 20, screenHeight - 30);
            font.draw(batch, "Puntuación: " + score, 20, screenHeight - 60);
            font.draw(batch, "Tiempo: " + String.format("%.1f", gameTime) + "s", 20, screenHeight - 90);
            font.draw(batch, "Checkpoints: " + currentCheckpoint + "/" + checkpoints.size(), 20, screenHeight - 120);
            font.draw(batch, "Acelerómetro X: " + String.format("%.2f", accelX), 20, 100);
            font.draw(batch, "Acelerómetro Y: " + String.format("%.2f", accelY), 20, 70);
            font.draw(batch, "Velocidad X: " + String.format("%.2f", velocityX), 20, 40);
            font.draw(batch, "Velocidad Y: " + String.format("%.2f", velocityY), 20, 10);
        }

        batch.end();
    }

    private void resetGame() {
        currentLevel = 1;
        gameStarted = true;
        gameOver = false;
        levelCompleted = false;
        score = 0;
        gameTime = 0;
        velocityX = 0;
        velocityY = 0;
        initializeLevel();
    }

    private void nextLevel() {
        currentLevel++;
        gameStarted = true;
        levelCompleted = false;
        gameTime = 0;
        velocityX = 0;
        velocityY = 0;
        initializeLevel();
    }

    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        font.dispose();
    }
}
