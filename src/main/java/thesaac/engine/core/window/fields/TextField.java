package thesaac.engine.core.window.fields;

public class TextField implements Field {
    private final String id, text;

    public TextField(String text, String id) {
        this.text = text;
        this.id = id;
    }

    public String id() { return id; }
    public void render() { }
}
