package thesaac.engine.core.window.fields;

public class ButtonField implements Field {
    private final String id, label;
    private Runnable action = () -> { };

    public ButtonField(String label, String id) {
        this.label = label;
        this.id = id;
    }

    public ButtonField bindFunction(Runnable action) {
        this.action = action;
        return this;
    }

    public void click() { action.run(); }

    public String id() { return id; }
    public void render() { }
}
