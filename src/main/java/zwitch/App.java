package zwitch;

import zwitch.tutorial.classic.ClassicSwitchLesson;
import zwitch.tutorial.enums.EnumAndStringSwitchLesson;
import zwitch.tutorial.enums.TrafficLight;
import zwitch.tutorial.guards.GuardedPatternsLesson;
import zwitch.tutorial.patterns.TypePatternsLesson;
import zwitch.tutorial.sealed.BankTransaction;
import zwitch.tutorial.sealed.SealedTypesLesson;
import zwitch.tutorial.switches.Day;
import zwitch.tutorial.switches.SwitchExpressionsLesson;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public final class App {

    private static final Map<String, Runnable> LESSONS = lessonMap();

    private App() {
    }

    public static void main(String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("all")) {
            LESSONS.values().forEach(Runnable::run);
            return;
        }

        Runnable lesson = LESSONS.get(args[0]);
        if (lesson == null) {
            printUsage();
            return;
        }

        lesson.run();
    }

    private static Map<String, Runnable> lessonMap() {
        Map<String, Runnable> lessons = new LinkedHashMap<>();
        lessons.put("01", App::runClassicSwitch);
        lessons.put("02", App::runEnumAndStringSwitch);
        lessons.put("03", App::runSwitchExpressions);
        lessons.put("04", App::runTypePatterns);
        lessons.put("05", App::runSealedTypes);
        lessons.put("06", App::runGuardedPatterns);
        return lessons;
    }

    private static void runClassicSwitch() {
        ClassicSwitchLesson lesson = new ClassicSwitchLesson();
        printHeader("01 - Classic switch");
        System.out.println("Input 1 -> " + lesson.labelFor(1));
        System.out.println("Input 7 -> " + lesson.labelFor(7));
        System.out.println("Fall-through risk for 2 -> " + lesson.fallThroughRisk(2));
        System.out.println();
    }

    private static void runEnumAndStringSwitch() {
        EnumAndStringSwitchLesson lesson = new EnumAndStringSwitchLesson();
        printHeader("02 - Enum and String switch");
        System.out.println("TrafficLight.GREEN -> " + lesson.actionFor(TrafficLight.GREEN));
        System.out.println("\"commit\" -> " + lesson.commandCategory("commit"));
        System.out.println("\"rebase\" -> " + lesson.commandCategory("rebase"));
        System.out.println();
    }

    private static void runSwitchExpressions() {
        SwitchExpressionsLesson lesson = new SwitchExpressionsLesson();
        printHeader("03 - Switch expressions");
        System.out.println("Day.FRIDAY -> " + lesson.moodFor(Day.FRIDAY));
        System.out.println("Day.SATURDAY -> " + lesson.scheduleCodeFor(Day.SATURDAY));
        System.out.println();
    }

    private static void runTypePatterns() {
        TypePatternsLesson lesson = new TypePatternsLesson();
        printHeader("04 - Type patterns");
        System.out.println("\"java\" -> " + lesson.describe("java"));
        System.out.println("7 -> " + lesson.describe(7));
        System.out.println("null -> " + lesson.describe(null));
        System.out.println();
    }

    private static void runSealedTypes() {
        SealedTypesLesson lesson = new SealedTypesLesson();
        BigDecimal initialBalance = new BigDecimal("500.00");
        printHeader("05 - Sealed types and exhaustive switch");
        System.out.println("Deposit -> " + lesson.apply(initialBalance, new BankTransaction.Deposit(new BigDecimal("50.00"))));
        System.out.println("Withdrawal -> " + lesson.apply(initialBalance, new BankTransaction.Withdrawal(new BigDecimal("20.00"))));
        System.out.println("Fee -> " + lesson.apply(initialBalance, new BankTransaction.Fee("maintenance", new BigDecimal("5.00"))));
        System.out.println();
    }

    private static void runGuardedPatterns() {
        GuardedPatternsLesson lesson = new GuardedPatternsLesson();
        printHeader("06 - Guarded patterns");
        System.out.println("\"tutorial\" -> " + lesson.classify("tutorial"));
        System.out.println("\"java\" -> " + lesson.classify("java"));
        System.out.println("10 -> " + lesson.classify(10));
        System.out.println("null -> " + lesson.classify(null));
        System.out.println();
    }

    private static void printHeader(String title) {
        System.out.println(title);
        System.out.println("-".repeat(title.length()));
    }

    private static void printUsage() {
        System.out.println("Usage: mvn -q exec:java -Dexec.mainClass=zwitch.App -Dexec.args=\"<lesson>\"");
        System.out.println("Lessons: 01, 02, 03, 04, 05, 06, all");
    }
}
