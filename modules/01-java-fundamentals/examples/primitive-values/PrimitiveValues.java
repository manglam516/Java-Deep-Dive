public class PrimitiveValues {
    static int decodeUnsigned(byte stored) {
        return Byte.toUnsignedInt(stored);
    }

    public static void main(String[] args) {
        byte flags = (byte) 0xF0;
        long eventCount = 10_000_000_000L;
        char category = 'A';
        boolean accepted = true;
        System.out.printf("%d,%d,%d,%b%n",
                decodeUnsigned(flags), eventCount, (int) category, accepted);
    }
}
