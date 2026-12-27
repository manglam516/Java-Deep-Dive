public class LoopBudget {
    static int acceptedJobs(boolean[] enabled, int budget) {
        if (budget < 0) {
            throw new IllegalArgumentException("budget must be nonnegative");
        }

        int accepted = 0;
        for (int index = 0; index < enabled.length && accepted < budget; index++) {
            if (!enabled[index]) {
                continue;
            }
            accepted++;
        }
        return accepted;
    }

    public static void main(String[] args) {
        System.out.println(acceptedJobs(new boolean[]{false, true, true, true}, 2));
    }
}
