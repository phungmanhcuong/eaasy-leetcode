## The task

Same rules as [problem 3612](../3612-process-string-with-special-operations-i/README.md), but `s` can have 10⁵ characters and the result can be far
too long to build. Return the letter at position `k` of the final result, or `.` if the result is shorter.

## Background

**Lengths are easy.** Record the length after every step: a letter adds 1, `*` removes 1 (not below 0), `#` doubles, `%` keeps it.

**Walk backwards with the position.** Starting from position `k` in the final result, undo the steps from the last to the first:

- `#`: the second half is a copy of the first, so a position in the second half moves back by the old length;
- `%`: a reversal mirrors the position;
- `*`: it only removed the last letter, which is past our position, so nothing changes;
- a letter added at exactly our position is the answer.

## Approaches

### 1. Record the result's length after every step (it may be huge, so never build it); then walk the steps backwards, moving the asked position to where that letter came from: a copy maps the second half onto the first, a reversal mirrors the position, and the step that added a letter at that exact position gives the answer

**Complexity.** O(n).

<!-- code: walk_back_index -->

## The general form

*The k-th character of a huge string built by commands: keep lengths only, then trace the position back through the commands.*

- 3614 Process String with Special Operations II.
- 880 Decoded String at Index.

## Edge cases

- `k` past the end (`.`).

## Related problems

- 3612, 880.
