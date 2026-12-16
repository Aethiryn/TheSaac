package thesaac.engine.core.window.fields;

public final class Fields {
    public static final FieldType<TextField> TEXT = new FieldType<>(TextField::new);
    public static final FieldType<ButtonField> BUTTON = new FieldType<>(ButtonField::new);
    private Fields() { }
}