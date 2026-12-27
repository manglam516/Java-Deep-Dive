# Learning roadmap

[Home](README.md) · [Progress](PROGRESS.md) · [Lecture inventory](SOURCE_TRACKER.md)

## Study order

1. Work through modules 01–03 to calibrate tooling and language semantics against your C++ experience.
2. Use modules 04–07 to prepare for LLD discussions about object ownership, contracts, immutability and type-safe APIs.
3. Use modules 08–10 to practice data-structure choices, stream pipelines and backend error handling.
4. Read modules 11–12 in order. Practice explaining runtime behavior, concurrency guarantees and executor choices in an interview.

For each module, explain the guarantees aloud, reproduce an example under Java 21 and justify an API or implementation choice with a counterexample. Revisit that decision during revision.

## Module index

| Module | Lectures | Planned scope |
| --- | --- | --- |
| [01. Java Fundamentals](modules/01-java-fundamentals/README.md) | 1–5 | Java tooling, runtime terminology, primitive types, numeric representation and conversions. |
| [02. Operators and Control Flow](modules/02-operators-and-control-flow/README.md) | 6–8 | Operators, branching, loops and jump statements. |
| [03. Arrays and Functions](modules/03-arrays-and-functions/README.md) | 9–11 | Arrays, indexed memory access, methods, overloading and recursion. |
| [04. Object-Oriented Programming](modules/04-object-oriented-programming/README.md) | 12–18 | Objects, constructors, copying, member modifiers, packages, inheritance, polymorphism, abstraction and boxing. |
| [05. Advanced Classes, I/O and Interfaces](modules/05-advanced-classes-io-and-interfaces/README.md) | 19–24 | Nested classes, input APIs, immutability, Object contracts, enums and interface design. |
| [06. Strings](modules/06-strings/README.md) | 25–26 | String identity and content, pooling, core APIs and mutable builders. |
| [07. Generics and Wildcards](modules/07-generics-and-wildcards/README.md) | 27–28 | Generic types and methods, bounds, wildcards and erasure. |
| [08. Collections Framework](modules/08-collections-framework/README.md) | 29–36 | Collection hierarchy, iteration, lists, maps, sets, queues and ordering. |
| [09. Functional Programming](modules/09-functional-programming/README.md) | 37–42 | Lambdas, method references, composition, streams, Optional and parallel pipelines. |
| [10. Exception Handling](modules/10-exception-handling/README.md) | 43–44 | Exception hierarchy, propagation, handling, declarations and custom exceptions. |
| [11. JVM and Memory Management](modules/11-jvm-and-memory-management/README.md) | 45–46 | JVM runtime data areas, heap reachability and garbage collection. |
| [12. Multithreading and Concurrency](modules/12-multithreading-and-concurrency/README.md) | 47–57 | Threads, visibility, synchronization, coordination, locks, atomics, executors, futures and virtual threads. |
