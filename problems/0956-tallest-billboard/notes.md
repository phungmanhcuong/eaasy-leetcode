## The task

Weld some of the given rods into **two supports of equal height** (each rod goes to the left support, the
right support, or is unused). Return the largest possible height, or 0.

## Background

**Three choices per rod.** `3ⁿ` assignments for `n ≤ 20` is 3.5 · 10⁹: too many. But the rod lengths sum to
at most 5,000, which invites a DP over **sums**.

**Key idea: track only the difference.** Two supports `(a, b)` could be the state, but that is quadratic in
the sum. What matters for the future is the **difference** `d = |a − b|`; among all ways to reach the same
difference, the one with the **tallest** supports dominates. So:

```text
best[d] = largest height of the shorter support with difference d
```

For a rod `r` and a state `(d, s)` with shorter height `s` (taller `s + d`):

| Choice | New difference | New shorter height |
|---|---|---|
| leave it out | d | s |
| add to the taller | d + r | s |
| add to the shorter | \|d − r\| | s + min(d, r) |

The last row: if `r ≤ d` the shorter support grows by `r`; if `r > d` it overtakes, and the new shorter one
is the old taller one, `s + d`.

The answer is `best[0]`.

**Sizes.** Differences range over `0 … sum`: O(n · S) = 20 · 5,000 steps.

**Alternative: meet in the middle.** Split the rods in two halves, enumerate the `3¹⁰` assignments of each as
(difference → best sum), and combine halves with opposite differences: independent of the size of the sums.

**The "difference as state" trick** appears in 1049 (last stone weight II), 494 (target sum: signed sums), 416
(partition equal subset sum) and 2035.

## Approaches

### 1. DP keyed by the height difference of the two supports, storing the tallest shorter support

**Complexity.** O(n · S) time, O(S) space for total length `S`.

<!-- code: dp_by_difference -->

## The general form

*Split items into two groups (some possibly unused) with a condition on the two sums: DP on their
difference.*

- 956 Tallest Billboard (equal sums, maximise; items may be skipped).
- 416 Partition Equal Subset Sum (all items, feasibility).
- 1049 Last Stone Weight II (minimise the difference).
- 494 Target Sum (count sign assignments).
- 2035 Partition Array Into Two Arrays to Minimize Sum Difference (meet in the middle).

## Edge cases

- No valid pair of supports (0).
- A rod that must be left out.
- All rods equal with an odd count.
- One rod.

## Related problems

- 416 Partition Equal Subset Sum, 1049 Last Stone Weight II, 494 Target Sum.
