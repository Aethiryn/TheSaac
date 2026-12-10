package thesaac.engine.core.window;

import thesaac.engine.exceptions.GLFWException;

import java.util.ArrayList;

public class WindowManager {
    private ArrayList<IWindow> windows;

    public WindowManager() {
        this.windows = new ArrayList<>();
    }

    public boolean createWindow() throws GLFWException {
        return true;
    }
}
