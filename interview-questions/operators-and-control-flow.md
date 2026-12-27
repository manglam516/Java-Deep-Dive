# Operators and control flow interview questions

[Module 02](../modules/02-operators-and-control-flow/README.md) · [Interview index](README.md)

**Trace an update.** What is the value of `byte retries = 127; retries += 1;`? It is −128. The addition operates on promoted values and the compound assignment narrows the result. In `retries = retries + 1`, that implicit narrowing is absent. See [Operators](../modules/02-operators-and-control-flow/operators.md).

**Choose a dispatch form.** When can a switch replace a chain of conditions? If the choice is discrete and derived from a single selector, switch is often the clearer mapping. An ordered chain is better when overlapping ranges or business rules depend on several fields. How the JVM dispatches a particular compiled switch depends on its encoding and implementation. See [Conditionals](../modules/02-operators-and-control-flow/conditionals.md).

**Debug an unbounded scan.** A `while` loop advances an index at the end of the body and skips missing entries with `continue`. What happens when the first item is missing? It repeatedly tests the same item because the progress update was bypassed. Move the iteration update into a basic `for` header where appropriate. See [Loops](../modules/02-operators-and-control-flow/loops.md).
