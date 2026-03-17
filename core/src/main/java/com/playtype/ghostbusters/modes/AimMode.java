package com.playtype.ghostbusters.modes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.playtype.ghostbusters.entities.Ghost;

import java.util.List;

public class AimMode implements GameMode {

    private final List<Ghost> ghosts;
    private float aimX = 640;
    private float aimY = 360;
    private static final float AIM_SPEED = 400f;

    public AimMode(List<Ghost> ghosts) {
        this.ghosts = ghosts;
    }

    @Override
    public void setInputProcessor() {
        Gdx.input.setInputProcessor(null);
    }

    @Override
    public FireResult handleUpdate(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT))  aimX -= AIM_SPEED * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) aimX += AIM_SPEED * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.UP))    aimY += AIM_SPEED * delta;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN))  aimY -= AIM_SPEED * delta;

        aimX = MathUtils.clamp(aimX, 0, 1280);
        aimY = MathUtils.clamp(aimY, 0, 720);

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE) || Gdx.input.isKeyJustPressed(Input.Keys.Z)) {
            for (Ghost g : ghosts) {
                if (aimX >= g.x && aimX <= g.x + g.width &&
                    aimY >= g.y && aimY <= g.y + g.height) {
                    g.takeDamage(1);
                    return new FireResult(g.x + g.width / 2, g.y + g.height / 2, 0.2f);
                }
            }
            // Missed — still show a short beam to the crosshair position
            return new FireResult(aimX, aimY, 0.1f);
        }

        return null; // no shot this frame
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
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(Color.RED);
        shapeRenderer.circle(aimX, aimY, 20);
        shapeRenderer.line(aimX - 30, aimY, aimX + 30, aimY);
        shapeRenderer.line(aimX, aimY - 30, aimX, aimY + 30);
        shapeRenderer.end();
    }
}
