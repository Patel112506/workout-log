import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;
import components.workoutlog.WorkoutLog;
import components.workoutlog.WorkoutLog1L;

/**
 * Use case 1: log a week of gym sessions, then combine them into one weekly
 * summary that shows total volume and what I trained the most.
 *
 * @author Alok Patel
 */
public final class WeeklyWorkoutSummary {

    /**
     * Private constructor so this utility class cannot be instantiated.
     */
    private WeeklyWorkoutSummary() {
    }

    /**
     * Logs one set for each entry of {@code exercises}, using the matching
     * entry of {@code reps}.
     *
     * @param log
     *            the log to add the sets to
     * @param exercises
     *            the exercise for each set
     * @param reps
     *            the number of reps for each set
     * @updates log
     * @requires <pre>
     * exercises.length = reps.length  and
     * [every entry in reps is > 0]
     * </pre>
     */
    private static void logSets(WorkoutLog log, String[] exercises,
            int[] reps) {
        assert exercises.length == reps.length : ""
                + "Violation of: exercises.length = reps.length";

        for (int i = 0; i < exercises.length; i++) {
            log.logSet(exercises[i], reps[i]);
        }
    }

    /**
     * Prints a summary of one day's workout.
     *
     * @param out
     *            the output stream
     * @param day
     *            name of the day
     * @param log
     *            that day's workout log
     * @updates out.content
     * @requires out.is_open
     */
    private static void printDay(SimpleWriter out, String day, WorkoutLog log) {
        out.println(day + ": " + log + " (" + log.totalReps() + " reps)");
    }

    /**
     * Main method.
     *
     * @param args
     *            the command line arguments
     */
    public static void main(String[] args) {
        SimpleWriter out = new SimpleWriter1L();

        // Push day: each exercise is one set, with its reps at the same index
        final String[] mondayExercises = { "bench press", "bench press",
                "bench press", "shoulder press", "shoulder press",
                "tricep pushdown", "tricep pushdown" };
        final int[] mondayReps = { 8, 8, 6, 10, 10, 12, 12 };
        WorkoutLog monday = new WorkoutLog1L();
        logSets(monday, mondayExercises, mondayReps);

        // Pull day
        final String[] wednesdayExercises = { "deadlift", "deadlift", "pull up",
                "pull up", "barbell row", "bicep curl" };
        final int[] wednesdayReps = { 5, 5, 10, 8, 10, 12 };
        WorkoutLog wednesday = new WorkoutLog1L();
        logSets(wednesday, wednesdayExercises, wednesdayReps);

        // Leg day
        final String[] fridayExercises = { "squat", "squat", "squat",
                "leg press", "leg press", "calf raise" };
        final int[] fridayReps = { 5, 5, 5, 12, 12, 20 };
        WorkoutLog friday = new WorkoutLog1L();
        logSets(friday, fridayExercises, fridayReps);

        out.println("=== Daily Logs ===");
        printDay(out, "Monday", monday);
        printDay(out, "Wednesday", wednesday);
        printDay(out, "Friday", friday);

        // Combine every day into one week
        WorkoutLog week = new WorkoutLog1L();
        week.combine(monday);
        week.combine(wednesday);
        week.combine(friday);

        out.println();
        out.println("=== Weekly Summary ===");
        out.println("Different exercises: " + week.size());
        out.println("Total reps: " + week.totalReps());
        String mostTrained = week.mostTrainedExercise();
        out.println("Most trained: " + mostTrained + " ("
                + week.repsFor(mostTrained) + " reps)");

        // Check if I skipped anything I meant to do
        String[] plan = { "bench press", "squat", "deadlift", "lunges" };
        out.println();
        out.println("=== Did I Hit My Plan? ===");
        for (String exercise : plan) {
            if (week.hasExercise(exercise)) {
                out.println("[x] " + exercise);
            } else {
                out.println("[ ] " + exercise + " (skipped this week)");
            }
        }

        out.close();
    }

}
