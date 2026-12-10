package thesaac.engine.core.window;

import thesaac.engine.core.window.enums.WindowActionState;

public interface IWindow {
    WindowActionState create(int x, int y);
    WindowActionState close();
}
