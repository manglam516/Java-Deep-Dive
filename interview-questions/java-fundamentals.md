# Java fundamentals interview questions

[Module 01](../modules/01-java-fundamentals/README.md) · [Interview index](README.md) · [Quick revision](../revision/java-fundamentals.md)

## Platform and deployment

**A teammate says a Java 21 artifact will run on any JVM. How would you qualify that?**

Check the class-file version and the APIs and libraries the artifact expects. A compatible JVM can still fail when code loads a missing or incompatible native library. Investigate architecture, library loading, resource permissions and platform-dependent configuration separately from class loading. See [Java ecosystem and portability](../modules/01-java-fundamentals/java-platform.md).

**Follow-up.** How can you build against older Java SE APIs from a later JDK? Set `javac --release` to the supported target version and test on that runtime. A third-party dependency may still target a later version.

## Numeric debugging

**Why can a service get a negative number from the product of two positive `int` values?**

Both operands are `int`, so the operation produces an `int`. If the mathematical product exceeds its range, Java keeps the low 32 bits. Choose `(long) left * right` for an exact product of two arbitrary `int` values. Choose checked arithmetic when the product must fit an existing `int` contract. See [Numeric conversions](../modules/01-java-fundamentals/numeric-conversions.md).

**Follow-up.** If the same field stores a currency amount in major units, would switching to `double` fix the domain problem? It extends the magnitude range, but common decimal fractions still round in binary. Choose a suitable decimal representation and define rounding at business boundaries.
