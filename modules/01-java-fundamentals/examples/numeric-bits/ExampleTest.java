public class ExampleTest {
    public static void main(String[] args) {
        assert Double.doubleToRawLongBits(6.5) == 0x401a000000000000L;
        assert Float.floatToRawIntBits(0.2f) == 0x3e4ccccd;
        assert (double) 0.2f > 0.2;
        assert Double.doubleToRawLongBits(-0.0) == Long.MIN_VALUE;
        assert 0.1 + 0.2 == Math.nextUp(0.3);
        int maximum = Integer.MAX_VALUE;
        assert maximum + 1 == Integer.MIN_VALUE;
        try {
            Math.addExact(maximum, 1);
            throw new AssertionError("expected checked overflow");
        } catch (ArithmeticException expected) {
            // Checked arithmetic turns overflow into an explicit failure.
        }
    }
}
