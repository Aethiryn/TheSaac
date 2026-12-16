package thesaac.engine.core.window;

import thesaac.engine.core.window.enums.Order;
import thesaac.engine.core.window.enums.WindowActionState;

public interface IManagedWindow {
    Order getOrder();
    boolean shouldClose();

    void renderFrame();
    WindowActionState close();
}