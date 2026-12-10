package thesaac.game;

import thesaac.game.states.GameRunStates;

public class Game {
    private GameRunStates gameRunState;

    public Game(GameRunStates gameRunState) {
        this.gameRunState = gameRunState;
    }

    public void run() {
        System.out.println("game is running");
    }
}