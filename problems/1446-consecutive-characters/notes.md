## The task

Return the length of the longest block of one repeated letter in the string.

## Background

**Count the current run.** If a letter equals the one before it, the run grows; otherwise a new run starts
at 1. Keep the largest run seen.

## Approaches

### 1. Walk the string, counting the current run of equal letters; keep the longest

**Complexity.** O(n) time, O(1) space.

<!-- code: count_runs -->

## The general form

*Longest run of equal items: one counter that resets.*

- 1446 Consecutive Characters.
- 485 Max Consecutive Ones.

## Edge cases

- One letter.
- The longest run at the end.

## Related problems

- 485.
