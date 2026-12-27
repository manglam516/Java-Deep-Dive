# Binary integers and floating-point representation

[Module 01](README.md) · [Previous: Primitive types](primitive-types.md) · [Next: Numeric conversions](numeric-conversions.md)

## Counting with fixed-width bits

In base two, each position contributes a power of two. A three-bit unsigned word ranges from zero to seven. To encode signed integers in two's complement, give the highest position weight −2ⁿ⁻¹ and leave the other weights positive. The eight-bit pattern `11111101` represents −128 + 64 + 32 + 16 + 8 + 4 + 1, giving −3. The same pattern treated as unsigned gives 253.

Negating within a fixed width is equivalent to flipping every bit and adding one modulo 2ⁿ. The result for zero is zero, and the most negative value maps back to itself because its positive counterpart falls outside the signed range. For example, `-Integer.MIN_VALUE == Integer.MIN_VALUE`. Widen before negating if you need the positive magnitude of any `int`.

For an original eight-bit example, divide 13 successively by two. The remainders in order are 1, 0, 1, 1. Read them in reverse and pad with zeros to get `00001101`. Invert and add one to encode −13 as `11110011`. To decode it directly, add the set-bit weights, −128 + 64 + 32 + 16 + 2 + 1. The most significant bit has the largest magnitude weight and the least significant bit has weight one. The sign bit is part of the number's encoding. It does not specify the sign of a separate magnitude field.

The modular interpretation explains integer overflow. Adding one to the greatest positive `int` produces the bit pattern for the most negative `int`. Java's ordinary integral arithmetic has specified wraparound behavior. When wraparound is incorrect for the domain, use `Math.addExact` or choose a wider or arbitrary-precision type with an explicit bound. C++ unsigned arithmetic is modular, while ordinary signed overflow in C++ has undefined behavior.

## Floating point distributes precision by scale

Floating point stores numbers in a form analogous to scientific notation. A normal binary64 value has one sign bit, eleven exponent bits and 52 explicit fraction bits. The leading significand bit is implicit for normal values. For example, 6.5 is `110.1` in binary, or `1.101 × 2²`. Its sign bit is zero, the stored exponent is 2 + 1023, and its fraction begins `101` followed by zeros. Binary32 uses eight exponent bits, bias 127 and 23 explicit fraction bits.

| Encoded exponent | Fraction | Meaning |
| --- | --- | --- |
| All zeros | Zero | Signed zero |
| All zeros | Nonzero | Subnormal value with no implicit leading one |
| Between the extremes | Any | Normal finite value |
| All ones | Zero | Signed infinity |
| All ones | Nonzero | NaN |

The exponent lets values cover a large range. The finite significand means the distance between adjacent values tends to increase as magnitude grows. Because 1/10 has a repeating binary expansion, a double literal of `0.1` stores the nearest representable approximation. Although the printed form can be `0.1`, adding it to `0.2` rounds to a value different from the double literal `0.3`. Binary floating point also gives `NaN != NaN`, while the two signed zeros compare equal using `==` and remain distinguishable by reciprocals.

To encode a binary fraction by hand, multiply the remaining fraction by two. Take the integer part as the next bit and repeat with the new remainder. For 0.625 this yields 1, 0, 1 with a final zero remainder. A remainder that returns to an earlier value repeats its bit sequence. Java rounds a floating-point literal to the nearest representable value, using the even significand on a tie. Simply discarding remaining bits can choose a different neighbor. In the normal-value case the formula is `(-1)^sign × (1 + fraction) × 2^(encodedExponent - bias)`. Subnormals use the exponent `1 - bias` and an implicit leading zero, allowing smaller magnitudes with reduced precision near zero.

The stored exponent is an unsigned field. Bias 127 lets binary32 encode negative and positive normal exponents using intermediate field values. For example, an exponent of −1 is stored as 126. The all-zero and all-one fields have the special meanings shown above, so the normal binary32 exponent range is −126 through +127. Writing zero in the stored exponent field does not encode a normal value with unbiased exponent −127.

Default decimal printing aims for a decimal representation that round-trips. It can hide the difference from the mathematical decimal. A decimal view with more digits or an inspection of the raw bits can expose that difference. Changing the print format does not change the stored value. For an original comparison, `0.5f` encodes exactly, while `0.2f` decodes to 0.20000000298023223876953125. The latter decimal shows this rounding went upward. The lecture’s repeating-fraction example rounds downward. Neither direction is universal.

## Run and trace

From the [example directory](examples/numeric-bits/NumericBits.java):

```sh
classes=$(mktemp -d)
javac --release 21 -d "$classes" NumericBits.java
java -cp "$classes" NumericBits
```

The example prints `0x401a000000000000`, `0.30000000000000004` and `-2147483648`, each on a new line. The first line displays the encoding for 6.5. The second reflects rounding of both input literals and the addition. The final line adds one to `Integer.MAX_VALUE` and keeps the low 32 bits. Each operation uses fixed-width values. For monetary arithmetic, consider integer minor units with checked overflow or `new BigDecimal("0.10")` with explicit scale and rounding rules. Constructing `BigDecimal` from a binary double can preserve a previously introduced approximation.

## Interview and practice

**Why does a single epsilon rarely work universally?** Representation spacing depends on magnitude. An absolute tolerance may be sufficient for a tightly bounded measurement. Use application tolerances, potentially combining absolute and relative parts, and decide how NaN and infinities should behave.

**Exercise.** Decode eight-bit `10000000` as signed and unsigned. Predict its eight-bit modular negation.

**Solution.** Signed interpretation gives −128 and unsigned gives 128. Flipping produces `01111111`; adding one gives `10000000` again.

## Revision and references

Interpret fixed-width bits in their domain. Track where rounding occurs and where accuracy depends on magnitude. Java 21 uses always-strict floating-point semantics, restored in Java 17.

- Lecture 4, chapter markers checked against the Hindi transcript: [signed storage](https://www.youtube.com/watch?v=iV8hy9DdKFM&t=304s), [two's complement](https://www.youtube.com/watch?v=iV8hy9DdKFM&t=570s), [floating-point storage](https://www.youtube.com/watch?v=iV8hy9DdKFM&t=1558s), [non-exact values](https://www.youtube.com/watch?v=iV8hy9DdKFM&t=2572s), [bias](https://www.youtube.com/watch?v=iV8hy9DdKFM&t=3099s).
- [Pinned instructor materials](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2004)
- [JLS 21 §4.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2) · [JEP 306](https://openjdk.org/jeps/306) · [Double API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Double.html)
