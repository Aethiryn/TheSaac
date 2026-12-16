package thesaac.game;

import thesaac.engine.core.window.WindowManager;
import thesaac.engine.core.window.enums.Order;
import thesaac.engine.core.window.fields.Fields;
import thesaac.engine.core.window.windowTypes.GameWindow;
import thesaac.engine.core.window.windowTypes.PollWindow;
import thesaac.game.states.GameRunStates;

public class Game {
    private GameRunStates gameRunState;

    public Game(GameRunStates gameRunState) {
        this.gameRunState = gameRunState;
    }

    public void run() {
        try (WindowManager windowManager = new WindowManager()) {

            GameWindow gameWindow = windowManager
                    .createWindow(new GameWindow(), 200, 200)
                    .bind(Order.ORDER_1);
            gameWindow.show();

            PollWindow pollWindow = windowManager
                    .createWindow(new PollWindow(), 200, 100)
                    .bind(Order.ORDER_2);
            pollWindow.addField(Fields.TEXT, "Hello", "text_1");
            pollWindow.addField(Fields.BUTTON, "Ok!", "button_1")
                    .bindFunction(() -> System.out.println("coucou !"));
            pollWindow.show();

            while (windowManager.hasOpenWindows()) {
                windowManager.update();
            }
        }
    }
}