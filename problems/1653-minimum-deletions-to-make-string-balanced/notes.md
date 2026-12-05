## The task

A string has only `a`s and `b`s. Delete as few letters as possible so that no `b` comes before an `a` (all
`a`s first, then all `b`s).

## Background

**Read from left to right, keeping the best answer so far.** A `b` never causes trouble when it is the last
letter read. An `a` after some `b`s does. For that `a`, there are two choices:

- delete this `a`: one more than the best so far;
- keep it, which means every `b` before it must go: the number of `b`s so far.

Take the smaller. One pass, two counters.

**Same as choosing a split point:** delete every `b` before the split and every `a` after it. The scan above
finds the best split without trying them all.

**Related:** 926 (flip string to monotone increasing: the same problem with flips), 2483.

## Approaches

### 1. Scan once; at each 'a', either delete it (one more deletion) or delete every 'b' before it; keep the cheaper

**Complexity.** O(n) time, O(1) space.

<!-- code: count_bs_so_far -->

## The general form

*Make a string "all X then all Y" with the fewest changes: one pass with a running count.*

- 1653 Minimum Deletions to Make String Balanced.
- 926 Flip String to Monotone Increasing.

## Edge cases

- Already balanced (0).
- `"ba"` (1).

## Related problems

- 926.
