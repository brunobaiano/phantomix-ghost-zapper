# Phantomix: Ghost Zapper

A fun, Luigi's Mansion-style typing game built with Java 25 and LibGDX! This game helps kids learn keyboard layout by typing letters to shoot ghosts with a proton stream inside a haunted mansion.

## Features
- **Mansion Theme**: Hunt ghosts in a beautifully rendered haunted mansion background.
- **Audio Experience**: Immersive background music and custom sound effects for the proton stream and ghost captures.
- **Random Ghost Spawns**: Various ghost types appearance randomly with different HP and speed.

## Game Modes
- **Free Mode**: The classic typing experience. Type the characters on the ghosts to defeat them.
- **Aim Mode**: Use arrow keys to move the crosshair and `SPACE` or `Z` to fire your proton stream!
- **Adventure Mode**: TBD

## Prerequisites
- Java Development Kit (JDK) 25 or higher
- An IDE with Gradle support (IntelliJ IDEA, Eclipse, etc.) OR Gradle installed on your command line.

## Running the Game Locally

### Using an IDE (Recommended)
1. Open up **IntelliJ IDEA**, **Eclipse**, or **Android Studio**.
2. Select `Open` or `Import Project`.
3. Navigate to the root directory `play-type` and select it.
4. Let the IDE sync the Gradle project and download the `libGDX` dependencies.
5. In your project tree, locate the Desktop Launcher class:
   `desktop/src/main/java/com/playtype/ghostbusters/desktop/DesktopLauncher.java`
6. Right-click the file and click **Run 'DesktopLauncher.main()'**.

### Using Command Line (Gradle)
Run the desktop module:
```bash
./gradlew desktop:run
```

## Controls

### General
- **Shift + Esc**: Exit the game and return to the main menu.
- **ESC**: In the menu, quits the game.

### Free Mode
- **Any Key (A-Z)**: Fires the proton stream at the closest ghost.
- **Matching a Ghost's T-Shirt Letter**: Deals double damage (2 HP instead of 1 HP).

### Aim Mode
- **Arrow Keys**: Move the red crosshair.
- **SPACE / Z**: Fire the proton stream.
