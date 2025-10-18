package com.pi.game;


import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.pi.game.model.*;
import com.pi.game.screens.GameScreen;

/**
 * Main game class - manages screens and global resources
 */
public class CompositeGame extends Game {
    public SpriteBatch batch;
    public ShapeRenderer shapeRenderer;

    // Game world (Composite pattern)
    private GameArea world;

    @Override
    public void create() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();

        // Build the game world using Composite pattern
        buildWorld();

        // Start with the main game screen
        setScreen(new GameScreen(this, world));
    }

    /**
     * Builds the game world hierarchy using Composite pattern
     */
    private void buildWorld() {
        // Create world
        world = new GameArea("Monde d'Aventure");

        // Create castle
        GameArea castle = new GameArea("Château noir");

        // Create hall
        GameArea hall = new GameArea("Grande salle");
        hall.add(new Item("Épée", "Épée rouillée"));
        hall.add(new NPC("Vieux sage", "Cherche la pierre de lune..."));

        // Create dungeon
        GameArea dungeon = new GameArea("Donjon sombre");
        dungeon.add(new Enemy("Gobelin", 30));
        dungeon.add(new Item("Potion", "Soigne 20 PV"));
        dungeon.add(new Enemy("Dragon", 100));

        // Create forest
        GameArea forest = new GameArea("Forêt mystique");
        forest.add(new Item("Arc", "Arc en bois elfique"));
        forest.add(new Enemy("Loup", 20));
        forest.add(new NPC("Elfe", "Les arbres murmurent des secrets..."));

        // Build hierarchy
        castle.add(hall);
        castle.add(dungeon);
        world.add(castle);
        world.add(forest);
    }

    public GameArea getWorld() {
        return world;
    }

    @Override
    public void dispose() {
        batch.dispose();
        shapeRenderer.dispose();
        if (screen != null) {
            screen.dispose();
        }
    }
}