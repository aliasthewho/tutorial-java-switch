package zwitch.tutorial.classic;

public final class ClassicSwitchLesson {

    public String labelFor(int value) {
        return switch (value) {
            case 1 -> "One";
            case 2 -> "Two";
            default -> "Other";
        };
    }

    public String fallThroughRisk(int value) {
        StringBuilder builder = new StringBuilder();

        switch (value) {
            case 1:
                builder.append("One");
                break;
            case 2:
                builder.append("Two");
            default:
                if (!builder.isEmpty()) {
                    builder.append(" + ");
                }
                builder.append("Other");
        }

        return builder.toString();
    }
}
