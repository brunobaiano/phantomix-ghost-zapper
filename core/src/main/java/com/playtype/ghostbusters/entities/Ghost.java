package com.playtype.ghostbusters.entities;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Ghost {
    public float x, y;
    public float width = 100, height = 100;
    public int health;
    public char letter;
    public float speed;
    public boolean isDead;
    public int textureIndex;

    public Ghost(float x, float y, char letter, int health, float speed, int textureIndex) {
        this.x = x;
        this.y = y;
        this.letter = letter;
        this.health = health;
        this.speed = speed;
        this.textureIndex = textureIndex;
        this.isDead = false;
    }

    public void update(float delta) {
        x -= speed * delta; // Move leftwards
    }

    public void takeDamage(int amount) {
        health -= amount;
        if (health <= 0) {
            isDead = true;
        }
    }

    public void draw(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(new Color(0.5f, 1f, 0.5f, 0.7f)); // Ghostly green
        shapeRenderer.ellipse(x, y, width, height); // Simple ghost shape placeholder
    }
}
