## The task

Repeatedly remove any **`k` adjacent equal letters** from the string until none remain. Return the final
string (it is unique).

## Background

**The generalisation of [problem 1047](../1047-remove-all-adjacent-duplicates-in-string/README.md)
(k = 2).** Removals cascade: deleting a group can bring two runs of the same letter together
(`abbbaa → aaa → ""`). A stack processes the string left to right and handles cascades for free.

**Store runs, not single letters.** Each stack entry is `(letter, run length)`:

- the new letter equals the top's letter → increase its count; if the count reaches `k`, pop the entry;
- otherwise push `(letter, 1)`.

After a pop, the new top is the run that has just become adjacent to the incoming text: the next equal
letter extends it, which is exactly the cascade.

**Cost.** Each character is processed once; counts never exceed `k − 1` on the stack: O(n) time and space.
Rescanning the string after every removal would be O(n² / k).

**Result.** Expand the remaining runs.

**Variants of the cancellation stack**: 1047 (pairs), 1544 (opposite cases), 2390 (stars), 735 (asteroids:
the comparison decides who survives), 1717.

## Approaches

### 1. Stack of (character, run length): extend the top run or push a new one; a run that reaches k disappears

**Complexity.** O(n) time, O(n) space.

<!-- code: stack_of_counts -->

## The general form

See [problem 1003](../1003-check-if-word-is-valid-after-substitutions/README.md): reduce a string by
cancelling a local pattern with a stack.

- 1209 Remove All Adjacent Duplicates in String II (groups of k).
- 1047 Remove All Adjacent Duplicates In String (pairs).
- 1544 Make The String Great, 2390 Removing Stars From a String.
- 735 Asteroid Collision.

## Edge cases

- A run longer than `k` (only full groups vanish; the remainder stays).
- Cascades that merge runs separated by a removed group.
- Everything removed (empty string).
- `k` larger than any run (unchanged).

## Related problems

- 1047, 1544, 20 Valid Parentheses.
