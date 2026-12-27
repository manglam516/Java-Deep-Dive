public class Conversions {
    static long multiplyWide(int left, int right) {
        return (long) left * right;
    }

    static byte lowByte(int value) {
        return (byte) value;
    }

    public static void main(String[] args) {
        int amount = 50_000;
        long widenedAfterOverflow = amount * amount;
        System.out.println(widenedAfterOverflow);
        System.out.println(multiplyWide(amount, amount));
        System.out.println(lowByte(130));
    }
}
