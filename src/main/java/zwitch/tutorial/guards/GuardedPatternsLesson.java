package zwitch.tutorial.guards;

public final class GuardedPatternsLesson {

    public String classify(Object value) {
        return switch (value) {
            case String text when text.length() > 5 -> "long string";
            case String text -> "short string";
            case Integer number when number > 0 -> "positive integer";
            case Integer ignored -> "non-positive integer";
            case null -> "null";
            default -> "other";
        };
    }
}
