package com.pi.game.model;

public class Enemy implements GameComponent {
    private String name;
    private int healthPoints;

    public Enemy(String name, int healthPoints) {
        this.name = name;
        this.healthPoints = healthPoints;
    }

    @Override
    public String getName() {
        return name;
    }

    public int getHealthPoints() {
        return healthPoints;
    }

    @Override
    public void display(int indent) {
        String indentation = "  ".repeat(indent);
        System.out.println(indentation + "- [Enemy] " + name + " (HP: " + healthPoints + ")");
    }

    @Override
    public void add(GameComponent c) {
        throw new UnsupportedOperationException("Un ennemi ne peut pas contenir d'enfants");
    }

    @Override
    public void remove(GameComponent c) {
        throw new UnsupportedOperationException("Un ennemi n'a pas d'enfants à supprimer");
    }

    @Override
    public int count() {
        return 1; // Un ennemi compte pour 1
    }

    @Override
    public GameComponent find(String name) {
        return this.name.equals(name) ? this : null;
    }
}