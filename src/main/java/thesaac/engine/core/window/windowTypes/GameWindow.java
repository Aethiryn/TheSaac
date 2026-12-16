package thesaac.engine.core.window.windowTypes;

import static org.lwjgl.opengl.GL11C.*;

public class GameWindow extends AbstractWindow<GameWindow> {

    @Override
    protected GameWindow self() {
        return this;
    }

    @Override
    protected void render() {
        glClearColor(1f, 0f, 0f, 1f);
        glClear(GL_COLOR_BUFFER_BIT);
    }
}
