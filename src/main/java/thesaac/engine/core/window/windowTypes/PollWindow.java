package thesaac.engine.core.window.windowTypes;

import thesaac.engine.core.window.fields.Field;
import thesaac.engine.core.window.fields.FieldType;

import java.util.ArrayList;
import java.util.List;

import static org.lwjgl.opengl.GL11C.GL_COLOR_BUFFER_BIT;
import static org.lwjgl.opengl.GL11C.glClear;

public class PollWindow extends AbstractWindow<PollWindow> {
    private final List<Field> fields = new ArrayList<>();

    @Override
    protected PollWindow self() { return this; }

    public <F extends Field> F addField(FieldType<F> type, String label, String id) {
        F field = type.create(label, id);
        fields.add(field);
        return field;
    }

    @Override
    protected void render() {
        glClear(GL_COLOR_BUFFER_BIT);
        fields.forEach(Field::render);
    }
}