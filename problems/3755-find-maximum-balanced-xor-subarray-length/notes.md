## The task

Return the length of the longest subarray whose XOR is 0 and which has as many even numbers as odd numbers (0 if none).

## Background

**Both rules are "same value at both ends".** The XOR of a subarray is 0 when the running XOR is the same before and after it. It is balanced when the
running count (evens − odds) is the same at both ends. So remember the first index of each pair of running values; a later index with the same
pair closes a valid subarray.

## Approaches

### 1. A subarray works when its XOR is 0 and it has as many even as odd numbers; both are differences of running values, so remember the first index of each (running XOR, evens - odds) pair and measure from it

**Complexity.** O(n).

<!-- code: xor_and_balance -->

## The general form

*Longest subarray where several running values return to where they were: a map from the combined state to its first index.*

- 3755 Find Maximum Balanced XOR Subarray Length.
- 525 Contiguous Array.

## Edge cases

- No such subarray (0).

## Related problems

- 525, 3714.
