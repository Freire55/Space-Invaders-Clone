package org.example;

import org.example.gui.TerminalGUI;
import org.example.model.Arena;
import org.example.controller.StateController;
import org.example.states.MenuState;

import com.googlecode.lanterna.input.KeyStroke;

import java.io.IOException;


public class Game {
    private final TerminalGUI gui;
    private final Arena arena;
    private final StateController stateController;
    private boolean running = true;
    public long lastUpdateTime = System.nanoTime();
    public static final long UPDATE_INTERVAL = 100_000_000L;


    public Game(TerminalGUI gui, Arena arena, StateController stateController) {
        this.gui = gui;
        this.arena = arena;
        this.stateController = stateController;
    }

    /**
     * Draws the current game state using the StateController.
     */
    private void draw() throws IOException {
        gui.clear();
        stateController.render(gui.getScreen().newTextGraphics());
        gui.refresh();
    }

    /**
     * Handles player input and delegates it to the StateController.
     */
    public void processInput(KeyStroke key) {
        if (key == null) return;
        stateController.handleInput(key);
        if (arena.isGameOver() || stateController.shouldExitGame()) {
            stop();
        }
    }

    /**
     * Stops the game gracefully.
     */
    public void stop() {
        try {
            gui.close();
        } catch (IOException e) {
            System.err.println("Failed to close GUI gracefully: " + e.getMessage());
        }
    }

    /**
     * The main game loop.
     */
    public void run() throws IOException {
        while (running) {
            long currentTime = System.nanoTime();

            KeyStroke key = gui.pollInput();
            if (key != null) {
                processInput(key);
            }

            if (currentTime - lastUpdateTime >= UPDATE_INTERVAL) {
                stateController.update();
                lastUpdateTime = currentTime;
            }

            draw();

            // Add this line to break the loop during testing
            if (Boolean.getBoolean("testMode")) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        try {
            // Initialize dependencies
            TerminalGUI gui = new TerminalGUI(140, 60);
            Arena arena = new Arena(140, 60);
            StateController stateController = new StateController(new MenuState(arena.getCols(), arena.getRows()), arena);

            // Pass dependencies to Game constructor
            Game game = new Game(gui, arena, stateController);
            game.run();
        } catch (IOException e) {
            System.err.println("Error starting the game: " + e.getMessage());
            e.printStackTrace();
        }
    }
}