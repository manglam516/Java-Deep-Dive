# Java fundamentals revision

[Module 01](../modules/01-java-fundamentals/README.md) · [Revision index](README.md) · [Interview practice](../interview-questions/java-fundamentals.md)

| Recall prompt | Answer |
| --- | --- |
| What travels across operating systems? | Compatible class files, dependencies and resources. JVM builds remain platform-specific. |
| Which command should you inspect for a runtime mismatch? | Verify both `java -version` and `javac -version`. `javap -verbose` reveals the actual class-file version. |
| When does a long destination prevent overflow? | Widen an operand before the operation. A wide destination receives the completed expression. |
| What does `char` encode? | One unsigned UTF-16 code unit. A supplementary code point uses two units. |
| What is the signed value of eight-bit `11111111`? | −1. Its unsigned interpretation is 255. |
| Why can 0.1 appear exact when printed? | Decimal conversion can return the shortest string that rounds back to the stored binary value. |
| Which narrowing saturates first? | Floating point to integral types. A byte destination then narrows from the intermediate integer. |
| Does an implicit widening preserve precision? | Integral widening does. Widening to a floating-point type can round. |

Trace a value from literal to expression to assignment when debugging numeric behavior. For a wrong value, check the operation's type before checking the destination. Read the [conversion walkthrough](../modules/01-java-fundamentals/numeric-conversions.md).
