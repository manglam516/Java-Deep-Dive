public class OperatorTraces {
    static int updateFlags(int flags, int setMask, int clearMask) {
        return (flags | setMask) & ~clearMask;
    }

    static boolean containsAll(int flags, int mask) {
        return (flags & mask) == mask;
    }

    static boolean quotientExceeds(int numerator, int denominator, int limit) {
        return denominator != 0 && numerator / denominator > limit;
    }

    static int shiftMarker(int distance) {
        return 1 << distance;
    }

    public static void main(String[] args) {
        int flags = updateFlags(0b0101, 0b0010, 0b0001);
        System.out.println(flags);
        System.out.println(containsAll(flags, 0b0110));
        System.out.println(quotientExceeds(10, 0, 2));
        System.out.println(shiftMarker(33));
    }
}
