## The task

Rebuild a string by repeating: take the smallest letter left, then the next larger one, and so on going up
(each letter at most once per pass); then do the same going down from the largest. Continue until all letters
are used.

## Background

**Only the counts matter.** Count each letter once. Then sweep a → z taking one of every letter that still
has copies, then z → a the same way, until the output has the full length.

Each sweep costs 26 steps, and every sweep takes at least one letter, so the work is small.

**Related:** 1122 (counting sort), 1405, 767.

## Approaches

### 1. Count the letters; repeatedly sweep a to z then z to a, taking one of each letter that is left

**Complexity.** O(n + 26 · number of sweeps).

<!-- code: up_and_down_counts -->

## The general form

*Rebuild a string from letter counts in a fixed pattern.*

- 1370 Increasing Decreasing String.
- 1122 Relative Sort Array.

## Edge cases

- One letter, or one letter repeated.
- Letters with very different counts.

## Related problems

- 1122.
