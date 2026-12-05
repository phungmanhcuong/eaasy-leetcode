## The task

All numbers are different. Can `arr` be formed by joining the `pieces` in some order (without changing the
order inside a piece)?

## Background

**Each number starts at most one piece.** So at each position of `arr`, there is only one piece that could
start there. Look it up by its first number and check it matches; then jump past it.

## Approaches

### 1. Map each piece by its first number; walk arr, find the piece that must start here, and check it matches

**Complexity.** O(n) time, O(number of pieces) space.

<!-- code: lookup_by_first -->

## The general form

*Rebuild a sequence from pieces with distinct starts: look up the piece by its first element.*

- 1640 Check Array Formation Through Concatenation.
- 1528 Shuffle String.

## Edge cases

- A piece in the wrong internal order.
- A number with no piece.

## Related problems

- 1528.
