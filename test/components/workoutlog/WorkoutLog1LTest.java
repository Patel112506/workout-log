package components.workoutlog;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * JUnit test fixture for {@code WorkoutLog1L}'s constructor, kernel methods,
 * and Standard methods. Follows the same test fixture pattern as MapTest from
 * Project 3: build a test log and a reference log with createFromArgs, make one
 * method call, then compare with assertEquals.
 *
 * @author Alok Patel
 */
public class WorkoutLog1LTest {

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
     * Constructor test cases.
     */

    /**
     * Tests construction of an empty log.
     */
    @Test
    public final void testNoArgConstructor() {
        WorkoutLog actualLog = this.constructorTest();
        WorkoutLog expectedLog = this.constructorRef();

        assertEquals(expectedLog, actualLog);
    }

    /*
     * logSet test cases.
     */

    /**
     * Boundary case: logs a set on an empty log.
     */
    @Test
    public final void testLogSetOnEmptyLog() {
        final int reps = 5;
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        actualLog.logSet("squat", reps);

        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: logs a set for a new exercise on a log with one exercise.
     */
    @Test
    public final void testLogSetNewExerciseOnLogWithOneExercise() {
        final int reps = 8;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "8");

        actualLog.logSet("bench press", reps);

        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: logs a set for an exercise that is already in the log, so
     * the reps are added together.
     */
    @Test
    public final void testLogSetExistingExerciseAddsReps() {
        final int reps = 8;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "13");

        actualLog.logSet("squat", reps);

        assertEquals(expectedLog, actualLog);
    }

    /**
     * Challenging case: logs a set for an existing exercise in a log with many
     * exercises, and the other exercises stay the same.
     */
    @Test
    public final void testLogSetExistingExerciseOnLogWithManyExercises() {
        final int reps = 2;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8", "pull up", "10");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "10", "pull up", "10");

        actualLog.logSet("bench press", reps);

        assertEquals(expectedLog, actualLog);
    }

    /**
     * Challenging case: exercise names are case-sensitive, so "Squat" is a
     * different exercise than "squat".
     */
    @Test
    public final void testLogSetNamesDifferOnlyByCase() {
        final int reps = 5;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5", "Squat",
                "5");

        actualLog.logSet("Squat", reps);

