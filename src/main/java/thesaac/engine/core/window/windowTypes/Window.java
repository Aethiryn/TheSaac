package thesaac.engine.core.window.windowTypes;

import thesaac.engine.core.window.enums.Order;

public interface Window<Self extends Window<Self>> {
    Self bind(Order order);
    Self resize(int width, int height);

    Order getOrder();

    void show();
    void close();
}
