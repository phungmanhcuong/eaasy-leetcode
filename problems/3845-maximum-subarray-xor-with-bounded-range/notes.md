## The task

Pick a subarray whose max − min is at most `k`. Its value is the XOR of its numbers. Return the largest value.

## Background

**Valid left ends form a sliding window.** Extending a subarray can only widen max − min, so for each right end the valid left ends are a block that
never moves left. Two monotonic deques track the window's max and min.

**Best XOR with a trie.** With prefix XORs `P`, the subarray `l..r` has XOR `P[r + 1] ^ P[l]`. Keep `P[l]` for every allowed left end in a binary trie
with counts (so removing is easy). For `P[r + 1]`, walk the trie from the top bit, preferring the opposite bit each time.

## Approaches

### 1. For each right end, the valid left ends form a window that only moves right (deques give the window's max and min); a subarray's XOR is P[r + 1] ^ P[l], so keep the prefix XORs of the window's left ends in a binary trie with counts and ask it for the best partner

**Complexity.** O(n · 15).

<!-- code: window_trie -->

## The general form

*Best XOR pair inside a sliding window: a binary trie with counts, inserting and removing as the window moves.*

- 3845 Maximum Subarray XOR with Bounded Range.
- 421 Maximum XOR of Two Numbers in an Array.

## Edge cases

- `k = 0` (only runs of equal numbers).

## Related problems

- 421, 1707.
