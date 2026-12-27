# Java 21 primitives and conversions

[Module 01](../modules/01-java-fundamentals/README.md) · [Cheatsheet index](README.md)

| Situation | Java expression | Result or condition |
| --- | --- | --- |
| Wide integer literal | `3_000_000_000L` | `long` |
| Single-precision literal | `0.5f` | `float` |
| Check signed addition | `Math.addExact(left, right)` | Exact sum or `ArithmeticException` |
| Preserve an `int` product | `(long) left * right` | `long` |
| Read an unsigned wire byte | `Byte.toUnsignedInt(data)` | `int` in 0–255 |
| Observe binary64 representation | `Double.doubleToRawLongBits(value)` | `long` bit pattern |
| Discard fractional part | `(int) -2.9` | −2 |
| Attempt exact decimal arithmetic | `new BigDecimal("0.10")` | Decimal amount with scale 2 |

For type choice and edge cases, see [Primitive types](../modules/01-java-fundamentals/primitive-types.md) and [Numeric conversions](../modules/01-java-fundamentals/numeric-conversions.md).
