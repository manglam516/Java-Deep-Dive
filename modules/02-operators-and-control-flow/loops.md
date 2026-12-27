# Loops, jumps and termination

[Module 02](README.md) · [Previous: Conditionals](conditionals.md)

A loop repeatedly applies a rule while its continuation condition holds. Choose an invariant that remains true at the beginning of each iteration and a progress measure that eventually makes the condition false. For a batch scan, the invariant may be that all records before the current index have been considered. The remaining record count decreases whenever the index advances.

## Choose the loop by its control flow

| Form | Evaluation order | Typical use |
| --- | --- | --- |
| `while (condition)` | Test before every iteration | Continue while work is available |
| `do { ... } while (condition);` | Execute before the first test | Attempt a step at least once |
| `for (init; condition; update)` | Initialize once, test, execute, update, repeat | Count a bounded range |
| Enhanced `for` | Traverse an array or iterable | Read elements when position is irrelevant |

A loop can be bounded by a known count or by a changing condition such as the availability of work. In a countdown from 10, a decreasing counter needs a continuation test such as `remaining >= 1`. Testing `remaining <= 1` would skip the body at the starting value. Keep the progress update and its condition easy to match when reading the code.

A postfix increment in a condition uses the old value for the comparison and updates the variable before entry to the body. With `int position = 1`, a `while (position++ <= 3)` body observes 2, 3 and 4. The failing test increments once more, leaving 5. Separating mutation from a condition makes off-by-one behavior easier to spot. Braces ensure that both the work and its progress update are part of the same loop body.

A basic `for` can omit any header component. An omitted condition makes the loop unconditional. The body can still exit using a jump or an exception. An empty loop whose test never changes can run forever without using increasing amounts of memory. Diagnose a stuck loop by looking at the condition, progress update and exit paths. Continuous allocation or output can cause separate resource problems.

A basic `for` can declare several counters of the same type and run several update expressions, ordered left to right. With `for (int left = 0, right = 6; left < right; left++, right -= 2)`, the body sees (0, 6) and (1, 4), then (2, 2) fails the test. The middle slot holds one boolean expression. Use `&&` or `||` to combine tests rather than commas. If a condition is initially false, a `while` or basic `for` executes its body zero times. A `do`–`while` executes its body once before reaching that same condition.

```mermaid
flowchart TD
    Init["Initialize counter"] --> Test{"Is work left?"}
    Test -->|yes| Body["Process current item"]
    Body --> Update["Advance counter"]
    Update --> Test
    Test -->|no| Exit["Continue after loop"]
    Body -->|continue| Update
    Body -->|break| Exit
```

The diagram shows a basic `for` loop. Its `continue` goes through the update before retesting. In a `while` loop, it goes directly to the test, so code that increments a counter late in the body can accidentally skip the increment. An unlabeled `break` exits the nearest loop or switch statement, while an unlabeled `continue` targets the nearest loop. A labeled `break` can exit an enclosing labeled statement, and a labeled `continue` must name an enclosing loop. Prefer a helper method that returns a result when the jump would otherwise hide the method's purpose.

## Bounds, scope and overflow

For indexes starting at zero, `index < size` is the usual exclusive condition. If `size` is zero, no indexes are visited. If a variable is declared in the `for` initializer, its scope includes the condition, update and body. A variable declared in a block stays local to that block. A separate inner variable with the same name as an enclosing local is generally a compile-time error in Java, unlike common C++ block shadowing.

The type of the counter matters. A `byte` increment wraps after 127, so `for (byte i = 0; i < 128; i++)` cannot terminate via this condition. Every possible `byte` value satisfies it. Choose an `int` counter and narrow only when a stored value requires it. A counting loop over every nonnegative `int` also needs care at its upper boundary. Incrementing `Integer.MAX_VALUE` wraps, so a loop with `i <= Integer.MAX_VALUE` never exits via comparison.

## Run and trace

From the directory containing [LoopBudget.java](examples/loop-budget/LoopBudget.java):

```sh
classes=$(mktemp -d)
javac --release 21 -d "$classes" LoopBudget.java
java -cp "$classes" LoopBudget
```

The example prints 2. The scheduler skips disabled jobs, stops after accepting two enabled jobs, and never inspects the remaining queue entries. The invariant is that the accepted count equals the number of enabled jobs selected so far and cannot exceed the requested nonnegative budget. Time is proportional to the number inspected and is O(n) in the worst case. Auxiliary space is O(1). A triangular nested scan with bounds `0 <= j < i < n` performs `n(n−1)/2` body executions and is Θ(n²) if the body is constant time.

## Practice and interview

**What makes a `continue` inside a `while` loop risky?** It can bypass the progress update. Move the update into the matching `for` header where suitable, or explicitly arrange that every continuing path advances.

**Exercise.** For a loop that processes items with indexes 0 through 4, design a test that would reveal changing the bound from `index < size` to `index <= size`.

**Solution.** Supply a five-element array. Accessing index 5 throws. Also test an empty array, which should perform zero accesses and would fail immediately with an inclusive bound.

## Revision and references

Before running a loop, identify its first state, last valid state, update, and every exit. Count nested iterations from their actual dependent bounds.

- Lecture 8, chapter markers checked against the Hindi transcript: [pre-test loop](https://www.youtube.com/watch?v=d6hNDJrj1bw&t=302s), [post-test loop](https://www.youtube.com/watch?v=d6hNDJrj1bw&t=856s), [for loop](https://www.youtube.com/watch?v=d6hNDJrj1bw&t=1348s), [counter promotion](https://www.youtube.com/watch?v=d6hNDJrj1bw&t=2579s), [nested loops](https://www.youtube.com/watch?v=d6hNDJrj1bw&t=2699s), [jumps](https://www.youtube.com/watch?v=d6hNDJrj1bw&t=3503s), [labeled exits](https://www.youtube.com/watch?v=d6hNDJrj1bw&t=4747s).
- [Pinned instructor materials](https://github.com/adityatandon15/Java-Full-Course/tree/be56708ae3824505662e14a6dce13662b26db070/Lecture%2008)
- [JLS 21 §14, statements](https://docs.oracle.com/javase/specs/jls/se21/html/jls-14.html)

## Additional worked examples

**Nested output.** To draw a right-aligned meter with three rows of one, two, and three marks, first write the width invariant. On row `r`, emit `3 - r` spaces, then `r` marks, then one line terminator. The outer loop advances the row. The two inner loops determine its contents. With width `n` and `n` rows, the output has exactly `n²` marks and spaces combined, plus line terminators. Using a nested loop with a fixed width for both spaces and marks would violate the width invariant.

**Stop at the first divisor.** Reject values below 2 before testing primality. Try divisors beginning at 2 and return false as soon as one divides the candidate without a remainder. Stop after `divisor <= candidate / divisor`. This is equivalent to testing through the square root for positive operands, and it avoids overflow from multiplying the divisor by itself. Any composite has at least one factor at or below its square root. If no divisor is found, return true. This performs O(√n) trial divisions in the worst case for a positive candidate `n` and uses O(1) auxiliary space. The lecture's linear scan demonstrates early exit, while the square-root bound is a supplementary refinement.
