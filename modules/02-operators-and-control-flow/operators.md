# Operators, grouping and evaluation order

[Module 02](README.md) · [Prerequisite: numeric conversions](../01-java-fundamentals/numeric-conversions.md) · [Next: Conditionals](conditionals.md)

An operator takes one or more operands and produces a value, a side effect, or both. When debugging a compound expression, first determine how it groups, then identify each operand's compile-time type, then trace evaluation and any side effects. These questions distinguish a grouping error from overflow, a skipped operand or a mutation that happened earlier than expected.

## Arithmetic and comparison

| Operators | Java behavior | Boundary to check |
| --- | --- | --- |
| `+`, `-`, `*` | Numeric operands use promotion. Integral results can wrap. | Widen before the operation or use checked arithmetic. |
| `/` | Integer division rounds toward zero. Floating-point division uses IEEE 754 rules. | An integral zero divisor throws. A floating-point zero divisor can yield infinity or NaN. |
| `%` | Remainder from division. An integral remainder has the dividend's sign when nonzero. | For bucket indexes with a positive modulus, consider `Math.floorMod`. |
| `<`, `<=`, `>`, `>=` | Numeric comparisons produce `boolean`. | NaN makes every ordered comparison false. |
| `==`, `!=` | Compare numeric or boolean values, or reference identity, depending on operand types. | For content equality, use the type's equality API. |

Treat inclusive and exclusive bounds as part of the interface. With an inclusive retry cap, `attempts <= cap` is true when the two values match. An array index check instead uses `index < length`, because a length of zero has no valid indexes and the last index of a nonempty array is `length - 1`. Comparisons are boolean expressions, so Java requires `0 <= index && index < length` for a two-sided test.

The integral division corner case `Integer.MIN_VALUE / -1` yields `Integer.MIN_VALUE`. The positive mathematical quotient is outside the `int` range and the division operation does not throw for this pair. The corresponding remainder is zero. For ordinary nonzero divisors, `-7 / 3` is −2 and `-7 % 3` is −1.

String concatenation also uses `+`. In `1 + 2 + " events"`, the first operation is integer addition and the output is `3 events`. In `"events: " + 1 + 2`, both operations concatenate. Parentheses around `1 + 2` make the second form append the computed total.

## Mutation, grouping and evaluation order

Prefix increment changes the variable and yields the updated value. Postfix increment changes the variable and yields its previous value. For `int sequence = 4; int first = sequence++;`, `first` is 4 and `sequence` is 5. Evaluating `int second = ++sequence;` next sets both `sequence` and `second` to 6. The decrement forms follow the same old-value or new-value rule. In a standalone loop update where the result is discarded, both increment forms perform the same update. Avoid mixing these effects into arithmetic when the read/write order obscures the intent.

Precedence decides whether `base + count * cost` groups around multiplication. Associativity breaks ties among operators in the same precedence level. Subtraction associates left, so `a - b - c` means `(a - b) - c`. Assignment associates right. For example, given previously declared compatible variables, `left = right = 7;` assigns `right` first and then uses the assignment result for `left`. Such a chain does not declare the variables on its right. Multiplication, division and remainder share a precedence level. Addition and subtraction also share a level. Evaluation order is separate. Java evaluates a binary expression's left operand before its right operand, except that short-circuiting can skip the right operand entirely. In `readBase() + readCount() * readCost()`, `readBase()` is called first even though multiplication groups more tightly. C++ grouping is also distinct from sequencing. Do not assume that C++ arithmetic operands run left to right.

Simple assignment `=` stores a value in the target, while `==` compares two operands. A compound assignment such as `total += delta` evaluates its left side once and includes an implicit conversion to the left side's type. In `values[nextIndex()] += 2`, the index method runs once. Expanding by repeating `values[nextIndex()]` changes its behavior. For narrow integer types the implicit conversion can wrap. See [JLS 21 §15.7](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.7) and [§15.26.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.26.2).

## Logical guards

Unary `!` flips a boolean result. It is distinct from the integer complement `~`. `&&` evaluates the right expression only if the left is true. `||` evaluates the right expression only if the left is false. In contrast `&`, `|` and `^` on boolean operands evaluate both sides if the left completes normally. A guard can prevent an invalid operation before it happens. For example, `denominator != 0 && numerator / denominator > limit` never attempts division by zero. Moving division before the guard changes this guarantee.

```mermaid
flowchart LR
    Left["Evaluate denominator != 0"] -->|false| Reject["Return false"]
    Left -->|true| Right["Compute quotient and compare"]
    Right --> Result["Return comparison result"]
```

## Bitwise operators and shifts

On integral operands `&` intersects set bits, `|` sets a bit when either input contains it, `^` detects different bits, and unary `~` flips every bit of the promoted operand. For a 32-bit flag word, `flags & mask` extracts selected bits, `flags | mask` sets them, and `flags & ~mask` clears them. When multiple bits are in the mask, `(flags & mask) != 0` checks for any of them, while `(flags & mask) == mask` checks for all of them.