        assertEquals(expectedLog, actualLog);
    }

    /*
     * removeExercise test cases.
     */

    /**
     * Boundary case: removes the only exercise in the log.
     */
    @Test
    public final void testRemoveExerciseOnLogWithOneExercise() {
        final int expectedReps = 5;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef();

        int reps = actualLog.removeExercise("squat");

        assertEquals(expectedReps, reps);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: removes one exercise from a log with many exercises.
     */
    @Test
    public final void testRemoveExerciseOnLogWithManyExercises() {
        final int expectedReps = 8;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8", "pull up", "10");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5", "pull up",
                "10");

        int reps = actualLog.removeExercise("bench press");

        assertEquals(expectedReps, reps);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Challenging case: removes "Squat" when "squat" is also in the log.
     */
    @Test
    public final void testRemoveExerciseNamesDifferOnlyByCase() {
        final int expectedReps = 8;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5", "Squat",
                "8");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        int reps = actualLog.removeExercise("Squat");

        assertEquals(expectedReps, reps);
        assertEquals(expectedLog, actualLog);
    }

    /*
     * anyExercise test cases.
     */

    /**
     * Boundary case: anyExercise on a log with one exercise.
     */
    @Test
    public final void testAnyExerciseOnLogWithOneExercise() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        String exercise = actualLog.anyExercise();

        assertEquals("squat", exercise);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: anyExercise on a log with many exercises.
     */
    @Test
    public final void testAnyExerciseOnLogWithManyExercises() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8", "pull up", "10");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "8", "pull up", "10");

        String exercise = actualLog.anyExercise();

        /*
         * anyExercise may report any exercise, so (like the removeAny test in
         * MapTest) we only check that it is in the reference log
         */
        assertEquals(true, expectedLog.hasExercise(exercise));
        assertEquals(expectedLog, actualLog);
    }

    /*
     * hasExercise test cases.
     */

    /**
     * Boundary case: hasExercise on an empty log.
     */
    @Test
    public final void testHasExerciseOnEmptyLog() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef();

        boolean hasExercise = actualLog.hasExercise("squat");

        assertEquals(false, hasExercise);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Boundary case: hasExercise is true on a log with one exercise.
     */
    @Test
    public final void testHasExerciseOnLogWithOneExercise() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        boolean hasExercise = actualLog.hasExercise("squat");

        assertEquals(true, hasExercise);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: hasExercise is true on a log with many exercises.
     */
    @Test
    public final void testHasExerciseOnLogWithManyExercisesTrue() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8", "pull up", "10");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "8", "pull up", "10");

        boolean hasExercise = actualLog.hasExercise("pull up");

        assertEquals(true, hasExercise);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: hasExercise is false on a log with many exercises.
     */
    @Test
    public final void testHasExerciseOnLogWithManyExercisesFalse() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8", "pull up", "10");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "8", "pull up", "10");

        boolean hasExercise = actualLog.hasExercise("deadlift");

        assertEquals(false, hasExercise);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Challenging case: hasExercise is false for "Squat" when only "squat" is
     * in the log.
     */
    @Test
    public final void testHasExerciseNamesDifferOnlyByCase() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        boolean hasExercise = actualLog.hasExercise("Squat");

        assertEquals(false, hasExercise);
        assertEquals(expectedLog, actualLog);
    }

    /*
     * size test cases.
     */

    /**
     * Boundary case: size of an empty log.
     */
    @Test
    public final void testSizeOnEmptyLog() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef();

        int size = actualLog.size();

        assertEquals(0, size);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Boundary case: size of a log with one exercise.
     */
    @Test
    public final void testSizeOnLogWithOneExercise() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5");

        int size = actualLog.size();

        assertEquals(1, size);
        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: size of a log with many exercises.
     */
    @Test
    public final void testSizeOnLogWithManyExercises() {
        final int expectedSize = 3;
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8", "pull up", "10");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "8", "pull up", "10");

        int size = actualLog.size();

        assertEquals(expectedSize, size);
        assertEquals(expectedLog, actualLog);
    }

    /*
     * clear test cases.
     */

    /**
     * Boundary case: clears an empty log.
     */
    @Test
    public final void testClearOnEmptyLog() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef();

        actualLog.clear();

        assertEquals(expectedLog, actualLog);
    }

    /**
     * Regular case: clears a log with many exercises.
     */
    @Test
    public final void testClearOnLogWithManyExercises() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8", "pull up", "10");
        WorkoutLog expectedLog = this.createFromArgsRef();

        actualLog.clear();

        assertEquals(expectedLog, actualLog);
    }

    /*
     * newInstance test cases.
     */

    /**
     * Regular case: newInstance returns an empty log of the same type and does
     * not change the original log.
     */
    @Test
    public final void testNewInstanceOnLogWithManyExercises() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5",
                "bench press", "8");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "8");
        WorkoutLog expectedNewLog = this.createFromArgsRef();

        WorkoutLog newLog = actualLog.newInstance();

        assertEquals(expectedNewLog, newLog);
        assertEquals(actualLog.getClass(), newLog.getClass());
        assertEquals(expectedLog, actualLog);
    }

    /*
     * transferFrom test cases.
     */

    /**
     * Boundary case: transfers an empty log into a log with one exercise.
     */
    @Test
    public final void testTransferFromEmptySource() {
        WorkoutLog actualLog = this.createFromArgsTest("squat", "5");
        WorkoutLog source = this.createFromArgsTest();
        WorkoutLog expectedLog = this.createFromArgsRef();
        WorkoutLog expectedSource = this.createFromArgsRef();

        actualLog.transferFrom(source);

        assertEquals(expectedLog, actualLog);
        assertEquals(expectedSource, source);
    }

    /**
     * Regular case: transfers a log with many exercises into an empty log.
     */
    @Test
    public final void testTransferFromIntoEmptyLog() {
        WorkoutLog actualLog = this.createFromArgsTest();
        WorkoutLog source = this.createFromArgsTest("squat", "5", "bench press",
                "8");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "8");
        WorkoutLog expectedSource = this.createFromArgsRef();

        actualLog.transferFrom(source);

        assertEquals(expectedLog, actualLog);
        assertEquals(expectedSource, source);
    }

    /**
     * Challenging case: transferFrom replaces everything that was already in
     * the log.
     */
    @Test
    public final void testTransferFromReplacesOldExercises() {
        WorkoutLog actualLog = this.createFromArgsTest("deadlift", "3");
        WorkoutLog source = this.createFromArgsTest("squat", "5", "bench press",
                "8");
        WorkoutLog expectedLog = this.createFromArgsRef("squat", "5",
                "bench press", "8");
        WorkoutLog expectedSource = this.createFromArgsRef();

        actualLog.transferFrom(source);

        assertEquals(expectedLog, actualLog);
        assertEquals(expectedSource, source);
    }

}
