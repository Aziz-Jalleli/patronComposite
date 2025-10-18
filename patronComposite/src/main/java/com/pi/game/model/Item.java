package com.pi.game.model;

public class Item implements GameComponent {
    private String name;
    private String description;

    public Item(String name, String description) {
        this.name = name;
        this.description = description;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void display(int indent) {
        String indentation = "  ".repeat(indent);
        System.out.println(indentation + "- [Item] " + name + " : " + description);
    }

    @Override
    public void add(GameComponent c) {
        throw new UnsupportedOperationException("Un objet ne peut pas contenir d'enfants");
    }

    @Override
    public void remove(GameComponent c) {
        throw new UnsupportedOperationException("Un objet n'a pas d'enfants à supprimer");
    }

    @Override
    public int count() {
        return 1; // Un objet compte pour 1
    }

    @Override
    public GameComponent find(String name) {
        return this.name.equals(name) ? this : null;
    }
}