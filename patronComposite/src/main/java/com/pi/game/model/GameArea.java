package com.pi.game.model;

import com.pi.game.model.GameComponent;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe Composite représentant une zone/salle du jeu
 * Peut contenir d'autres zones ou des éléments (objets, ennemis, PNJ)
 */
public class GameArea implements GameComponent {
    private String name;
    private List<GameComponent> children;
    private GameArea parent; // Reference to parent for navigation

    /**
     * Constructeur
     * @param name nom de la zone
     */
    public GameArea(String name) {
        this.name = name;
        this.children = new ArrayList<>();
        this.parent = null;
    }

    @Override
    public String getName() {
        return name;
    }

    public List<GameComponent> getChildren() {
        return children;
    }

    public GameArea getParent() {
        return parent;
    }

    public void setParent(GameArea parent) {
        this.parent = parent;
    }

    @Override
    public void display(int indent) {
        // Affiche la zone avec indentation
        String indentation = "  ".repeat(indent);
        System.out.println(indentation + "[Area] " + name);

        // Affiche récursivement tous les enfants
        for (GameComponent child : children) {
            child.display(indent + 1);
        }
    }

    @Override
    public void add(GameComponent c) {
        children.add(c);
        // Set parent reference if it's a GameArea
        if (c instanceof GameArea) {
            ((GameArea) c).setParent(this);
        }
    }

    @Override
    public void remove(GameComponent c) {
        children.remove(c);
        // Remove parent reference if it's a GameArea
        if (c instanceof GameArea) {
            ((GameArea) c).setParent(null);
        }
    }

    @Override
    public int count() {
        // Compte ce composant + tous ses enfants récursivement
        int total = 1; // Compte la zone elle-même
        for (GameComponent child : children) {
            total += child.count();
        }
        return total;
    }

    @Override
    public GameComponent find(String name) {
        // Vérifie si c'est cette zone
        if (this.name.equals(name)) {
            return this;
        }

        // Recherche récursivement dans les enfants
        for (GameComponent child : children) {
            GameComponent found = child.find(name);
            if (found != null) {
                return found;
            }
        }

        return null; // Non trouvé
    }
}