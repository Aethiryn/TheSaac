package thesaac.engine.core.window;

import org.lwjgl.glfw.GLFWErrorCallback;
import thesaac.engine.core.window.enums.WindowActionState;
import thesaac.engine.core.window.windowTypes.Window;
import thesaac.engine.exceptions.GLFWException;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.lwjgl.glfw.GLFW.*;

public class WindowManager implements AutoCloseable {
    private final List<IManagedWindow> windows = new ArrayList<>();

    public WindowManager() throws GLFWException {
        GLFWErrorCallback.createPrint(System.err).set();
        if (!glfwInit()) throw new GLFWException("Unable to initialize GLFW");
    }

    public <W extends IWindow<W> & IManagedWindow> W createWindow(W window, int width, int height) throws GLFWException {
        if (window.create(width, height) == WindowActionState.FAIL) throw new GLFWException("Unable to create window");
        windows.add(window);

        return window;
    }

    public boolean hasOpenWindows() { return !windows.isEmpty(); }

    public void update() {
        windows.removeIf(w -> {
            if (!w.shouldClose()) return false;
            w.close();

            return true;
        });

        windows.stream()
                .sorted(Comparator.comparing(IManagedWindow::getOrder,
                        Comparator.nullsLast(Comparator.naturalOrder())))
                .forEach(IManagedWindow::renderFrame);
        glfwPollEvents();
    }

    @Override
    public void close() {
        windows.forEach(IManagedWindow::close);
        windows.clear();
        glfwTerminate();
        glfwSetErrorCallback(null).free();
    }
}