# Compile and launch a Java program

[Module 01](README.md) · [Previous: Java ecosystem](java-platform.md) · [Next: Primitive types](primitive-types.md)

## Toolchain responsibilities

A JDK is a development distribution. It supplies tools such as `javac`, `java`, `javap` and the runtime components. A JRE denotes the environment used to run an application, including the VM and libraries. A standalone product named JRE is a distribution decision. Modern applications can depend on an installed JDK or ship a runtime image built with `jlink`.

The compiler is a development tool. An already compiled program needs a compatible runtime plus its application dependencies. Libraries implement calls such as console and file I/O, while the VM executes classes and manages runtime state. Java imports change how names are resolved in source. They do not paste in declarations as a C++ preprocessor include can, or install missing runtime libraries.

Java SE describes the language, VM and core library platform used here. Java ME targets constrained environments. The enterprise specifications historically called Java EE now continue as Jakarta EE. Spring Boot applications run on Java SE with additional libraries and can use Jakarta APIs.

```mermaid
flowchart TD
    Source["Read source and check names and types"] --> Class["Emit class file with bytecode and metadata"]
    Class --> Load["Launch and load initial class"]
    Load --> Link["Verify and prepare, with resolution as needed"]
    Link --> Init["Initialize class"]
    Init --> Main["Invoke application entry point"]
```

At startup the runtime creates and links the initial class, initializes it, then invokes `main`. Loading obtains a definition. Verification checks class-file constraints. Preparation allocates and sets default values for static fields. Initialization runs class initialization, such as explicit static field setup. Resolution turns symbolic references into runtime entities and may occur lazily. See [JVMS 21 §5](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-5.html).

## Compilation, interpretation and JIT

Compilation translates from one representation to another. `javac` compiles Java source to class files ahead of execution. An interpreter executes JVM instructions using runtime machinery. It need not translate one source line at a time. One line can generate several instructions, and some source lines generate none. A just-in-time (JIT) compiler can compile selected code paths into native machine code during execution. HotSpot can collect runtime profiles and change its optimization choices as the application runs. These are implementation strategies. The class-file format can be implemented without a JIT.

This distinction explains why microbenchmarks need warmup and an appropriate harness. A launch that runs a method once includes startup and class initialization, while a long-lived service can repeatedly execute optimized code. GC is also a runtime responsibility. It reclaims eligible objects and does not by itself close external resources on a schedule useful to the application.

## Run and inspect

From the [example directory](examples/launch/LaunchDemo.java), run:

```sh
classes=$(mktemp -d)
javac --release 21 -d "$classes" LaunchDemo.java
java -cp "$classes" LaunchDemo worker-7
javap -classpath "$classes" -c LaunchDemo
```

Expected first program output is `worker ready: worker-7`. The `public static void main(String[] args)` declaration is the conventional Java 21 non-preview entry point. `static` lets the launcher invoke it without constructing an instance. The class name is the launch target. Tokens after that name are program arguments and do not include the executable or class name.

The compiler emits a class containing method descriptors, symbols and bytecode. The launcher searches the selected class path, loads the class and starts the method. `main` obtains the label from the argument array, calls `message`, and sends the result to the standard output stream. With no arguments, the label falls back to `local`. The example uses one argument read and a concatenation whose output length grows with the chosen label.

A class-file viewer in an IDE may decompile the bytes and display reconstructed Java. `javap -c` disassembles to JVM instructions instead. A decompiler cannot reliably recover source artifacts such as comments or formatting. The binary name comes from the class declaration. A source file can produce multiple class files and a class-mode invocation uses the binary name without a `.class` suffix.

Source-file mode, such as `java LaunchDemo.java worker-7`, is convenient for single-file exploration. Use the explicit compilation path for bytecode inspection and reproducible build artifacts. For a C++ developer, an explicit class path resembles configuring dependency lookup, but it supplies class definitions at runtime. A C++ program's native linker typically performs much of its symbol resolution before launch, with dynamic libraries resolved separately. Startup time and steady-state throughput are distinct measurements. They depend on the workload, configuration, implementation and measurement setup.

## Debugging and practice

**Why did compilation succeed while the launch failed?** The compiler could resolve names from its own inputs. The launcher may use another working directory, class path or runtime version. Confirm the class path contains the root directory of the generated class or package.

**Exercise.** Run the example with zero arguments and then with `"worker east"`. Predict both outputs.

**Solution.** Zero arguments prints `worker ready: local`. Quoting keeps the second invocation's two words in one argument, yielding `worker ready: worker east`.

## Revision and references

Distinguish compiler, launcher, JVM and standard libraries. Verify which JDK each command resolves to. Use `javap -verbose` if you need the class-file version.

- Lecture 2, chapter markers checked against the Hindi transcript: [JVM](https://www.youtube.com/watch?v=pdS8_smlsXA&t=305s), [compiler and interpreter](https://www.youtube.com/watch?v=pdS8_smlsXA&t=495s), [JRE](https://www.youtube.com/watch?v=pdS8_smlsXA&t=1403s), [JDK](https://www.youtube.com/watch?v=pdS8_smlsXA&t=1587s), [first program](https://www.youtube.com/watch?v=pdS8_smlsXA&t=2012s), [class-file viewer demonstration](https://www.youtube.com/watch?v=pdS8_smlsXA&t=2335s).
- [Pinned instructor notes](https://github.com/adityatandon15/Java-Full-Course/blob/be56708ae3824505662e14a6dce13662b26db070/Lecture%2002/notes.pdf)
- [Java 21 launcher](https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html) · [Java 21 compiler](https://docs.oracle.com/en/java/javase/21/docs/specs/man/javac.html) · [Java 21 jlink](https://docs.oracle.com/en/java/javase/21/docs/specs/man/jlink.html)
