## The task

Return the "smallest" subsequence of length `k` (compare like words: the first position where two sequences
differ decides).

## Background

**Small numbers should come as early as possible.** Walk left to right with a stack holding the answer built
so far. When a new number is **smaller** than the top of the stack, it is better to drop that top and put the
new number earlier, but only if enough numbers are still left to fill all `k` places.

**The condition.** After popping, the stack has `size − 1` numbers, and `n − i` numbers remain (including the
current one). We need `size − 1 + (n − i) ≥ k`.

This is the same stack idea as
[problem 402](../0402-remove-k-digits/README.md) (remove `n − k` digits to make the smallest number).

## Approaches

### 1. Walk left to right with a stack; pop a bigger top while enough numbers remain to still fill k places; push while the stack has fewer than k

**Complexity.** O(n) time, O(k) space.

<!-- code: stack_with_budget -->

## The general form

See [problem 402](../0402-remove-k-digits/README.md): the smallest subsequence of a fixed length with a
monotonic stack.

- 1673 Find the Most Competitive Subsequence.
- 402 Remove K Digits.
- 316 Remove Duplicate Letters.

## Edge cases

- `k = n` (keep everything).
- Equal numbers (keep them; only strictly bigger ones are popped).

## Related problems

- 402, 316.
