package components.workoutlog;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * JUnit test fixture for the secondary methods and the common methods
 * (toString, equals, hashCode) in {@code WorkoutLogSecondary}, tested through
 * {@code WorkoutLog1L}. Follows the same test fixture pattern as MapTest from
 * Project 3: build a test log and a reference log with createFromArgs, make one
 * method call, then compare with assertEquals.
 *
 * @author Alok Patel
 */
public class WorkoutLogTest {

    /**
     * Invokes the {@code WorkoutLog1L} constructor for the implementation under
     * test and returns the result.
     *
     * @return the new log
     * @ensures constructorTest = {}
     */
    private WorkoutLog constructorTest() {
        return new WorkoutLog1L();
    }

    /**
     * Invokes the constructor for the reference log and returns the result.
     * {@code WorkoutLog1L} is the only implementation, so the reference log is
     * also a {@code WorkoutLog1L} that is only ever built with logSet.
     *
     * @return the new log
     * @ensures constructorRef = {}
     */
    private WorkoutLog constructorRef() {
        return new WorkoutLog1L();
    }

    /**
     * Creates and returns a {@code WorkoutLog} of the implementation under test
     * type with the given entries.
     *
     * @param args
     *            the (exercise, reps) pairs for the log, with the reps written
     *            as a String (for example "squat", "15")
     * @return the constructed log
     * @requires <pre>
     * [args.length is even]  and
     * [the exercise entries in args are unique]  and
     * [every reps entry in args is a positive integer]
     * </pre>
     * @ensures createFromArgsTest = [pairs in args]
     */
    private WorkoutLog createFromArgsTest(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        WorkoutLog log = this.constructorTest();
        for (int i = 0; i < args.length; i += 2) {
            assert !log.hasExercise(args[i]) : ""
                    + "Violation of: the exercise entries in args are unique";
            log.logSet(args[i], Integer.parseInt(args[i + 1]));
        }
        return log;
    }

    /**
     * Creates and returns a {@code WorkoutLog} of the reference type with the
     * given entries.
     *
     * @param args
     *            the (exercise, reps) pairs for the log, with the reps written
     *            as a String (for example "squat", "15")
     * @return the constructed log
     * @requires <pre>
     * [args.length is even]  and
     * [the exercise entries in args are unique]  and
     * [every reps entry in args is a positive integer]
     * </pre>
     * @ensures createFromArgsRef = [pairs in args]
     */
    private WorkoutLog createFromArgsRef(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        WorkoutLog log = this.constructorRef();
        for (int i = 0; i < args.length; i += 2) {
            assert !log.hasExercise(args[i]) : ""
                    + "Violation of: the exercise entries in args are unique";
            log.logSet(args[i], Integer.parseInt(args[i + 1]));
        }
        return log;
    }

    /*
     * repsFor test cases.
     */

    /**
     * Boundary case: repsFor on a log with one exercise.
     */
    @Test
    public final void testRepsForOnLogWithOneExercise() {
        final int expectedReps = 5;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        int reps = actualLog.repsFor("squat");

        assertEquals(expectedReps, reps);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: repsFor on a log with many exercises.
     */
    @Test
    public final void testRepsForOnLogWithManyExercises() {
        final int expectedReps = 26;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15",
                "bench press", "26", "pull up", "18");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15",
                "bench press", "26", "pull up", "18");

        int reps = actualLog.repsFor("bench press");

