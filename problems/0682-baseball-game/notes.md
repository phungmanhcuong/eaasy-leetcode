## The task

Process a list of operations on a record of scores: an integer adds that score; `"+"` adds the sum of the
previous two scores; `"D"` adds double the previous score; `"C"` removes the previous score. Return the sum of
the record at the end.

## Background

**"The previous valid score" is the top of a stack.** Every operation refers to the most recent entries that
are still on the record, and `C` removes the most recent one: last in, first out.

| Operation | Stack action |
|---|---|
| integer | push it |
| `+` | push (top + second from top) |
| `D` | push 2 · top |
| `C` | pop |

The answer is the sum of what remains. (A running total can be maintained alongside instead of summing at the
end.)

**Details.**

- Scores can be negative and have several digits: test for the three operator strings first and parse
  everything else as an integer; do not test "is it a digit".
- With a `Deque` in Java only the top is directly accessible: for `+`, pop one, peek, push it back; an
  `ArrayList` used as a stack gives indexed access to the last two.

This is the first step towards the stack machines of 150 (reverse Polish notation) and 224 / 227
(calculators): a stack holds the values that later operations will consume.

## Approaches

### 1. Keep the valid scores on a stack and apply each operation to its top

**Complexity.** O(n) time, O(n) space.

<!-- code: stack -->

## The general form

*Operations that refer to "the most recent surviving item": a stack.*

- 682 Baseball Game.
- 150 Evaluate Reverse Polish Notation (operators consume the top two).
- 844 Backspace String Compare, 1047 Remove All Adjacent Duplicates, 2390 Removing Stars From a String (an
  undo character).
- 71 Simplify Path (`..` pops).
- 735 Asteroid Collision (the top fights the newcomer).

## Edge cases

- `C` as the last operation, leaving an empty record (0).
- Negative scores.
- `+` right after `D` or another `+` (they are scores too).

## Related problems

- 150 Evaluate Reverse Polish Notation, 844 Backspace String Compare, 1598 Crawler Log Folder.
