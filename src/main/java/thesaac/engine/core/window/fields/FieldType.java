package thesaac.engine.core.window.fields;

import java.util.function.BiFunction;

public final class FieldType<F extends Field> {
    private final BiFunction<String, String, F> factory;

    FieldType(BiFunction<String, String, F> factory) {
        this.factory = factory;
    }

    public F create(String label, String id) {
        return factory.apply(label, id);
    }
}