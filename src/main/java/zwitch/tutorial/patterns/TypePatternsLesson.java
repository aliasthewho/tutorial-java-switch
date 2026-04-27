package zwitch.tutorial.patterns;

public final class TypePatternsLesson {

    public String describe(Object value) {
        return switch (value) {
            case Integer number -> "int: " + number;
            case String text -> "str: " + text;
            case null -> "null";
            default -> "other";
        };
    }
}
