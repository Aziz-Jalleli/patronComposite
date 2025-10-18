package com.pi.game;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.pi.game.model.*;

public class Main {
    public static void main(String[] args) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();

        config.setTitle("Composite Adventure - Retro RPG");
        config.setWindowedMode(1280, 720);
        config.setResizable(false);
        config.setForegroundFPS(60);

        config.useVsync(true);

        new Lwjgl3Application(new CompositeGame(), config);
    }
}