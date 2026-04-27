package zwitch.tutorial.enums;

public final class EnumAndStringSwitchLesson {

    public String actionFor(TrafficLight light) {
        return switch (light) {
            case RED -> "Stop";
            case YELLOW -> "Slow down";
            case GREEN -> "Go";
        };
    }

    public String commandCategory(String command) {
        return switch (command) {
            case "commit", "push", "pull" -> "daily-work";
            case "branch", "switch", "checkout" -> "branching";
            default -> "other";
        };
    }
}
