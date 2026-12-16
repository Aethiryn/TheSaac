package thesaac.engine.core.window;

import thesaac.engine.core.window.enums.Order;
import thesaac.engine.core.window.enums.WindowActionState;

public interface IWindow<Self extends IWindow<Self>> {
    WindowActionState create(int width, int height);
    WindowActionState close();

    Self bind(Order order);
    void show();
}
