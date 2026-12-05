## The task

For each index, count the later numbers whose parity (odd or even) is different from its own.

## Background

**Count from the right.** Keep how many odd and even numbers lie to the right. Each index reads the count of the other parity, then adds itself.

## Approaches

### 1. Walk from the right, counting the odd and even numbers seen; each index's score is the count of the other parity

**Complexity.** O(n).

<!-- code: count_from_right -->

## The general form

*"How many later items have property X": counts from the right.*

- 3917 Count Indices With Opposite Parity.
- 1365 How Many Numbers Are Smaller Than the Current Number.

## Edge cases

- One number (0).

## Related problems

- 1365.
