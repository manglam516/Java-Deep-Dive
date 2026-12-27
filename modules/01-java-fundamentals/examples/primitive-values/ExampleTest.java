public class ExampleTest {
    public static void main(String[] args) {
        assert PrimitiveValues.decodeUnsigned((byte) 0) == 0;
        assert PrimitiveValues.decodeUnsigned(Byte.MIN_VALUE) == 128;
        assert PrimitiveValues.decodeUnsigned((byte) -1) == 255;
    }
}
