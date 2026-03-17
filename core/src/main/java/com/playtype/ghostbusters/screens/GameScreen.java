package com.playtype.ghostbusters.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.playtype.ghostbusters.*;
import com.playtype.ghostbusters.entities.Ghost;
import com.playtype.ghostbusters.modes.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GameScreen extends ScreenAdapter {
    private final GhostbustersGame game;
    private final ShapeRenderer shapeRenderer;
    private final SpriteBatch batch;
    private final BitmapFont font;
    private final List<Ghost> ghosts;
    private com.badlogic.gdx.graphics.Texture bgTex;
    private com.badlogic.gdx.graphics.Texture playerTex;
    private List<com.badlogic.gdx.graphics.Texture> ghostTexs;
    private float spawnTimer;

    private float streamTimer = 0;
    private float streamX, streamY;

    private Sound zapSound;
    private Sound popSound;
    private Music bgMusic;
    
    private final GameMode gameMode;

    public GameScreen(GhostbustersGame game, GameType gameType) {
        this.game = game;
        shapeRenderer = new ShapeRenderer();
        batch = new SpriteBatch();
        font = new BitmapFont();
        font.getData().setScale(1.5f);
        font.setColor(Color.WHITE);
        ghosts = new ArrayList<>();

        // Modes need the ghost list, so we initialize ghosts first
        gameMode = switch (gameType) {
            case FREE_GAME      -> new FreeMode(ghosts);
            case AIM_MODE       -> new AimMode(ghosts);
            case ADVENTURE_MODE -> new AdventureMode(ghosts);
        };

        try {
            bgTex = new com.badlogic.gdx.graphics.Texture("bg.png");
            playerTex = new com.badlogic.gdx.graphics.Texture("player.png");
            
            ghostTexs = new ArrayList<>();
            String[] ghostFiles = getGhostFiles();
            for (String file : ghostFiles) {
                ghostTexs.add(new com.badlogic.gdx.graphics.Texture("ghosts/" + file));
            }

            zapSound = Gdx.audio.newSound(Gdx.files.internal("sounds/zap.wav"));
            popSound = Gdx.audio.newSound(Gdx.files.internal("sounds/pop.wav"));
            
            bgMusic = Gdx.audio.newMusic(Gdx.files.internal("sounds/moonlit_menu.ogg"));
            bgMusic.setLooping(true);
            bgMusic.setVolume(0.5f);
        } catch (Exception e) {
            Gdx.app.error("Assets", "Missing assets: " + e.getMessage());
        }
    }

    @Override
    public void show() {
       gameMode.setInputProcessor();
       Gdx.input.setCatchKey(Input.Keys.ESCAPE, true);
       if (bgMusic != null) bgMusic.play();
    }

    @Override
    public void hide() {
        if (bgMusic != null) bgMusic.pause();
    }

    @Override
    public void render(float delta) {
        update(delta);

        Gdx.gl.glClearColor(0.05f, 0.05f, 0.15f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();
        if (bgTex != null) batch.draw(bgTex, 0, 0, 1280, 720);

        gameMode.updatePlayer(batch, playerTex);

        for (Ghost ghost : ghosts) {
            Texture tex = (ghostTexs != null && !ghostTexs.isEmpty()) 
                ? ghostTexs.get(ghost.textureIndex % ghostTexs.size()) 
                : null;
            
            if (tex != null) {
                batch.draw(tex, ghost.x, ghost.y, ghost.width, ghost.height);
            }
            font.draw(batch, String.valueOf(ghost.letter), ghost.x + ghost.width/2 - 10, ghost.y + ghost.height/2 + 10);
            font.draw(batch, "HP: " + ghost.health, ghost.x + 5, ghost.y - 10);
        }
        batch.end();

        if (streamTimer > 0) {
            Gdx.gl.glEnable(GL20.GL_BLEND);
            Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
            shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
            shapeRenderer.setColor(new Color(1f, 0.5f, 0f, 0.6f)); // Orange, slightly transparent

            var position = gameMode.updatePlayerPosition();

            float startX = position.x();
            float startY = position.y();
            shapeRenderer.rectLine(startX, startY, streamX, streamY, 12f);
            shapeRenderer.setColor(Color.YELLOW);
            shapeRenderer.rectLine(startX, startY, streamX, streamY, 4f);
            shapeRenderer.end();
            Gdx.gl.glDisable(GL20.GL_BLEND);
            streamTimer -= delta;
        }

        gameMode.renderExtraStuff(shapeRenderer);

    }


    private void update(float delta) {
        if (Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT) && Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)) {
            game.setScreen(game.getMenuScreen());
            return;
        }

        updateGhosts(delta);

        FireResult fireResult = gameMode.handleUpdate(delta);
        if (fireResult != null) {
            streamX = fireResult.targetX();
            streamY = fireResult.targetY();
            streamTimer = fireResult.duration();
            if (zapSound != null) zapSound.play(0.7f);
        }
    }

    private void updateGhosts(float delta) {
        spawnTimer += delta;
        float spawnInterval = 2.0f;
        if (spawnTimer >= spawnInterval) {
            spawnGhost();
            spawnTimer = 0;
        }

        Iterator<Ghost> it = ghosts.iterator();
        while (it.hasNext()) {
            Ghost ghost = it.next();
            ghost.update(delta);
            if (ghost.isDead || ghost.x < -100) {
                if (ghost.isDead && popSound != null) popSound.play(0.8f);
                it.remove();
            }
        }
    }
    
    private void spawnGhost() {
        float x = 1280 + 50; // Spawn just off-screen to the right
        float y = MathUtils.random(70, 400); // Random height near floor/midair
        char randomChar = (char) ('A' + MathUtils.random(0, 25));
        int health = MathUtils.random(2, 4);
        float speed = MathUtils.random(50, 120); // Move left faster
        
        int texIndex = 0;
        if (ghostTexs != null && !ghostTexs.isEmpty()) {
            texIndex = MathUtils.random(0, ghostTexs.size() - 1);
        }
        
        ghosts.add(new Ghost(x, y, randomChar, health, speed, texIndex));
    }



    private String[] getGhostFiles() {
        List<String> pngFiles = new ArrayList<>();
        
        // Try direct java.io.File access first (works best for Desktop testing when internal list() fails)
        java.io.File[] dirsToTry = {
            new java.io.File("assets/ghosts"),
            new java.io.File("../assets/ghosts"),
            new java.io.File("ghosts")
        };
        
        for (java.io.File d : dirsToTry) {
            if (d.exists() && d.isDirectory()) {
                java.io.File[] files = d.listFiles();
                if (files != null) {
                    for (java.io.File f : files) {
                        if (f.getName().endsWith(".png")) {
                            pngFiles.add(f.getName());
                        }
                    }
                    if (!pngFiles.isEmpty()) return pngFiles.toArray(new String[0]);
                }
            }
        }

        // Try LibGDX internal as fallback
        FileHandle dir = Gdx.files.internal("ghosts");
        if (dir.exists() && dir.isDirectory()) {
            FileHandle[] files = dir.list();
            for (FileHandle f : files) {
                if (f.name().endsWith(".png")) {
                    pngFiles.add(f.name());
                }
            }
            if (!pngFiles.isEmpty()) return pngFiles.toArray(new String[0]);
        }

        // Hardcoded safety fallback
        return new String[]{"ghost.png", "ghost-1.png", "ghost-2.png", "ghost-3.png", "ghost-4.png"};
    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
        batch.dispose();
        font.dispose();
        if (bgTex != null) bgTex.dispose();
        if (playerTex != null) playerTex.dispose();
        if (ghostTexs != null) {
            for (Texture tex : ghostTexs) tex.dispose();
        }
        if (zapSound != null) zapSound.dispose();
        if (popSound != null) popSound.dispose();
        if (bgMusic != null) bgMusic.dispose();
    }
}
