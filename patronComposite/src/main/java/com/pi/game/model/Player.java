package com.pi.game.model;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Player character with retro pixel-art style rendering
 */
public class Player {
    private String name;
    private int health;
    private int maxHealth;
    private float x, y;
    private float width = 24;
    private float height = 32;

    // Animation
    private float animTimer = 0;
    private boolean isMoving = false;

    public Player(String name, int maxHealth, int health, float x, float y) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.health = health;
        this.x = x;
        this.y = y;
    }

    public void move(float dx, float dy) {
        x += dx;
        y += dy;
        isMoving = (dx != 0 || dy != 0);

        // Keep player in bounds
        if (x < 50) x = 50;
        if (x > 750) x = 750;
        if (y < 50) y = 50;
        if (y > 550) y = 550;
    }

    public void update(float delta) {
        if (isMoving) {
            animTimer += delta * 8;
        } else {
            animTimer = 0;
        }
    }

    public void render(SpriteBatch batch, BitmapFont font) {
        batch.end();

        ShapeRenderer shapeRenderer = new ShapeRenderer();
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // Shadow
        shapeRenderer.setColor(0, 0, 0, 0.3f);
        shapeRenderer.ellipse(x - 12, y - 20, 24, 8);

        // Legs (with simple walk animation)
        float legOffset = (float) Math.sin(animTimer) * 3;
        shapeRenderer.setColor(0.2f, 0.2f, 0.8f, 1);
        shapeRenderer.rect(x - 8, y - 16 + legOffset, 6, 16); // Left leg
        shapeRenderer.rect(x + 2, y - 16 - legOffset, 6, 16); // Right leg

        // Body
        shapeRenderer.setColor(0.3f, 0.6f, 0.9f, 1);
        shapeRenderer.rect(x - 10, y, 20, 24);

        // Arms
        shapeRenderer.setColor(0.9f, 0.7f, 0.6f, 1);
        shapeRenderer.rect(x - 14, y + 5, 4, 12); // Left arm
        shapeRenderer.rect(x + 10, y + 5, 4, 12); // Right arm

        // Head
        shapeRenderer.setColor(0.95f, 0.8f, 0.7f, 1);
        shapeRenderer.circle(x, y + 30, 10);

        // Eyes
        shapeRenderer.setColor(0, 0, 0, 1);
        shapeRenderer.circle(x - 3, y + 32, 2);
        shapeRenderer.circle(x + 3, y + 32, 2);

        // Hair
        shapeRenderer.setColor(0.3f, 0.2f, 0.1f, 1);
        shapeRenderer.rect(x - 10, y + 35, 20, 5);

        shapeRenderer.end();

        batch.begin();

        // Draw name above player
        font.setColor(Color.WHITE);
        font.getData().setScale(0.8f);
        float nameWidth = font.getRegion().getRegionWidth() * 0.8f;
        font.draw(batch, name, x - 20, y + 55);
        font.getData().setScale(1.5f);
    }

    // Getters and setters
    public String getName() { return name; }
    public int getHealth() { return health; }
    public int getMaxHealth() { return maxHealth; }
    public float getX() { return x; }
    public float getY() { return y; }

    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }

    public void heal(int amount) {
        health += amount;
        if (health > maxHealth) health = maxHealth;
    }
}
