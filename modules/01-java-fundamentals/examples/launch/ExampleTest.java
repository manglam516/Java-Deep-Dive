public class ExampleTest {
    public static void main(String[] args) {
        assert LaunchDemo.message(new String[0]).equals("worker ready: local");
        assert LaunchDemo.message(new String[]{"worker east", "unused"})
                .equals("worker ready: worker east");
    }
}
