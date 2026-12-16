package thesaac.engine.core.window.windowTypes;

import static org.lwjgl.glfw.GLFW.*;

public class BorderlessWindow extends AbstractWindow<BorderlessWindow> {
    @Override
    protected BorderlessWindow self() { return this; }

    @Override
    protected void applyHints() {
        super.applyHints();
        glfwWindowHint(GLFW_DECORATED, GLFW_FALSE);
    }

    @Override
    protected void render() { }
}