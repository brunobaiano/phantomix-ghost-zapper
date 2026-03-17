package com.playtype.ghostbusters;

import com.badlogic.gdx.Game;
import com.playtype.ghostbusters.modes.GameType;
import com.playtype.ghostbusters.screens.GameScreen;
import com.playtype.ghostbusters.screens.MenuScreen;

public class GhostbustersGame extends Game {

    private GameScreen gameScreen;
    private MenuScreen menuScreen;

    @Override
    public void create() {
        menuScreen = new MenuScreen(this);
        setScreen(menuScreen);
    }

    public void startGame(GameType mode) {
        if (gameScreen != null) {
            gameScreen.dispose();
        }
        gameScreen = new GameScreen(this, mode);
        setScreen(gameScreen);
    }

    public GameScreen getGameScreen() {
        return gameScreen;
    }

    public MenuScreen getMenuScreen() {
        return menuScreen;
    }
}
