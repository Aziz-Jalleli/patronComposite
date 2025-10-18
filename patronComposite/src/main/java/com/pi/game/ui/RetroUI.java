package com.pi.game.ui;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.pi.game.model.GameArea;
import com.pi.game.model.Player;

/**
 * Retro-style UI overlay with pixel-perfect borders and old-school aesthetics
 */
public class RetroUI {
    private SpriteBatch batch;
    private ShapeRenderer shapeRenderer;
    private BitmapFont font;

    // UI Colors (retro palette)
    private final Color BORDER_COLOR = new Color(0.2f, 0.8f, 0.9f, 1);
    private final Color BG_COLOR = new Color(0.05f, 0.05f, 0.1f, 0.85f);
    private final Color TEXT_COLOR = new Color(0.9f, 0.9f, 1f, 1);
    private final Color HEALTH_COLOR = new Color(0.8f, 0.2f, 0.2f, 1);
    private final Color HEALTH_BG = new Color(0.3f, 0.1f, 0.1f, 1);

    public RetroUI(SpriteBatch batch, ShapeRenderer shapeRenderer, BitmapFont font) {
        this.batch = batch;
        this.shapeRenderer = shapeRenderer;
        this.font = font;
    }

    public void render(Player player, GameArea currentArea, String messageLog) {
        // Draw UI panels
        drawTopPanel(player, currentArea);
        drawBottomPanel(messageLog);
        drawSidePanel();
        drawControls();
    }

    private void drawTopPanel(Player player, GameArea currentArea) {
        float panelX = 10;
        float panelY = Gdx.graphics.getHeight() - 120;
        float panelWidth = 500;
        float panelHeight = 110;

        // Draw panel background
        drawPanel(panelX, panelY, panelWidth, panelHeight);

        batch.begin();
        font.setColor(TEXT_COLOR);
        font.getData().setScale(1.2f);

        // Player name
        font.draw(batch, "▶ " + player.getName(), panelX + 15, panelY + panelHeight - 20);

        // Location
        font.getData().setScale(1f);
        font.setColor(BORDER_COLOR);
        font.draw(batch, "Zone: " + currentArea.getName(), panelX + 15, panelY + panelHeight - 40);

        // Health bar
        font.setColor(TEXT_COLOR);
        font.draw(batch, "HP:", panelX + 15, panelY + 50);

        batch.end();

        // Draw health bar
        drawHealthBar(panelX + 60, panelY + 35, 400, 20, player.getHealth(), player.getMaxHealth());

        batch.begin();
        font.setColor(Color.WHITE);
        font.draw(batch, player.getHealth() + "/" + player.getMaxHealth(),
                panelX + 230, panelY + 50);
        batch.end();
    }

    private void drawBottomPanel(String message) {
        float panelX = 10;
        float panelY = 10;
        float panelWidth = 1260;
        float panelHeight = 80;

        // Draw panel background
        drawPanel(panelX, panelY, panelWidth, panelHeight);

        batch.begin();
        font.setColor(Color.YELLOW);
        font.getData().setScale(1.1f);
        font.draw(batch, "▸ " + message, panelX + 20, panelY + 50);
        font.getData().setScale(1.5f);
        batch.end();
    }

    private void drawSidePanel() {
        float panelX = Gdx.graphics.getWidth() - 260;
        float panelY = Gdx.graphics.getHeight() - 600;
        float panelWidth = 250;
        float panelHeight = 480;

        // Draw panel background
        drawPanel(panelX, panelY, panelWidth, panelHeight);

        batch.begin();
        font.setColor(BORDER_COLOR);
        font.getData().setScale(1.3f);
        font.draw(batch, "═ INVENTAIRE ═", panelX + 30, panelY + panelHeight - 20);

        font.setColor(TEXT_COLOR);
        font.getData().setScale(0.9f);

        // Inventory items (placeholder)
        String[] items = {"Épée", "Potion x2", "Clé rouillée", "Parchemin"};
        for (int i = 0; i < items.length; i++) {
            font.draw(batch, "▪ " + items[i], panelX + 20, panelY + panelHeight - 60 - (i * 30));
        }

        font.getData().setScale(1.5f);
        batch.end();
    }

