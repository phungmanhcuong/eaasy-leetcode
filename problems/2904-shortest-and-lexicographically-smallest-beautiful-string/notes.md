## The task

A substring is *beautiful* if it has exactly `k` ones. Return the shortest beautiful substring; if there are several, the
alphabetically smallest. Return `""` if there is none.

## Background

**The best substring starts and ends with a 1.** A 0 at either end could be cut off, making it shorter. So it covers exactly
`k` neighbouring 1s from the list of 1 positions. Try every such group of `k` and keep the best.

## Approaches

### 1. Every best substring starts and ends with a 1, so it is k consecutive 1s from the list of 1 positions; try each group of k consecutive 1s and keep the shortest, then the smallest

**Complexity.** O(n²) with the string comparisons.

<!-- code: ones_window -->

## The general form

*"Exactly k marked items, as short as possible": a window over the positions of the marked items.*

- 2904 Shortest and Lexicographically Smallest Beautiful String.
- 1248 Count Number of Nice Subarrays.

## Edge cases

- Fewer than `k` ones (`""`).

## Related problems

- 1248.
