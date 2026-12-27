public class BranchRouting {
    enum Outcome {
        COMPLETED, TEMPORARY_ERROR, PERMANENT_ERROR
    }

    static String route(Outcome outcome, int attempts) {
        if (outcome == null || attempts < 0) {
            return "invalid";
        }
        return switch (outcome) {
            case COMPLETED -> "ack";
            case TEMPORARY_ERROR -> attempts < 3 ? "retry" : "dead-letter";
            case PERMANENT_ERROR -> "dead-letter";
        };
    }

    public static void main(String[] args) {
        System.out.println(route(Outcome.TEMPORARY_ERROR, 2));
        System.out.println(route(Outcome.COMPLETED, 0));
        System.out.println(route(null, 0));
    }
}
