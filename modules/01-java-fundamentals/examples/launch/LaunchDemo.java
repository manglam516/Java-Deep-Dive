public class LaunchDemo {
    static String message(String[] args) {
        String label = args.length == 0 ? "local" : args[0];
        return "worker ready: " + label;
    }

    public static void main(String[] args) {
        System.out.println(message(args));
    }
}
