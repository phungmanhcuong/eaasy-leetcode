## The task

Return the length of the longest subsequence whose XOR is not 0 (0 if there is none).

## Background

**At most one number needs to go.** If the XOR of all numbers is not 0, keep everything. If it is 0, removing any non-zero number `v` leaves XOR `v`,
which is not 0. If every number is 0, no subsequence works.

## Approaches

### 1. If the XOR of everything is not 0, take everything; otherwise dropping one non-zero number makes the XOR non-zero; if all numbers are 0, nothing works

**Complexity.** O(n).

<!-- code: drop_at_most_one -->

## The general form

*"Longest subset avoiding one bad total": check the whole set, then removing one item.*

- 3702 Longest Subsequence With Non-Zero Bitwise XOR.
- 1004 Max Consecutive Ones III.

## Edge cases

- All zeros (0).

## Related problems

- 3681.
