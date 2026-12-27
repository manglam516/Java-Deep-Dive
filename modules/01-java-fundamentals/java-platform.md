# Java ecosystem and portability

[Module 01](README.md) · [Next: Compile and launch](compile-and-launch.md)

## Why a virtual machine?

A service team wants to build one artifact for development on a laptop and deployment on a Linux server. A native executable normally targets an instruction set, object format, operating system ABI and runtime dependencies. An x86-64 executable cannot be used directly as an AArch64 executable. Java moves much of this platform-specific work into the runtime. The compiler targets a common class-file format and its JVM instruction set. Each platform supplies a JVM that implements that contract.

The portability unit matters. Source can be portable without a portable native binary. C++ source built against standard facilities can be recompiled for other targets, or delivered as a WebAssembly module with a matching runtime and imports. A Java class file can travel unchanged between compatible Java runtimes. A runtime built for Linux AArch64 still needs different native code from one built for Windows x86-64.

The instruction set architecture (ISA) specifies what instructions a processor exposes and how they behave. Even with the same ISA, two operating systems can expect different executable formats, calling conventions and system APIs. Printing a line illustrates both boundaries. A compiled native program uses instructions for the CPU and an operating-system-facing path for the write. A Java program calls the standard library, and the platform's runtime and library provide the operating-system-facing implementation.

```mermaid
flowchart LR
    Source["Java source"] --> Compiler["javac"]
    Compiler --> Artifact["Class files and resources"]
    Artifact --> Linux["Linux AArch64 JVM"]
    Artifact --> Windows["Windows x86-64 JVM"]
```

## Where the boundary is

- **Java language** defines source-level types, expressions and semantics.
- **JVM** defines execution of class files, including bytecode, symbolic references and verification. Other languages can target this format.
- **Java SE APIs** define library contracts, including collections and I/O. Class files can depend on additional libraries that must also be deployed.
- **A JVM implementation** maps the JVM instruction set onto a real machine. HotSpot can interpret methods and compile hot code to native instructions. The specification leaves optimization strategy to the implementation.

A bytecode instruction such as integer addition has defined JVM behavior. The machine instruction that ultimately implements it may differ by architecture, or an optimizer may fold the addition away. Verification checks structural and type constraints on code. Application authorization, dependency trust and input validation are separate responsibilities.

A class file is binary too. Its instructions target the JVM rather than a physical processor ISA, and the file also stores information such as its version, symbolic references and method definitions. A JVM can execute an instruction with an interpreter or compile a region to native code in memory. It does not have to produce a separate native executable before starting the program. In native C++ builds, library code may be linked into the executable or loaded from a shared library. The operating-system dependency exists in either case.

Two processors can implement the same ISA with different internal circuitry. Portability depends on the exposed instruction and platform contracts. The number or physical arrangement of transistors does not by itself determine whether a binary runs.

## Simplicity and safety trade-offs

Java removes general pointer arithmetic and uses garbage collection to manage ordinary object memory. It retains references, explicit resource lifetimes for files and sockets, and the possibility of keeping unwanted objects alive by retaining references. A class extends one direct superclass and may implement multiple interfaces. This avoids inheriting instance state from multiple superclass paths while retaining several type contracts. C++ supports lower-level control and deterministic destruction through RAII, which can be valuable when an application needs to tie resource cleanup to scope.

Lecture 1 contrasts server-side servlets with historical browser applets to show that portability and permissions are separate concerns. A servlet runs on the server and handles requests. An applet ran on a client with a compatible browser plug-in and Java runtime. Treat that as historical context. Modern Java service isolation belongs at application, process, operating-system or container boundaries. The class-file verifier checks JVM constraints. A class passing verification can still perform powerful actions through APIs available to its process.

## Portability dry run

1. Compile a Java 21 service's pure Java classes. A standard Java 21 class file uses major version 65.
2. Deploy those classes and dependencies on compatible operating systems with a Java 21 runtime.
3. Run the same JVM-level calls. Results governed by language and library contracts agree for the same inputs.
4. Compare external observations separately. Filesystem permission models, line separators, available fonts, scheduling, locale and native libraries can differ. A runtime too old for the class-file version can reject it before the application begins.

Use portability to reduce build variants. Test deployment behavior on production-like platforms anyway. Treat assumptions about paths, time zones and default locales as application decisions. Specify a charset and locale at a service boundary when the protocol calls for them. For an application already tied to a native library, package and test that library per platform as well.

## Inspect the artifact

Compile the [launch example](compile-and-launch.md#run-and-inspect) with Java 21 and run `javap -verbose -classpath "$classes" LaunchDemo` using the output directory from that example. The header reports major version 65. The output also shows the constant pool and JVM instructions. Inspect `main` for the symbolic call to `message` and the call to `PrintStream.println`. These are clues about the runtime dependencies of the artifact. This exercise inspects one build and does not require a second operating system.

## Interview and practice

**Why can the same artifact run on two CPUs while each CPU still needs its own JVM build?** The artifact contains instructions for an abstract machine. The runtime provides the implementation on the actual CPU and operating system.

**Exercise.** A service starts on Linux and fails on a second host when it calls a vendor library. Its Java classes load on both hosts. What would you check first?

**Solution.** Determine whether the dependency is a class, an operating system resource or a native library. If it is a native library, check its presence, architecture and loader dependencies. Successful loading of the Java service classes establishes class-file compatibility for those classes and says little about a later native load.

## Revision and references

Remember the three boundaries: source semantics, portable class-file contracts and platform-specific runtime integration.

- Lecture 1, chapter markers checked against the Hindi transcript: [portability motivation](https://www.youtube.com/watch?v=LBqE4YOvhyc&t=326s), [platform instruction sets](https://www.youtube.com/watch?v=LBqE4YOvhyc&t=1405s), [bytecode and JVM](https://www.youtube.com/watch?v=LBqE4YOvhyc&t=1792s), [language simplifications](https://www.youtube.com/watch?v=LBqE4YOvhyc&t=2740s), [historical security discussion](https://www.youtube.com/watch?v=LBqE4YOvhyc&t=2844s), [portable targets for other languages](https://www.youtube.com/watch?v=LBqE4YOvhyc&t=3308s).
- [Pinned instructor notes](https://github.com/adityatandon15/Java-Full-Course/blob/be56708ae3824505662e14a6dce13662b26db070/Lecture%2001/notes.pdf)
- [JVMS 21 class-file format](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-4.html)
- [JVMS 21 verification](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-5.html#jvms-5.4.1) · [JEP 398, applet API deprecation](https://openjdk.org/jeps/398)