The binary operators apply this table independently at every bit position. Unary `~` needs one operand. As with arithmetic, a `byte` can promote to `int` before the operation, so `~(byte) 0` is the 32-bit value −1. If you want an eight-bit unsigned view of a result, mask with `0xff` or explicitly convert the narrowed byte with `Byte.toUnsignedInt`.

| Left bit | Right bit | AND | OR | XOR | Complement of left |
| --- | --- | --- | --- | --- | --- |
| 0 | 0 | 0 | 0 | 0 | 1 |
| 0 | 1 | 0 | 1 | 1 | 1 |
| 1 | 0 | 0 | 1 | 1 | 0 |
| 1 | 1 | 1 | 1 | 0 | 0 |

| Operator | Fill and discard behavior | Example |
| --- | --- | --- |
| `<<` | Shifts toward high bits, fills low bits with zeros | `1 << 4` is 16 |
| `>>` | Shifts toward low bits, fills high bits with the sign bit | `-8 >> 2` is −2 |
| `>>>` | Shifts toward low bits, fills high bits with zeros | `-8 >>> 2` is 1,073,741,822 |

Each shift operand undergoes unary numeric promotion independently. The promoted left type determines the result width. The effective distance uses the low five bits of the right operand for `int` or the low six for `long`. Thus `1 << 32` is 1, `1L << 32` is 4,294,967,296, and `1 << -1` uses distance 31. A runtime distance outside the desired domain should be validated. An arithmetic right shift acts like floor division by the corresponding power of two. For example, `-3 >> 1` gives −2 while `-3 / 2` gives −1. A logical right shift inserts zeros at the promoted width. An eight-bit pattern representing −128 sign-extends before `>>>`, so cast-free `((byte) -128) >>> 1` gives 2,147,483,584. To zero-fill within the original byte's unsigned interpretation, use `Byte.toUnsignedInt((byte) -128) >>> 1`, which gives 64. For an unsigned wire byte, first use `Byte.toUnsignedInt` before shifting if sign extension would affect the result. For example, `byte flags = 64;` followed by `flags << 1` produces an `int` with value 128. Only after `(byte) (flags << 1)` does it become −128. Store that −128 as a byte and shift it again. Sign extension preserves the negative value, so the next shift produces the 32-bit value −256, or `0xffffff00`. A subsequent cast to `byte` makes it zero because only the low eight bits survive. See [JLS 21 §15.19](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.19).

## Run and trace

From the directory containing [OperatorTraces.java](examples/operator-traces/OperatorTraces.java), run:

```sh
classes=$(mktemp -d)
javac --release 21 -d "$classes" OperatorTraces.java
java -cp "$classes" OperatorTraces
```

The example starts with flags 5 and adds bit 1, changing binary `0101` into `0111`. It then clears bit 0 to get `0110`, or 6, and checks that the full mask `0110` is present. The next line prints `true`. The guard with a zero divisor prints `false`. Finally `1 << 33` prints 2 after the shift distance is reduced to one. Each operation is constant time and uses constant auxiliary storage.

## Practice and interview

**Can reassociating an expression change only its readability?** It can also change its result. `12 / 3 / 2` is 2. In `12 / (3 / 2)` the inner integer division gives 1, so the result is 12. Floating-point arithmetic can also change due to rounding at different intermediate steps.

**Exercise.** A service stores three status bits. Starting with `0b1010`, set bit 0 and clear bit 3. Check whether both bits 0 and 1 remain set.

**Solution.** Set bit 0 with `| 0b0001` to obtain `1011`. Clear bit 3 with `& ~0b1000` to obtain `0011`. Compare `(flags & 0b0011)` with `0b0011`, which is true.

## Revision and references

Trace grouping, operand types, evaluation and mutation in that order. Choose logical operators for guards and bitwise operations for packed flags. Validate shift distances when the domain has an explicit width.

- Lecture 6, chapter markers checked against the Hindi transcript: [arithmetic](https://www.youtube.com/watch?v=Tdq4fmDCJH8&t=92s), [relational operators](https://www.youtube.com/watch?v=Tdq4fmDCJH8&t=1307s), [bitwise operators](https://www.youtube.com/watch?v=Tdq4fmDCJH8&t=2027s), [shifts](https://www.youtube.com/watch?v=Tdq4fmDCJH8&t=2722s), [logical operators](https://www.youtube.com/watch?v=Tdq4fmDCJH8&t=6273s), [assignment](https://www.youtube.com/watch?v=Tdq4fmDCJH8&t=7080s), [precedence](https://www.youtube.com/watch?v=Tdq4fmDCJH8&t=7361s).
- [Pinned instructor materials](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2006)
- [JLS 21 §15, expressions](https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html)
