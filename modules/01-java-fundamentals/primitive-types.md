# Variables, literals and primitive types

[Module 01](README.md) · [Previous: Compile and launch](compile-and-launch.md) · [Next: Numeric representation](numeric-representation.md)

## Types make values interpretable

A variable is a storage location with a compile-time type. In `int retries = 3;`, `int` supplies the type, `retries` is an identifier, and `3` is an integer literal used as the initializer. The statement ends with a terminator, and it can span more than one source line. The compiler can reject an assignment such as `retries = true;` before the program runs. A primitive variable holds its value. A variable of reference type can hold a reference to an object or `null`. For example, `String` is a class type even though Java has string literals.

Types determine operations as well as ranges. A retry counter needs exact discrete values and integer arithmetic. A measurement often needs a fraction and a wide range. A success flag should express a logical condition. Java does not let that flag silently participate in a numeric calculation.

| Type | Value model | Representative use |
| --- | --- | --- |
| `byte` | Signed 8-bit integer, −128 through 127 | Raw bytes, interpreted as unsigned when required by the protocol |
| `short` | Signed 16-bit integer, −32,768 through 32,767 | Fixed-width input fields |
| `int` | Signed 32-bit integer, −2³¹ through 2³¹−1 | Indexes and bounded counters |
| `long` | Signed 64-bit integer, −2⁶³ through 2⁶³−1 | Large counters or bounded amounts in minor units |
| `char` | Unsigned 16-bit UTF-16 code unit | Inspecting an individual UTF-16 unit |
| `float` | IEEE 754 binary32 | Approximate values from formats that use binary32 |
| `double` | IEEE 754 binary64 | General approximate numeric calculations |
| `boolean` | Two logical values | Validation or feature state |

Numeric widths define language semantics. They do not specify the layout of an object's fields or a local's native storage. For instance, many JVM operations on byte and short values use the JVM's `int` computational type. See [JLS 21 §4.2](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.2) and [JVMS 21 §2.11.1](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.11.1).

## Lexical details and initialization

Identifiers are case-sensitive and can use Java identifier characters, which include more than ASCII letters. A keyword such as `class` cannot name a variable, and the single underscore is reserved. Prefer descriptive names with conventional spellings. `int limit;` declares a local, while `int limit = 8;` also initializes it. A local must be definitely assigned before reading its value. Fields and array components receive defaults such as zero, `false` and `null`. A blank final field also has assignment requirements enforced by the compiler.

The literals `0b1010`, `0xA`, `012` and `10` all denote ten. The leading-zero form is octal, a poor choice for decimal identifiers or codes. Write `3_000_000_000L` to make the large literal a `long`. The type of the destination does not make an out-of-range decimal integer literal valid. Use `0.25f` for a `float` literal and `0.25` for a `double`. Single quotes denote one `char` code unit and double quotes denote a string. `var limit = 8;` infers the local type `int`. The variable still has a fixed static type.

The radix prefix affects the compiler's interpretation of the token. It does not change the stored value or the default decimal rendering of an integer. For example, `0b101` means five and `0b1001` means nine. The token `08` is invalid because octal digits run from zero to seven. For floating-point literals, `2.50e3` means 2.50 × 10³ and `0x1.4p3` means 1.25 × 2³. Java has decimal and hexadecimal floating-point literal grammars. Numeric separators go between digits, as in `1_024` or `2.50_0e3`. They cannot border the radix point or exponent marker.

In `System.out.println(value)`, `System` is a class name, `out` is a field name and `println` is a method name. These are identifiers supplied by the library. Reserved tokens such as `class` and `public` belong to the language grammar. `goto` and `const` are reserved even though Java defines no statements or declarations using them. See [JLS 21 §3.9–§3.10](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html#jls-3.9).

For an unsigned binary pattern of width `n`, adding all position weights gives `2^n - 1`. A signed Java integer uses half of the patterns for negative numbers, one pattern for zero, and the rest for positives. This gives the asymmetric signed range. The [representation walkthrough](numeric-representation.md) derives that range from bit weights. Floating-point range is different from precision. For example, binary32 represents the magnitude of 100 million but cannot distinguish every adjacent integer there. Its smallest positive nonzero value is subnormal.

Source comments begin with `//` or are delimited by `/*` and `*/`. They can explain a choice without changing the statement's result. Avoid describing assignment after declaration as a second Java declaration. `int attempts;` declares the name, while `attempts = 1;` assigns to it.

## Run and trace

From [the example directory](examples/primitive-values/PrimitiveValues.java):

```sh
classes=$(mktemp -d)
javac --release 21 -d "$classes" PrimitiveValues.java
java -cp "$classes" PrimitiveValues
```

The example prints `240,10000000000,65,true`. The cast to `byte` stores the low eight bits of `0xF0`, whose signed value is −16. The library's byte-to-unsigned conversion interprets those bits as 240. The `L` suffix allows the ten-billion counter literal. Casting `'A'` to `int` yields its code-unit value 65.

C++ integer models depend in part on compiler targets. If a wire format needs exactly 32 bits, a C++ reader can use `std::uint32_t` on a platform providing it. Java `int` always has 32 bits and signed semantics, with methods such as `Integer.compareUnsigned` for selected unsigned operations. Java `char` represents a UTF-16 code unit and cannot model every Unicode code point as a single value. ASCII occupies code points 0–127, which need seven bits. For example, `'A'` is 65 and `'a'` is 97. Printing a `char` uses character output, while printing its value cast to `int` produces a number. That difference comes from the selected overload and output encoding. Reading a stored `char` does not require a character-name table lookup.

Widening a finite `float` to `double` preserves the already-rounded value. It cannot restore the intended decimal value. Choose `float` when a format, memory budget or error analysis calls for it. Benchmark the actual workload if speed matters. For exact decimal currency, use validated minor units or decimal arithmetic.

## Interview and practice

**Why does a field silently contain zero while reading an unassigned local fails to compile?** Fields are initialized to specified defaults during allocation or preparation. The compiler separately enforces definite assignment for a local read, which can reveal a missing branch.

**Exercise.** Choose types for a four-billion event counter, a mandatory success flag and a protocol field containing unsigned bytes.

**Solution.** Use a `long` for the counter, `boolean` for the flag and a `byte[]` for the raw field. Convert a byte to an unsigned `int` when its protocol meaning is 0–255. A four-billion counter exceeds the maximum Java `int`.

## Revision and references

Remember the default types of numeric literals, the distinction between declarations and initialization, and the difference between a UTF-16 unit and a code point.

- Lecture 3, chapter markers checked against the Hindi transcript: [identifiers](https://www.youtube.com/watch?v=NtmULLvsABc&t=392s), [primitive types](https://www.youtube.com/watch?v=NtmULLvsABc&t=595s), [integer ranges](https://www.youtube.com/watch?v=NtmULLvsABc&t=1235s), [characters](https://www.youtube.com/watch?v=NtmULLvsABc&t=2130s), [literals](https://www.youtube.com/watch?v=NtmULLvsABc&t=2654s), [declarations](https://www.youtube.com/watch?v=NtmULLvsABc&t=3641s).
- [Pinned instructor materials](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2003)
- [JLS 21 §3](https://docs.oracle.com/javase/specs/jls/se21/html/jls-3.html) · [JLS 21 §4.12](https://docs.oracle.com/javase/specs/jls/se21/html/jls-4.html#jls-4.12) · [JLS 21 §16](https://docs.oracle.com/javase/specs/jls/se21/html/jls-16.html)
