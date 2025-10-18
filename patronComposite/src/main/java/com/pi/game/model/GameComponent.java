package com.pi.game.model;

public interface GameComponent {

    void display(int indent);

    void add(GameComponent c);
    void remove(GameComponent c);

    int count();

    GameComponent find(String name);

    String getName();
}
