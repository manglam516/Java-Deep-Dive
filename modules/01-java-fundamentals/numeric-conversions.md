# Primitive conversions and numeric promotion

[Module 01](README.md) · [Previous: Numeric representation](numeric-representation.md)

## Ask which conversion context applies

The compiler first determines what type an expression produces. Then it checks what the surrounding context allows. Assignment, argument passing, explicit casts and numeric operands have related rules with important differences. For example, `byte code = 127;` compiles because an assignment can narrow a representable integral constant expression of type `int`. The same unsuffixed literal passed to a method taking only `byte` requires an explicit cast.

| Conversion | Rule | Example |
| --- | --- | --- |
| Widening integral | Preserves value | `long count = someInt;` |
| Widening to floating point | May round when precision is insufficient | `float f = 16_777_217;` stores 16,777,216 |
| Narrowing integral | Keeps the low destination-width bits | `(byte) 130` yields −126 |
| Floating point to integer | Truncates toward zero, with special rules for NaN and out-of-range values | `(int) -3.9` yields −3 |
| Boolean and numeric | Arithmetic primitive conversions do not cross this boundary | Derive a boolean explicitly with `count != 0` |

For floating-point to integral conversion, first obtain a `long` for a `long` destination or an `int` for other integral destinations. NaN gives zero, positive out-of-range values clamp to the appropriate maximum and negative out-of-range values clamp to the minimum. For a destination such as `byte`, a second integer narrowing step drops high bits. Consequently `(byte) Double.POSITIVE_INFINITY` gives −1, the low eight bits of `Integer.MAX_VALUE`. See [JLS 21 §5.1.3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.1.3).

Width alone does not determine the conversion. Java widens a `char` to `int` without changing its unsigned code-unit value. An `int` and a `float` both use 32 bits in their value models, but the fields encode different information. Converting `int` to `float` may round, whereas converting `float` to `int` narrows. To convert a logical decision to a numeric protocol value, write `accepted ? 1 : 0` so the mapping is explicit.

You can predict signed narrowing using a residue. For a destination of width `w`, compute `floorMod(value, 2^w)` in a type wide enough to hold the modulus. For a signed destination, subtract the modulus when the residue is at least `2^(w-1)`. For example, narrowing −130 to eight bits gives residue 126, which is already in the signed range. Narrowing 130 gives residue 130, which decodes as −126. Using signed remainder alone would miss cases on either side of zero. For `char`, the residue is an unsigned code unit and needs no signed adjustment.

## Promotion happens before assignment

For many binary arithmetic operators Java promotes operands to `double` when either is a double, otherwise to `float`, `long`, or `int` in that priority. `byte`, `short` and `char` therefore commonly participate in an `int` operation. A wide destination does not protect a narrow intermediate.

```mermaid
flowchart LR
    Operands["Two int operands"] --> Compute["Compute int product"]
    Compute --> Convert["Widen completed result to long"]
    Cast["Widen one operand before multiplication"] --> Wide["Compute long product"]
```

Consider `long n = 50_000 * 50_000;`. The mathematical result is 2,500,000,000. The `int` result wraps to −1,794,967,296 and then widens. Change an operand to `50_000L` to compute the product as `long`. For two `int` operands, casting one to `long` before multiplication suffices to preserve any product. A pair of arbitrary `long` operands needs checked arithmetic or a larger representation.

Similarly, `double ratio = 5 / 2;` stores 2.0 after integer division. Use `5.0 / 2` to compute 2.5. For compound assignment, `byte x = 127; x += 1;` performs the operation and implicitly narrows back to `byte`, producing −128. The plain expression `x = x + 1;` is intentionally invalid because its result is an `int` and its value is not a constant expression eligible for narrowing. See [JLS 21 §5.6](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html#jls-5.6) and [§15.26.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.26.2).

Apply the promotion rule to each operation in a mixed expression. In `3 * 0.5f + 7 / 2 - 0.25`, the product is a `float` with value 1.5, the division is an `int` with value 3, the sum is a `float` with value 4.5, and the subtraction yields the `double` 4.25. A late `double` operand cannot change the earlier division. Group a cast around the expression you intend to narrow. `(byte) (x * 2)` narrows the product, while `(byte) x * 2` still has an `int` multiplication result.

## Run and trace

From [the example directory](examples/conversions/Conversions.java):

```sh
classes=$(mktemp -d)
javac --release 21 -d "$classes" Conversions.java
java -cp "$classes" Conversions
```

The output lines are `-1794967296`, `2500000000` and `-126`. The first two lines differ by the type used at the multiplication. In the third line a narrowed bit pattern crosses the sign boundary. Choose checked arithmetic when invalid input should fail, and validate numeric ranges before narrowing fields at protocol or database boundaries.

C++ has integral promotions too. Its usual arithmetic conversions can introduce unsigned arithmetic when combining particular signed and unsigned types. Java has signed `int` and `long` plus the unsigned `char` code-unit type. Code translated from C++ should document how an unsigned value or bit pattern is intended to be interpreted.

## Interview and practice

**Can a widening conversion change the numerical value?** Yes. Widening `int` to `float`, or `long` to `float` or `double`, may lose precision. The destination has a wider magnitude range in these cases, with fewer significant bits than required for some integral inputs.

**Exercise.** Specify how to decode an unsigned wire value 255 from a Java `byte` and reject parsed decimal input outside the unsigned byte range.

**Solution.** Decode the byte with `Byte.toUnsignedInt`. Validate the parsed integer against 0–255 before casting to `byte` for storage. A cast alone would also accept 256 and turn it into zero.

## Revision and references

Write down the operand types, expression type and destination type separately. Then locate overflow, precision loss, truncation or implicit narrowing.

- Lecture 5, chapter markers checked against the Hindi transcript: [conversion rules](https://www.youtube.com/watch?v=QpWha2cLS1c&t=158s), [explicit conversion](https://www.youtube.com/watch?v=QpWha2cLS1c&t=453s), [truncation](https://www.youtube.com/watch?v=QpWha2cLS1c&t=1040s), [promotion](https://www.youtube.com/watch?v=QpWha2cLS1c&t=1533s), [mixed-expression walkthrough](https://www.youtube.com/watch?v=QpWha2cLS1c&t=2003s).
- [Pinned instructor materials](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2005)
- [JLS 21 §5](https://docs.oracle.com/javase/specs/jls/se21/html/jls-5.html) · [Math API](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Math.html)
