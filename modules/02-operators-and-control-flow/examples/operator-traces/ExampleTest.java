public class ExampleTest {
    public static void main(String[] args) {
        assert OperatorTraces.updateFlags(0b0101, 0b0010, 0b0001) == 6;
        assert OperatorTraces.updateFlags(0, 1, 1) == 0;
        assert OperatorTraces.containsAll(6, 6);
        assert !OperatorTraces.containsAll(2, 6);
        assert !OperatorTraces.quotientExceeds(10, 0, 2);
        assert OperatorTraces.quotientExceeds(10, 3, 2);
        assert !OperatorTraces.quotientExceeds(10, 3, 3);
        assert OperatorTraces.shiftMarker(33) == 2;
        assert OperatorTraces.shiftMarker(32) == 1;
        assert OperatorTraces.shiftMarker(-1) == Integer.MIN_VALUE;
        byte negative = -128;
        assert (negative << 1) == -256;
        assert (byte) (negative << 1) == 0;
        assert (negative >>> 1) == 2_147_483_584;
        assert (Byte.toUnsignedInt(negative) >>> 1) == 64;
        int odd = -3;
        assert (odd >> 1) == -2 && odd / 2 == -1;
    }
}
