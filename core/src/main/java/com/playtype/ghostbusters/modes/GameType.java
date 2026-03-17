package com.playtype.ghostbusters.modes;

public enum GameType {
    FREE_GAME("Free Game (Typing)"),
    AIM_MODE("Aim Mode"),
    ADVENTURE_MODE("Adventure Mode");

    private final String displayName;

    GameType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
