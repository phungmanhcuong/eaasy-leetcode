## The task

Count the pairs `i < j` with `low ≤ nums[i] XOR nums[j] ≤ high`.

## Background

**Turn a range into two "below" counts.** Pairs with XOR in `[low, high]` = pairs with XOR `< high + 1` minus
pairs with XOR `< low`.

**Counting pairs with XOR below a limit: a bit trie.** Insert the numbers one by one. For a new number `x`, walk
the trie from the highest bit, comparing the XOR with the limit bit by bit:

- If the limit's bit is 1: every earlier number with the **same** bit as `x` here gives XOR bit 0, which is
  already smaller than the limit, so **all** of them count (each trie node stores how many numbers pass through
  it). Then continue with the numbers that give XOR bit 1 (still equal to the limit so far).
- If the limit's bit is 0: the XOR bit must be 0 too, so follow the same bit as `x`.

**Related:** 421 (maximum XOR), 1707, 2935.

## Approaches

### 1. Count pairs with XOR below a limit by walking a bit trie of earlier numbers; answer = count(below high + 1) - count(below low)

**Complexity.** O(n · 15) time and space.

<!-- code: trie_count_below -->

## The general form

*Count pairs whose XOR is in a range: a bit trie with counts, and "range = below(high + 1) − below(low)".*

- 1803 Count Pairs With XOR in a Range.
- 421 Maximum XOR of Two Numbers in an Array.
- 1707 Maximum XOR With an Element From Array.

## Edge cases

- Equal numbers (XOR 0).
- `low = 0`.

## Related problems

- 421, 1707.
