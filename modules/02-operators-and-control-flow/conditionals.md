# Branching with if and switch

[Module 02](README.md) · [Previous: Operators](operators.md) · [Next: Loops](loops.md)

A branch selects the next statement based on the information already available. In a request handler, a malformed request should be rejected before the service evaluates routing rules intended for well-formed requests. Expressing the order directly makes both the valid paths and the error paths reviewable. Within a block, statements normally run in source order. Selection chooses a path, iteration repeats a path, and jumps such as `break` redirect control. Exceptions and `return` can also end the current path before the next statement runs.

## Ordered conditions

An `if` condition must have type `boolean` or unbox to `boolean`. A boxed `Boolean` containing `null` causes an exception at unboxing. There is no implicit integer truth value. Use `if (ready)` for a primitive boolean. An accidental assignment such as `if (ready = true)` compiles and forces the branch because the assignment expression yields the assigned value. Standalone `if` statements evaluate independently. In an `if`–`else if` chain, the first true condition wins, and the final `else` runs if none match. Put narrower priority cases first when predicates overlap.

A statement placed after an `if` runs after the branch when execution reaches it, regardless of the condition. Put mutually exclusive actions in the `if` and `else` branches. For parity, `value % 2 == 0` handles positive and negative inputs. An odd negative value can have remainder −1.

An `else` binds to the nearest unmatched `if`. Use braces around branches, especially when nesting conditions. A guard clause can replace deep nesting when there is an early result. In a bigger method, use the control flow that exposes the order of validation and side effects. Nested guards can collapse into one `&&` condition when no work occurs between them and neither branch needs its own fallback. Preserve nested structure when inner failure and outer failure mean different things.

The conditional operator chooses a value using `condition ? whenTrue : whenFalse`. Java evaluates the condition and then just the chosen operand. For example, `limit == 0 ? 0 : total / limit` avoids dividing by zero. Prefer a clear `if` for multiple sequential effects or when nesting conditional expressions makes the priority hard to see.

## Finite alternatives

A `switch` evaluates its selector once and then dispatches among case labels. For discrete keys such as a protocol operation or enum, a switch makes the mapping visible. Prefer ordered `if` predicates for ranges or checks that combine several variables. Each case can still make additional decisions using `if` or a nested switch.

| Form | Rule |
| --- | --- |
| Colon-group switch statement | Execution can continue into the next label. Use `break` to exit when fall-through is unintended. |
| Arrow-rule switch statement | Runs the selected rule without fall-through. It can perform a side effect. |
| Switch expression | Produces a result on every normal path. Use `yield` when a block computes the result. |
| Pattern matching for switch | Final in Java 21. Uses type patterns and can explicitly handle `null` with `case null`. |

Traditional constant-label switches accept `byte`, `short`, `char`, and `int` and their corresponding wrappers, as well as enums and `String`. Java 7 added string selectors and Java 14 finalized switch expressions and arrow labels. Java 21 pattern switches can use other reference selectors. Primitive `boolean`, `long`, `float`, and `double` are outside the Java 21 selector set. Duplicate constant labels are compile-time errors.

A colon label controls where execution enters the statement. Once inside, normal completion flows straight into following statements, including a later `default` group. If `case 1` prints one message and `case 2` prints another, omitting the first break can print both for input 1. Express shared handling deliberately, and use arrow rules when each branch is meant to stand alone. A default reached because no label matched identifies an unmatched selector. It does not imply an ordering boundary, because smaller, negative or unrecognized values can also be unmatched.

A classical switch with a reference selector throws on null. A `default` label alone does not handle null. Handle null before dispatch or use an explicit `case null` where supported. An enum switch expression covering all constants can omit `default`, so recompiling after an enum expansion can expose a missing branch.

At the bytecode level, `tableswitch` contains offsets for every integer from its low key to its high key. After checking the range, a VM can index the offset using the selector minus the low key. This takes constant work with a table whose size grows with the span. `lookupswitch` instead stores sorted key and offset pairs, so the encoding grows with the number of listed cases. A binary search is one implementation option, with logarithmic comparisons, but the JVMS specifies the matching result and does not prescribe that search algorithm. A chain of `n` ordinary conditions can test all `n` before finding a match, and its total cost also depends on the individual predicates. Java syntax makes no universal performance promise.

As a local Java 21 check, compiling separate integer switches over keys 20, 21, 22 and over keys 20, 1000, 9000 produced `tableswitch` and `lookupswitch` respectively in `javap -c`. The operands in that listing are bytecode targets, not Java array elements. A different compiler, lowering heuristic or input distribution can change the trade-off. See [JVMS 21 switch instructions](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-6.html#jvms-6.5.tableswitch).

In a nested colon-form switch an unlabeled `break` exits the innermost switch. Execution can then still fall through in the outer switch if the outer group reaches its next label. Use an explicit outer exit or an arrow rule to make that boundary visible.

## Run and trace

From the directory containing [BranchRouting.java](examples/branch-routing/BranchRouting.java):

```sh
classes=$(mktemp -d)
javac --release 21 -d "$classes" BranchRouting.java
java -cp "$classes" BranchRouting
```

The example prints `retry`, `ack`, and `invalid` on separate lines. A temporary service error is retryable while the retry budget remains. A completed job has a single outcome. Invalid input short-circuits the routing. Trace the function with three failed attempts to see the exclusive retry boundary.

## Practice and interview

**Why can putting `score >= 50` before `score >= 90` break an ordered classification?** Every score of at least 90 already satisfies the earlier predicate. Reverse the two checks, or express disjoint intervals if both boundaries are important.

**Exercise.** If independent conditions put a request in an audit queue and in a retry queue, should they form an `else if` chain?

**Solution.** Use independent checks if both actions may run for one request. An `else if` chain would skip retry evaluation when the audit condition is true.

## Revision and references

Test overlapping predicates, equality at boundaries and the case where none match. In a switch, distinguish a selector match from how execution exits the selected branch.

- Lecture 7, chapter markers checked against the Hindi transcript: [selection](https://www.youtube.com/watch?v=cdNhXVb5j7o&t=221s), [ordered conditions](https://www.youtube.com/watch?v=cdNhXVb5j7o&t=1580s), [switch](https://www.youtube.com/watch?v=cdNhXVb5j7o&t=2249s), [choosing a form and bytecode discussion](https://www.youtube.com/watch?v=cdNhXVb5j7o&t=3503s), [nested switch](https://www.youtube.com/watch?v=cdNhXVb5j7o&t=4633s).
- [Pinned instructor materials](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2007)
- [JLS 21 §14.9](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.9) · [JLS 21 §14.11](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html#jls-14.11) · [JEP 441](https://openjdk.org/jeps/441)
