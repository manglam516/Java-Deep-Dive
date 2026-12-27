public class ExampleTest {
    public static void main(String[] args) {
        assert LoopBudget.acceptedJobs(new boolean[]{false, true, true, true}, 2) == 2;
        assert LoopBudget.acceptedJobs(new boolean[]{false, true}, 3) == 1;
        assert LoopBudget.acceptedJobs(new boolean[]{true}, 0) == 0;
        assert LoopBudget.acceptedJobs(new boolean[0], 2) == 0;
        try {
            LoopBudget.acceptedJobs(new boolean[0], -1);
            throw new AssertionError("negative budget must fail");
        } catch (IllegalArgumentException expected) {
            // The scheduler validates its budget even when there are no jobs.
        }
    }
}
