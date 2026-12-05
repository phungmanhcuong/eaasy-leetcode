## The task

Same rule as [problem 3258](../3258-count-substrings-that-satisfy-k-constraint-i/README.md) (at most `k` zeros or at most `k` ones), but now
many queries ask for the count inside `s[l..r]`.

## Background

**For each end, the leftmost good start.** A sliding window gives `first[i]`, the leftmost start that works for end `i`. It never moves left as
`i` grows.

**Answering a query `[l, r]`.** Look at each end `i` in `[l, r]`:

- If `first[i] < l`, the start is cut off at `l`: it contributes `i − l + 1`.
- Otherwise it contributes its full `i − first[i] + 1`.

Because `first` never goes down, the ends of the first kind come first. Binary search finds where they stop. The first part is a simple sum
`1 + 2 + …`, the second part comes from prefix sums.

## Approaches

### 1. For each end i, find the leftmost start that still satisfies the rule (a sliding window); for a query [l, r], ends whose leftmost start is before l contribute i - l + 1, the others contribute their full count, which prefix sums add up; binary search finds where the two parts meet

**Complexity.** O(n + q log n).

<!-- code: starts_and_prefix -->

## The general form

*Range queries on a sliding-window count: store each end's leftmost start, then split each query with a binary search.*

- 3261 Count Substrings That Satisfy K-Constraint II.
- 3258 Count Substrings That Satisfy K-Constraint I.

## Edge cases

- A query of one character.

## Related problems

- 3258.
