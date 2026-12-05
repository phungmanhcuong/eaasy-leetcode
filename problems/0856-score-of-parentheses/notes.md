## The task

Score a balanced bracket string: `()` scores 1; `AB` scores `A + B`; `(A)` scores `2 · A`.

## Background

**The rules are a recursive evaluation.** A balanced string is a concatenation of groups, and each group is
`()` or `(` inner `)`. Three implementations of the same recursion:

**1. A stack of partial scores.** Keep one running total per currently open level.

- `(`: push 0 (the score inside the new group so far);
- `)`: pop the inner total `v`; the finished group is worth `max(2v, 1)` (1 if the inside was empty); add it
  to the level below.

The bottom entry ends up holding the answer. This "one accumulator per nesting level" stack is the pattern of
394 (decode string), 726 (atoms), 224 (calculator).

**2. Count the cores.** Expand the rules: doubling distributes over the sum, so the total is a sum over the
**innermost pairs `()`**, each multiplied by 2 for every pair that encloses it:

```text
score = Σ over every "()" of  2^(number of enclosing pairs)
```

Scan with a depth counter; whenever `)` directly follows `(`, add `2^depth` (depth after closing). O(1) memory
and no stack: the structure never has to be built.

**3. Divide and conquer.** Split at the positions where the balance returns to 0; a single group `( inner )`
scores twice its inside. Clear, with O(n²) worst case from repeated scanning.

**The lesson.** Formulation 2 comes from asking *"what does each elementary piece contribute to the final
value?"* (a contribution argument), the same shift of viewpoint as in 828 or 907.

## Approaches

### 1. Stack with one running score per open bracket; a closing bracket folds the inner score into the outer one

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: stack_of_scores -->

### 2. Every '()' contributes 2^depth; add these up

**Complexity.** O(n) time, O(1) space.

**Choose it when** the contribution argument can be explained.

<!-- code: count_cores_by_depth -->

## The general form

See [problem 761](../0761-special-binary-string/README.md): decompose a balanced sequence into groups.

- 856 Score of Parentheses.
- 394 Decode String, 726 Number of Atoms (nested groups with multipliers).
- 1111 Maximum Nesting Depth of Two Valid Parentheses Strings, 1614 Maximum Nesting Depth.
- 1021 Remove Outermost Parentheses.
- 32 Longest Valid Parentheses.

## Edge cases

- A single pair.
- Only concatenation (`()()`), only nesting (`((()))`).
- Several groups inside one pair.

## Related problems

- 394 Decode String, 1614 Maximum Nesting Depth of the Parentheses, 1021, 20 Valid Parentheses.
