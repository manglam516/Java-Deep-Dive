public class ExampleTest {
    public static void main(String[] args) {
        assert Conversions.multiplyWide(50_000, 50_000) == 2_500_000_000L;
        assert Conversions.multiplyWide(Integer.MIN_VALUE, -1) == 2_147_483_648L;
        assert Conversions.lowByte(127) == 127;
        assert Conversions.lowByte(128) == -128;
        assert Conversions.lowByte(256) == 0;
        assert (int) -3.9 == -3;
        assert (int) Double.NaN == 0;
        assert (byte) Double.POSITIVE_INFINITY == -1;
    }
}