    private void drawControls() {
        float panelX = Gdx.graphics.getWidth() - 260;
        float panelY = 100;
        float panelWidth = 250;
        float panelHeight = 200;

        // Draw panel background
        drawPanel(panelX, panelY, panelWidth, panelHeight);

        batch.begin();
        font.setColor(BORDER_COLOR);
        font.getData().setScale(1.2f);
        font.draw(batch, "═ CONTRÔLES ═", panelX + 35, panelY + panelHeight - 20);

        font.setColor(TEXT_COLOR);
        font.getData().setScale(0.8f);

        String[] controls = {
                "WASD/Flèches - Mouvement",
                "E - Interagir",
                "I - Info Zone",
                "1,2,3 - Changer Zone"
        };

        for (int i = 0; i < controls.length; i++) {
            font.draw(batch, controls[i], panelX + 15, panelY + panelHeight - 60 - (i * 30));
        }

        font.getData().setScale(1.5f);
        batch.end();
    }

    /**
     * Draw a retro-style panel with borders
     */
    private void drawPanel(float x, float y, float width, float height) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // Background
        shapeRenderer.setColor(BG_COLOR);
        shapeRenderer.rect(x, y, width, height);

        // Outer border (bright)
        shapeRenderer.setColor(BORDER_COLOR);
        shapeRenderer.rect(x, y, width, 3); // Bottom
        shapeRenderer.rect(x, y + height - 3, width, 3); // Top
        shapeRenderer.rect(x, y, 3, height); // Left
        shapeRenderer.rect(x + width - 3, y, 3, height); // Right

        // Inner border (darker)
        Color darkBorder = new Color(BORDER_COLOR.r * 0.5f, BORDER_COLOR.g * 0.5f, BORDER_COLOR.b * 0.5f, 1);
        shapeRenderer.setColor(darkBorder);
        shapeRenderer.rect(x + 3, y + 3, width - 6, 2); // Bottom
        shapeRenderer.rect(x + 3, y + height - 5, width - 6, 2); // Top
        shapeRenderer.rect(x + 3, y + 3, 2, height - 6); // Left
        shapeRenderer.rect(x + width - 5, y + 3, 2, height - 6); // Right

        // Corner decorations (pixel-perfect)
        shapeRenderer.setColor(BORDER_COLOR);
        drawCornerDecoration(x + 8, y + 8);
        drawCornerDecoration(x + width - 13, y + 8);
        drawCornerDecoration(x + 8, y + height - 13);
        drawCornerDecoration(x + width - 13, y + height - 13);

        shapeRenderer.end();
    }

    /**
     * Draw corner decoration (retro style)
     */
    private void drawCornerDecoration(float x, float y) {
        // Small cross pattern
        shapeRenderer.rect(x, y + 2, 5, 1);
        shapeRenderer.rect(x + 2, y, 1, 5);
    }

    /**
     * Draw health bar with retro style
     */
    private void drawHealthBar(float x, float y, float width, float height, int current, int max) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        // Background
        shapeRenderer.setColor(HEALTH_BG);
        shapeRenderer.rect(x, y, width, height);

        // Health fill
        float healthPercent = (float) current / max;
        shapeRenderer.setColor(HEALTH_COLOR);
        shapeRenderer.rect(x + 2, y + 2, (width - 4) * healthPercent, height - 4);

        // Segmented effect (retro style)
        shapeRenderer.setColor(0, 0, 0, 0.3f);
        for (int i = 1; i < 10; i++) {
            float segmentX = x + (width / 10) * i;
            shapeRenderer.rect(segmentX, y, 2, height);
        }

        // Border
        shapeRenderer.setColor(BORDER_COLOR);
        shapeRenderer.rect(x, y, width, 2); // Bottom
        shapeRenderer.rect(x, y + height - 2, width, 2); // Top
        shapeRenderer.rect(x, y, 2, height); // Left
        shapeRenderer.rect(x + width - 2, y, 2, height); // Right

        shapeRenderer.end();
    }
}