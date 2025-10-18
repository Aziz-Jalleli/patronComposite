package com.pi.game.screens;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.pi.game.CompositeGame;
import com.pi.game.model.*;
import com.pi.game.ui.RetroUI;

public class GameScreen implements Screen {
    private CompositeGame game;
    private OrthographicCamera camera;
    private BitmapFont font;
    private RetroUI ui;

    private GameArea currentArea;
    private GameArea world;

    private Player player;

    private String messageLog = "Bienvenue dans l'aventure!";
    private float messageTimer = 0;

    public GameScreen(CompositeGame game, GameArea world) {
        this.game = game;
        this.world = world;

        this.currentArea = (GameArea) world.getChildren().get(0);

        camera = new OrthographicCamera();
        camera.setToOrtho(false, 1280, 720);

        font = new BitmapFont();
        font.getData().setScale(1.5f);
        font.setColor(Color.WHITE);

        ui = new RetroUI(game.batch, game.shapeRenderer, font);

        player = new Player("Aventurier", 100, 50, 300, 300);

        logMessage("Tu es dans: " + currentArea.getName());
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        // Clear screen with dark retro color
        Gdx.gl.glClearColor(0.1f, 0.1f, 0.15f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Update
        handleInput();
        player.update(delta);
        updateMessageTimer(delta);

        // Render
        camera.update();
        game.batch.setProjectionMatrix(camera.combined);
        game.shapeRenderer.setProjectionMatrix(camera.combined);

        // Draw game world
        drawGameWorld();

        // Draw UI
        ui.render(player, currentArea, messageLog);
    }

    private void handleInput() {
        float speed = 200f;
        float delta = Gdx.graphics.getDeltaTime();

        // Movement
        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP)) {
            player.move(0, speed * delta);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN)) {
            player.move(0, -speed * delta);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            player.move(-speed * delta, 0);
        }
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            player.move(speed * delta, 0);
        }

        // Interaction
        if (Gdx.input.isKeyJustPressed(Input.Keys.E)) {
            interactWithNearestObject();
        }

        // Area navigation
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_1)) {
            changeArea(0);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_2)) {
            changeArea(1);
        }
        if (Gdx.input.isKeyJustPressed(Input.Keys.NUM_3)) {
            changeArea(2);
        }

        // Info
        if (Gdx.input.isKeyJustPressed(Input.Keys.I)) {
            showAreaInfo();
        }
    }

    private void drawGameWorld() {
        game.shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // Draw floor tiles (retro grid pattern)
        for (int x = 0; x < 800; x += 64) {
            for (int y = 0; y < 600; y += 64) {
                if ((x + y) % 128 == 0) {
                    game.shapeRenderer.setColor(0.15f, 0.15f, 0.2f, 1);
                } else {
                    game.shapeRenderer.setColor(0.12f, 0.12f, 0.17f, 1);
                }
                game.shapeRenderer.rect(x, y, 64, 64);
            }
        }

        game.shapeRenderer.end();

        // Draw game components
        game.batch.begin();
        drawComponents(currentArea);
        player.render(game.batch, font);
        game.batch.end();
    }

    private void drawComponents(GameArea area) {
        float startX = 100;
        float startY = 500;
        float spacing = 100;
        int index = 0;

        for (GameComponent component : area.getChildren()) {
            if (component instanceof Item) {
                drawItem((Item) component, startX + (index % 7) * spacing,
                        startY - (index / 7) * spacing);
                index++;
            } else if (component instanceof Enemy) {
                drawEnemy((Enemy) component, startX + (index % 7) * spacing,
                        startY - (index / 7) * spacing);
                index++;
            } else if (component instanceof NPC) {
                drawNPC((NPC) component, startX + (index % 7) * spacing,
                        startY - (index / 7) * spacing);
                index++;
            }
        }
    }

    private void drawItem(Item item, float x, float y) {
        game.shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        game.shapeRenderer.setColor(1, 0.8f, 0, 1); // Gold color
        game.shapeRenderer.circle(x, y, 15);
        game.shapeRenderer.setColor(0.8f, 0.6f, 0, 1);
        game.shapeRenderer.circle(x, y, 10);
        game.shapeRenderer.end();

        font.setColor(Color.YELLOW);
        font.draw(game.batch, item.getName().substring(0, 1), x - 5, y + 5);
    }

    private void drawEnemy(Enemy enemy, float x, float y) {
        game.shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        // Body
        game.shapeRenderer.setColor(0.8f, 0.2f, 0.2f, 1);
        game.shapeRenderer.circle(x, y, 20);
        // Head
        game.shapeRenderer.setColor(0.9f, 0.3f, 0.3f, 1);
        game.shapeRenderer.circle(x, y + 15, 12);
        game.shapeRenderer.end();

        font.setColor(Color.RED);
        font.draw(game.batch, "E", x - 5, y + 5);
    }

    private void drawNPC(NPC npc, float x, float y) {
        game.shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        // Body
        game.shapeRenderer.setColor(0.3f, 0.5f, 0.9f, 1);
        game.shapeRenderer.rect(x - 10, y - 20, 20, 30);
        // Head
        game.shapeRenderer.setColor(0.9f, 0.7f, 0.6f, 1);
        game.shapeRenderer.circle(x, y + 15, 12);
        game.shapeRenderer.end();

        font.setColor(Color.CYAN);
        font.draw(game.batch, "?", x - 5, y + 5);
    }

    private void interactWithNearestObject() {
        // Simple interaction system
        for (GameComponent component : currentArea.getChildren()) {
            if (component instanceof Item) {
                logMessage("Tu as ramassé: " + component.getName());
                return;
            } else if (component instanceof NPC) {
                NPC npc = (NPC) component;
                logMessage(npc.getName() + ": " + npc.getDialogue());
                return;
            } else if (component instanceof Enemy) {
                Enemy enemy = (Enemy) component;
                logMessage("Combat avec " + enemy.getName() + " (HP: " +
                        enemy.getHealthPoints() + ")!");
                return;
            }
        }
        logMessage("Rien à interagir ici.");
    }

    private void changeArea(int index) {
        try {
            if (currentArea.getParent() != null) {
                GameArea parent = currentArea.getParent();
                if (index < parent.getChildren().size()) {
                    GameComponent newArea = parent.getChildren().get(index);
                    if (newArea instanceof GameArea) {
                        currentArea = (GameArea) newArea;
                        logMessage("Tu es maintenant dans: " + currentArea.getName());
                        player.setPosition(300, 300);
                    }
                }
            }
        } catch (Exception e) {
            logMessage("Impossible de changer de zone.");
        }
    }

    private void showAreaInfo() {
        int count = currentArea.count();
        logMessage(currentArea.getName() + " - Composants: " + count);
    }

    private void logMessage(String message) {
        this.messageLog = message;
        this.messageTimer = 5f; // Display for 5 seconds
    }

    private void updateMessageTimer(float delta) {
        if (messageTimer > 0) {
            messageTimer -= delta;
        }
    }

    @Override
    public void resize(int width, int height) {
        camera.setToOrtho(false, width, height);
    }

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        font.dispose();
    }
}