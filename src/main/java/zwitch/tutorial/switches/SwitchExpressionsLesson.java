package zwitch.tutorial.switches;

public final class SwitchExpressionsLesson {

    public String moodFor(Day day) {
        return switch (day) {
            case MONDAY, FRIDAY -> "High energy";
            case SATURDAY, SUNDAY -> "Relax";
            default -> "Focus";
        };
    }

    public String scheduleCodeFor(Day day) {
        return switch (day) {
            case MONDAY, FRIDAY -> {
                yield "MON-FRI-EDGE";
            }
            case SATURDAY, SUNDAY -> {
                yield "WEEKEND";
            }
            default -> {
                yield "MIDWEEK";
            }
        };
    }
}
