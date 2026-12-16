package thesaac;

import thesaac.game.Game;
import thesaac.game.states.GameRunStates;

public class Main {
    public static void main(String[] args) {
        Game game = new Game(GameRunStates.NORMAL);
        game.run();
    }
}