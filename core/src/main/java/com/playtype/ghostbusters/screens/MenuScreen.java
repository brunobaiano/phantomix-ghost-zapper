package com.playtype.ghostbusters.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.playtype.ghostbusters.modes.GameType;
import com.playtype.ghostbusters.GhostbustersGame;

public class MenuScreen extends ScreenAdapter {
    private final GhostbustersGame game;
    private final SpriteBatch batch;
    private final BitmapFont font;
    private Music menuMusic;
    
    private final GameType[] modes = GameType.values();
    private int selectedModeIndex = 0;
    
    public MenuScreen(GhostbustersGame game) {
        this.game = game;
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(2f);
        font.setColor(Color.WHITE);
        try {
            menuMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/moonlit_menu.ogg"));
            menuMusic.setLooping(true);
            menuMusic.setVolume(0.5f);
        } catch (Exception e) {
            Gdx.app.error("Assets", "Missing menu music: " + e.getMessage());
        }
    }

    @Override
    public void show() {
        if (menuMusic != null) menuMusic.play();
    }

    @Override
    public void hide() {
        if (menuMusic != null) menuMusic.pause();
    }

    @Override
    public void render(float delta) {
        Gdx.gl.glClearColor(0.2f, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        
        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            selectedModeIndex--;
            if (selectedModeIndex < 0) selectedModeIndex = modes.length - 1;
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)) {
            selectedModeIndex++;
            if (selectedModeIndex >= modes.length) selectedModeIndex = 0;
        }

        batch.begin();
        font.setColor(Color.WHITE);
        font.draw(batch, "PHANTOMIX: GHOST ZAPPER", 350, 600);
        
        for (int i = 0; i < modes.length; i++) {
            if (i == selectedModeIndex) {
                font.setColor(Color.YELLOW);
                font.draw(batch, "> " + modes[i].getDisplayName(), 400, 500 - (i * 60));
            } else {
                font.setColor(Color.WHITE);
                font.draw(batch, "  " + modes[i].getDisplayName(), 400, 500 - (i * 60));
            }
        }

        font.setColor(Color.WHITE);
        font.draw(batch, "Press ENTER to Start selected Mode", 400, 200);
        font.draw(batch, "Press ESC to Quit", 400, 150);
        batch.end();

        if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
             game.startGame(modes[selectedModeIndex]);
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
             Gdx.app.exit();
        }
    }

    @Override
    public void dispose() {
        batch.dispose();
        font.dispose();
        if (menuMusic != null) menuMusic.dispose();
    }
}
