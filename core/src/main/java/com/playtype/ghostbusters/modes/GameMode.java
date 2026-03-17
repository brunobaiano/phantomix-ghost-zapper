package com.playtype.ghostbusters.modes;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public interface GameMode {
    void setInputProcessor();

    // Returns a FireResult if a shot was fired this frame, null otherwise
    FireResult handleUpdate(float delta);

    void updatePlayer(SpriteBatch batch, Texture playerTex);

    Position updatePlayerPosition();

    void renderExtraStuff(ShapeRenderer shapeRenderer);
}
