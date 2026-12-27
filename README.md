# Java Deep Dive

A public Core Java learning and revision repository for SDE-1 interviews, backend development, low-level design and Spring Boot preparation. It assumes strong C++ and DSA fundamentals and some hands-on Java backend experience. Java 21 is the baseline.

## Contents

- [Course and references](#course-and-references)
- [Learning roadmap](#learning-roadmap)
- [Completion status](#completion-status)
- [Repository navigation](#repository-navigation)
- [Local Java setup](#local-java-setup)
- [Documentation and attribution](#documentation-and-attribution)

## Course and references

The lecture sequence follows Aditya Tandon's Core Java course on Coder Army. [YouTube playlist](https://www.youtube.com/playlist?list=PLQEaRBV9gAFsR15tNo2QLF9d2qc-c018p) · [Instructor notes and code](https://github.com/adityatandon15/Java-Full-Course)

Technical references include the [Java 21 API](https://docs.oracle.com/en/java/javase/21/docs/api/), [Java Language Specification](https://docs.oracle.com/javase/specs/jls/se21/html/index.html), [JVM Specification](https://docs.oracle.com/javase/specs/jvms/se21/html/index.html) and [OpenJDK 21 source](https://github.com/openjdk/jdk21u).

## Learning roadmap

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

See the [learning roadmap](LEARNING_ROADMAP.md) for study order and review goals.

## Completion status

Phase 0 establishes the repository, lecture inventory and documentation workflow. Module 01 notes are published, and Module 02 is in progress. Independently verified learning coverage is **8 of 57 lectures**. See [progress and verification](PROGRESS.md).

## Repository navigation

- [Modules](LEARNING_ROADMAP.md#module-index) follow the lecture sequence and index available topic notes.
- [Cheatsheets](cheatsheets/README.md), [revision](revision/README.md) and [interview questions](interview-questions/README.md) are entry points for review by topic.
- [Source tracker](SOURCE_TRACKER.md) records metadata, captions, instructor materials and review status.
- [Standards](DOCUMENTATION_STANDARDS.md), [templates](templates/README.md) and [contributing](CONTRIBUTING.md) guide authoring and validation.
- [Assets](assets/README.md) documents where to put original visual materials.

## Local Java setup

Install a JDK 21 distribution and point `JAVA_HOME` and `PATH` to it. On macOS with a registered JDK 21, run `export JAVA_HOME="$(/usr/libexec/java_home -v 21)"` and `export PATH="$JAVA_HOME/bin:$PATH"`.

```sh
java -version
javac -version
```

When examples are added, use the directory and main class documented in the topic. From that example directory, the command pattern is:

```sh
classes=$(mktemp -d)
javac --release 21 -d "$classes" ./*.java
java -cp "$classes" Main
```

Replace `Main` with the documented main class. The [contributor checks](CONTRIBUTING.md#local-checks) explain how to run all examples and their tests.

## Documentation and attribution

Learning pages use original explanations and runnable examples. They identify verified lecture material, Java SE guarantees, implementation observations and supplementary analysis. Cite verified timestamps and version-specific behavior explicitly. Link to instructor materials and honor the applicable license before redistributing third-party content. See the [documentation standards](DOCUMENTATION_STANDARDS.md#evidence-and-attribution).
