package zwitch.tutorial;

import org.junit.jupiter.api.Test;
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

import static org.junit.jupiter.api.Assertions.assertEquals;

class TutorialLessonsTest {

    @Test
    void classicSwitchExplainsFallThroughRisk() {
        ClassicSwitchLesson lesson = new ClassicSwitchLesson();

        assertEquals("One", lesson.labelFor(1));
        assertEquals("Other", lesson.labelFor(8));
        assertEquals("Two + Other", lesson.fallThroughRisk(2));
    }

    @Test
    void enumAndStringSwitchCategorizesInputs() {
        EnumAndStringSwitchLesson lesson = new EnumAndStringSwitchLesson();

        assertEquals("Go", lesson.actionFor(TrafficLight.GREEN));
        assertEquals("branching", lesson.commandCategory("switch"));
        assertEquals("other", lesson.commandCategory("stash"));
    }

    @Test
    void switchExpressionsReturnValuesDirectly() {
        SwitchExpressionsLesson lesson = new SwitchExpressionsLesson();

        assertEquals("High energy", lesson.moodFor(Day.FRIDAY));
        assertEquals("MIDWEEK", lesson.scheduleCodeFor(Day.WEDNESDAY));
        assertEquals("WEEKEND", lesson.scheduleCodeFor(Day.SUNDAY));
    }

    @Test
    void typePatternsDifferentiateByRuntimeType() {
        TypePatternsLesson lesson = new TypePatternsLesson();

        assertEquals("str: java", lesson.describe("java"));
        assertEquals("int: 42", lesson.describe(42));
        assertEquals("null", lesson.describe(null));
        assertEquals("other", lesson.describe(2.5d));
    }

    @Test
    void sealedTypesProduceExhaustiveBusinessRules() {
        SealedTypesLesson lesson = new SealedTypesLesson();
        BigDecimal initialBalance = new BigDecimal("500.00");

        assertEquals(new BigDecimal("550.00"), lesson.apply(initialBalance, new BankTransaction.Deposit(new BigDecimal("50.00"))));
        assertEquals(new BigDecimal("480.00"), lesson.apply(initialBalance, new BankTransaction.Withdrawal(new BigDecimal("20.00"))));
        assertEquals(new BigDecimal("495.00"), lesson.apply(initialBalance, new BankTransaction.Fee("maintenance", new BigDecimal("5.00"))));
    }

    @Test
    void guardedPatternsRefineClassification() {
        GuardedPatternsLesson lesson = new GuardedPatternsLesson();

        assertEquals("long string", lesson.classify("pattern"));
        assertEquals("short string", lesson.classify("java"));
        assertEquals("positive integer", lesson.classify(3));
        assertEquals("non-positive integer", lesson.classify(0));
        assertEquals("null", lesson.classify(null));
    }
}
