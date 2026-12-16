package thesaac.engine.core.window.windowTypes;

// AbstractGlfwWindow.java : tout le code GLFW commun, écrit une seule fois
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GLCapabilities;
import thesaac.engine.core.window.IManagedWindow;
import thesaac.engine.core.window.IWindow;
import thesaac.engine.core.window.enums.Order;
import thesaac.engine.core.window.enums.WindowActionState;

import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.system.MemoryUtil.NULL;

public abstract class AbstractWindow<Self extends AbstractWindow<Self>> implements IWindow<Self>, IManagedWindow {
    private long handle = NULL;
    private GLCapabilities capabilities;
    private Order order;

    protected abstract Self self();
    protected abstract void render();

    protected String title() {
        return "TheSaac";
    }

    protected void applyHints() {
        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
    }

    @Override
    public WindowActionState create(int width, int height) {
        applyHints();
        handle = glfwCreateWindow(width, height, title(), NULL, NULL);
        if (handle == NULL) return WindowActionState.FAIL;

        glfwMakeContextCurrent(handle);
        capabilities = GL.createCapabilities();

        return WindowActionState.SUCCESS;
    }

    @Override
    public Self bind(Order order) {
        this.order = order;
        return self();
    }

    @Override
    public Order getOrder() { return order; }

    @Override
    public void show() { glfwShowWindow(handle); }

    @Override
    public boolean shouldClose() { return glfwWindowShouldClose(handle); }

    @Override
    public void renderFrame() {
        glfwMakeContextCurrent(handle);
        GL.setCapabilities(capabilities);
        render();
        glfwSwapBuffers(handle);
    }

    @Override
    public WindowActionState close() {
        if (handle == NULL) return WindowActionState.FAIL;

        glfwFreeCallbacks(handle);
        glfwDestroyWindow(handle);
        handle = NULL;
        return WindowActionState.SUCCESS;
    }
}