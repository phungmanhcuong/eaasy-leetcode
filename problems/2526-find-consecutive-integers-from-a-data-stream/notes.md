## The task

Numbers arrive one by one. After each, report whether the last `k` numbers all equal `value`.

## Background

**Only the current run matters.** Count how many of the latest numbers in a row equal `value`. Any other number resets it.

## Approaches

### 1. Keep how many of the latest numbers in a row equal value; consec is true once that run reaches k

**Complexity.** O(1) per call.

<!-- code: count_run -->

## The general form

*"The last k are all X": keep the length of the current run.*

- 2526 Find Consecutive Integers from a Data Stream.
- 1446 Consecutive Characters.

## Edge cases

- Fewer than `k` numbers so far (false).

## Related problems

- 1446.
