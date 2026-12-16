# Zombies and Plants

A small tower-defense game in Java Swing, inspired by *Plants vs. Zombies*. I wrote it in my second semester of my bachelor's degree as an Advanced Programming course project.

## Features

- Main menu, start menu and a settings menu where you can set the starting sun and the number of zombies
- Four plants: **Sunflower** (makes sun), **Peashooter**, **Repeater** (shoots two peas) and **Wall-nut** (one-shot blocker)
- Two zombie types: **Normal** and **Cone-head** (twice the health)
- Sun economy and per-plant cooldowns
- Win and lose screens

## How it works

- `Game` runs a fixed-timestep game loop: the game logic (`tick`) updates 60 times per second, and the screen is redrawn (`render`) as often as possible on a triple-buffered `Canvas`.
- Every object on the field extends the abstract `Entity` class (`tick`, `render`, `getBounds`). `Plants` and `Zombies` build on it.
- `Handler` keeps the list of live entities and updates and draws them each frame.
- Collisions use `Rectangle.intersects` on each entity's bounds.
- `MouseInput` maps clicks on the plant cards and the 5×9 lawn grid to plant placement.

## Running

You need a JDK (Java 8 or newer). There are no external libraries. Images are loaded by relative path, so the program must run with this project folder as its working directory.

**VS Code:** install the *Extension Pack for Java*, open this folder, and run the **Zombies and Plants** launch configuration (or click *Run* above `main` in `Main.java`).

**IntelliJ IDEA:** open this folder and run `Main`.

**Command line**, from this folder:

```
javac -d bin src/*.java
java -cp bin Main
```

## Controls

1. Click a plant card on the left to select it.
2. Click a lawn tile to plant it. You need enough sun, and each plant has a 3-second cooldown.

Don't let a zombie reach your house.

## Notes

This is a student project, kept close to the original. Later I went back and fixed a few bugs: a thread leak in the sunflower, planting that cost no sun, a crash in the win check, and the game thread waiting on itself when it stopped.

All game images belong to PopCap Games / Electronic Arts. They are used here only for this non-commercial educational project.
