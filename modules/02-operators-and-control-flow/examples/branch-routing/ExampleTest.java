public class ExampleTest {
    public static void main(String[] args) {
        var temporary = BranchRouting.Outcome.TEMPORARY_ERROR;
        assert BranchRouting.route(temporary, 2).equals("retry");
        assert BranchRouting.route(temporary, 3).equals("dead-letter");
        assert BranchRouting.route(BranchRouting.Outcome.COMPLETED, 0).equals("ack");
        assert BranchRouting.route(BranchRouting.Outcome.PERMANENT_ERROR, 0).equals("dead-letter");
        assert BranchRouting.route(temporary, -1).equals("invalid");
        assert BranchRouting.route(null, 0).equals("invalid");
    }
}
