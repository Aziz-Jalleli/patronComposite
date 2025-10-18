package com.pi.game.model;

public class NPC implements GameComponent {
    private String name;
    private String dialogue;

    public NPC(String name, String dialogue) {
        this.name = name;
        this.dialogue = dialogue;
    }

    @Override
    public String getName() {
        return name;
    }

    public String getDialogue() {
        return dialogue;
    }

    @Override
    public void display(int indent) {
        String indentation = "  ".repeat(indent);
        System.out.println(indentation + "- [NPC] " + name + " dit : \"" + dialogue + "\"");
    }

    @Override
    public void add(GameComponent c) {
        throw new UnsupportedOperationException("Un PNJ ne peut pas contenir d'enfants");
    }

    @Override
    public void remove(GameComponent c) {
        throw new UnsupportedOperationException("Un PNJ n'a pas d'enfants à supprimer");
    }

    @Override
    public int count() {
        return 1; // Un PNJ compte pour 1
    }

    @Override
    public GameComponent find(String name) {
        return this.name.equals(name) ? this : null;
    }
}
