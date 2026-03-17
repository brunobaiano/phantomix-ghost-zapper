package com.playtype.ghostbusters.desktop;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.playtype.ghostbusters.GhostbustersGame;

public class DesktopLauncher {
    public static void main (String[] arg) {
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setForegroundFPS(60);
        config.setTitle("Ghostbusters Typing Game");
        config.setWindowedMode(1280, 720);
        config.setResizable(false);
        new Lwjgl3Application(new GhostbustersGame(), config);
    }
}