        assertEquals(expectedReps, reps);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Challenging case: repsFor "Squat" when "squat" is also in the log.
     */
    @Test
    public final void testRepsForNamesDifferOnlyByCase() {
        final int expectedReps = 8;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5", "Squat",
                "8");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5", "Squat",
                "8");

        int reps = actualLog.repsFor("Squat");

        assertEquals(expectedReps, reps);
        assertEquals(expectedLog, actualLog);
    }

    /*
     * totalReps test cases.
     */

    /**
     * Boundary case: totalReps on an empty log.
     */
    @Test
    public final void testTotalRepsOnEmptyLog() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef();

        int total = actualLog.totalReps();

        assertEquals(0, total);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Boundary case: totalReps on a log with one exercise.
     */
    @Test
    public final void testTotalRepsOnLogWithOneExercise() {
        final int expectedTotal = 10;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "10");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "10");

        int total = actualLog.totalReps();

        assertEquals(expectedTotal, total);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: totalReps on a log with many exercises.
     */
    @Test
    public final void testTotalRepsOnLogWithManyExercises() {
        final int expectedTotal = 59;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15",
                "bench press", "26", "pull up", "18");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15",
                "bench press", "26", "pull up", "18");

        int total = actualLog.totalReps();

        assertEquals(expectedTotal, total);
        assertEquals(expectedLog, actualLog);
    }

    /*
     * mostTrainedExercise test cases.
     */

    /**
     * Boundary case: mostTrainedExercise on a log with one exercise.
     */
    @Test
    public final void testMostTrainedExerciseOnLogWithOneExercise() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        String mostTrained = actualLog.mostTrainedExercise();

        assertEquals("squat", mostTrained);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: mostTrainedExercise on a log with many exercises.
     */
    @Test
    public final void testMostTrainedExerciseOnLogWithManyExercises() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15",
                "bench press", "26", "pull up", "18");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15",
                "bench press", "26", "pull up", "18");

        String mostTrained = actualLog.mostTrainedExercise();

        assertEquals("bench press", mostTrained);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Challenging case: mostTrainedExercise when two exercises are tied for the
     * most reps.
     */
    @Test
    public final void testMostTrainedExerciseWithTie() {
        final int mostReps = 10;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "10",
                "bench press", "10", "curl", "4");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "10",
                "bench press", "10", "curl", "4");

        String mostTrained = actualLog.mostTrainedExercise();

        /*
         * The contract lets either tied exercise be reported, so we check that
         * the reported exercise has the most reps in the reference log
         */
        assertEquals(mostReps, expectedLog.repsFor(mostTrained));
        assertEquals(expectedLog, actualLog);
    }

    /*
     * combine test cases.
     */

    /**
     * Boundary case: combines two empty logs.
     */
    @Test
    public final void testCombineBothEmpty() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog other = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef();
        WorkoutLog expectedOther = this.createFromArgsRef();

        actualLog.combine(other);

        assertEquals(expectedLog, actualLog);
        assertEquals(expectedOther, other);
    }

    /**
     * Boundary case: combines a log with many exercises into an empty log.
     */
    @Test
    public final void testCombineIntoEmptyLog() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog other = this.createFromArgsTest("squat", "15", "bench press",
                "26");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15",
                "bench press", "26");
        WorkoutLog expectedOther = this.createFromArgsRef("squat", "15",
                "bench press", "26");

        actualLog.combine(other);

        assertEquals(expectedLog, actualLog);
        assertEquals(expectedOther, other);
    }

    /**
     * Boundary case: combines an empty log into a log with many exercises.
     */
    @Test
    public final void testCombineWithEmptyOther() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15",
                "bench press", "26");
        WorkoutLog other = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15",
                "bench press", "26");
        WorkoutLog expectedOther = this.createFromArgsRef();

        actualLog.combine(other);

        assertEquals(expectedLog, actualLog);
        assertEquals(expectedOther, other);
    }

    /**
     * Regular case: combines two logs that have no exercises in common.
     */
    @Test
    public final void testCombineNoExercisesInCommon() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15");
        WorkoutLog other = this.createFromArgsTest("deadlift", "5", "pull up",
                "18");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15",
                "deadlift", "5", "pull up", "18");
        WorkoutLog expectedOther = this.createFromArgsRef("deadlift", "5",
                "pull up", "18");

        actualLog.combine(other);

        assertEquals(expectedLog, actualLog);
        assertEquals(expectedOther, other);
    }

    /**
     * Regular case: combines two logs that share an exercise, so its reps are
     * added together.
     */
    @Test
    public final void testCombineExerciseInBothAddsReps() {
        WorkoutLog actualLog = this.createFromArgsTest("bench press", "16",
                "squat", "15");
        WorkoutLog other = this.createFromArgsTest("bench press", "10",
                "pull up", "18");
        WorkoutLog expectedLog = this.createFromArgsRef("bench press", "26",
                "squat", "15", "pull up", "18");
        WorkoutLog expectedOther = this.createFromArgsRef("bench press", "10",
                "pull up", "18");

        actualLog.combine(other);

        assertEquals(expectedLog, actualLog);
        assertEquals(expectedOther, other);
    }

    /**
     * Challenging case: combines a log with itself, which doubles every
     * exercise's reps.
     */
    @Test
    public final void testCombineWithItself() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "10",
                "bench press", "16");

        actualLog.combine(actualLog);

        assertEquals(expectedLog, actualLog);
    }

    /*
     * isEmpty test cases.
     */

    /**
     * Boundary case: isEmpty on an empty log.
     */
    @Test
    public final void testIsEmptyOnEmptyLog() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef();

        boolean isEmpty = actualLog.isEmpty();

        assertEquals(true, isEmpty);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Boundary case: isEmpty on a log with one exercise.
     */
    @Test
    public final void testIsEmptyOnLogWithOneExercise() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        boolean isEmpty = actualLog.isEmpty();

        assertEquals(false, isEmpty);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: isEmpty on a log with many exercises.
     */
    @Test
    public final void testIsEmptyOnLogWithManyExercises() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15",
                "bench press", "26", "pull up", "18");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15",
                "bench press", "26", "pull up", "18");

        boolean isEmpty = actualLog.isEmpty();

        assertEquals(false, isEmpty);
        assertEquals(expectedLog, actualLog);
    }

    /*
     * toString test cases.
     */

    /**
     * Boundary case: toString on an empty log.
     */
    @Test
    public final void testToStringOnEmptyLog() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef();

        String result = actualLog.toString();

        assertEquals("{}", result);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Boundary case: toString on a log with one exercise.
     */
    @Test
    public final void testToStringOnLogWithOneExercise() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15");

        String result = actualLog.toString();

        assertEquals("{squat=15}", result);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: toString on a log with two exercises.
     */
    @Test
    public final void testToStringOnLogWithTwoExercises() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15",
                "bench press", "26");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15",
                "bench press", "26");

        String result = actualLog.toString();

        /*
         * The order of the exercises is not part of the contract, so either
         * order is correct
         */
        assertEquals(true, result.equals("{squat=15, bench press=26}")
                || result.equals("{bench press=26, squat=15}"));
        assertEquals(expectedLog, actualLog);
    }

    /*
     * equals test cases.
     */

    /**
     * Boundary case: two empty logs are equal.
     */
    @Test
    public final void testEqualsBothEmpty() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog otherLog = this.createFromArgsRef();

        boolean isEqual = actualLog.equals(otherLog);

        assertEquals(true, isEqual);
    }

    /**
     * Regular case: logs with the same exercises and reps are equal, even when
     * the exercises were added in a different order.
     */
    @Test
    public final void testEqualsSameExercisesDifferentOrder() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15",
                "bench press", "8");
        WorkoutLog otherLog = this.createFromArgsRef("bench press", "8",
                "squat", "15");

        boolean isEqual = actualLog.equals(otherLog);

        assertEquals(true, isEqual);
    }

    /**
     * Regular case: logs with the same exercise but different reps are not
     * equal.
     */
    @Test
    public final void testEqualsDifferentReps() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15");
        WorkoutLog otherLog = this.createFromArgsRef("squat", "14");

        boolean isEqual = actualLog.equals(otherLog);

        assertEquals(false, isEqual);
    }

    /**
     * Regular case: logs with different exercises but the same reps are not
     * equal.
     */
    @Test
    public final void testEqualsDifferentExercises() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15");
        WorkoutLog otherLog = this.createFromArgsRef("deadlift", "15");

        boolean isEqual = actualLog.equals(otherLog);

        assertEquals(false, isEqual);
    }

    /**
     * Challenging case: a log is not equal to a bigger log that has all of its
     * exercises plus one more.
     */
    @Test
    public final void testEqualsDifferentSize() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15");
        WorkoutLog otherLog = this.createFromArgsRef("squat", "15", "curl",
                "12");

        boolean isEqual = actualLog.equals(otherLog);

        assertEquals(false, isEqual);
    }

    /**
     * Challenging case: a log is not equal to an object that is not a
     * {@code WorkoutLog}.
     */
    @Test
    public final void testEqualsNotAWorkoutLog() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "15");
        Object notALog = "{squat=15}";

        boolean isEqual = actualLog.equals(notALog);

        assertEquals(false, isEqual);
        assertEquals(expectedLog, actualLog);
    }

    /*
     * hashCode test cases.
     */

    /**
     * Boundary case: two empty logs have the same hash code.
     */
    @Test
    public final void testHashCodeBothEmpty() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog otherLog = this.createFromArgsRef();

        int hashCode = actualLog.hashCode();

        assertEquals(otherLog.hashCode(), hashCode);
    }

    /**
     * Regular case: equal logs built in a different order have the same hash
     * code.
     */
    @Test
    public final void testHashCodeEqualLogsDifferentOrder() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "15",
                "bench press", "26", "pull up", "18");
        WorkoutLog otherLog = this.createFromArgsRef("pull up", "18", "squat",
                "15", "bench press", "26");

        int hashCode = actualLog.hashCode();

        assertEquals(otherLog.hashCode(), hashCode);
        assertEquals(otherLog, actualLog);
    }

}
