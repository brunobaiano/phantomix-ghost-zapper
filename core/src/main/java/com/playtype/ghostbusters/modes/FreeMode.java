package com.playtype.ghostbusters.modes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.playtype.ghostbusters.entities.Ghost;

import java.util.List;

public class FreeMode implements GameMode {

    private final List<Ghost> ghosts;
    private FireResult lastFireResult = null;

    public FreeMode(List<Ghost> ghosts) {
        this.ghosts = ghosts;
    }

    @Override
    public void setInputProcessor() {
        Gdx.input.setInputProcessor(new TypingInputHandler());
    }

    @Override
    public FireResult handleUpdate(float delta) {
        // TypingInputHandler sets lastFireResult asynchronously via keyTyped.
        // We consume it here each frame.
        FireResult result = lastFireResult;
        lastFireResult = null;
        return result;
    }

    @Override
    public void updatePlayer(SpriteBatch batch, Texture playerTex) {
        if (playerTex != null) batch.draw(playerTex, 50, 70, 200, 200);
    }

    @Override
    public Position updatePlayerPosition() {
        return new Position(220, 180);
    }

    @Override
    public void renderExtraStuff(ShapeRenderer shapeRenderer) {
        // no extra stuff to render in Free Mode
    }

    private class TypingInputHandler extends InputAdapter {
        @Override
        public boolean keyTyped(char character) {
            char upperChar = Character.toUpperCase(character);
            if (upperChar >= 'A' && upperChar <= 'Z') {
                processTyping(upperChar);
                return true;
            }
            return false;
        }
    }

    private void processTyping(char typedChar) {
        if (ghosts.isEmpty()) return;

        Ghost target = ghosts.getFirst();
        for (Ghost g : ghosts) {
            if (g.x < target.x) {
                target = g;
            }
        }

        if (target.letter == typedChar) {
            target.takeDamage(2);
            lastFireResult = new FireResult(target.x + target.width / 2, target.y + target.height / 2, 0.2f);
        } else {
            target.takeDamage(1);
            lastFireResult = new FireResult(target.x + target.width / 2, target.y + target.height / 2, 0.1f);
        }
    }
}
