package com.playtype.ghostbusters.modes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.playtype.ghostbusters.entities.Ghost;

import java.util.List;

public class AdventureMode implements GameMode {

    private final List<Ghost> ghosts;
    private float advPlayerX = 50;
    private float advPlayerY = 70;
    private static final float PLAYER_SPEED = 300f;

    public AdventureMode(List<Ghost> ghosts) {
        this.ghosts = ghosts;
    }

    @Override
    public void setInputProcessor() {
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public FireResult handleUpdate(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.A) || Gdx.input.isKeyPressed(Input.Keys.LEFT))  advPlayerX -= PLAYER_SPEED * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.D) || Gdx.input.isKeyPressed(Input.Keys.RIGHT)) advPlayerX += PLAYER_SPEED * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.W) || Gdx.input.isKeyPressed(Input.Keys.UP))    advPlayerY += PLAYER_SPEED * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.S) || Gdx.input.isKeyPressed(Input.Keys.DOWN))  advPlayerY -= PLAYER_SPEED * delta;

        advPlayerX = MathUtils.clamp(advPlayerX, 0, 1280 - 200);
        advPlayerY = MathUtils.clamp(advPlayerY, 0, 720 - 200);

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) || Gdx.input.isKeyJustPressed(Input.Keys.Z)) {
            for (Ghost g : ghosts) {
                if (g.y + g.height > advPlayerY && g.y < advPlayerY + 200 && g.x > advPlayerX) {
                    g.takeDamage(1);
                    return new FireResult(g.x + g.width / 2, g.y + g.height / 2, 0.2f);
                }
            }
            // Missed — fire off screen to the right
            return new FireResult(advPlayerX + 800, advPlayerY + 110, 0.1f);
        }

        return null; // no shot this frame
    }

    @Override
    public void updatePlayer(SpriteBatch batch, Texture playerTex) {
        if (playerTex != null) batch.draw(playerTex, advPlayerX, advPlayerY, 200, 200);
    }

    @Override
    public Position updatePlayerPosition() {
        return new Position(advPlayerX + 170, advPlayerY + 110);
    }

    @Override
    public void renderExtraStuff(ShapeRenderer shapeRenderer) {
        // no extra rendering needed for Adventure mode yet
    }
}
