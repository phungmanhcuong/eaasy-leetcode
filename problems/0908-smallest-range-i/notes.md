## The task

Each element `x` may be replaced, once, by **any value in `[x − k, x + k]`**. Return the smallest possible
difference between the maximum and the minimum afterwards.

## Background

**Only the extremes matter.** The score is `max − min`. The best that can be done:

- raise the minimum as far as possible: `min + k`;
- lower the maximum as far as possible: `max − k`.

If these do not cross, the new gap is `(max − k) − (min + k) = max − min − 2k`, and every other element (which
lies between the old extremes) can be moved to some value between the new ones. If they cross, **all**
elements can be moved to a common value, and the gap is 0:

```text
answer = max(0, max − min − 2k)
```

**Why the middle elements never hurt.** Each element `x` with `min ≤ x ≤ max` has an interval
`[x − k, x + k]` that overlaps `[min + k, max − k]` (when that interval is non-empty) or contains the common
meeting point (when it is empty).

**Contrast with problem 910**, where each element must change by **exactly** `+k` or `−k`: then choices
interact and sorting plus a split point is needed. The difference between "any value in a range" and "one of
two values" is the whole difference between an O(1)-insight problem and a greedy one.

## Approaches

### 1. Raise the minimum by k and lower the maximum by k: the gap shrinks by 2k, but not below 0

**Complexity.** O(n) time, O(1) space.

<!-- code: shrink_the_range -->

## The general form

*Minimise the spread when every element can move within a tolerance:*

- 908 Smallest Range I (any value within ±k).
- 910 Smallest Range II (exactly +k or −k).
- 2567 Minimum Score by Changing Two Elements.
- 1509 Minimum Difference Between Largest and Smallest Value in Three Moves.
- 632 Smallest Range Covering Elements from K Lists (choose one element per list).

## Edge cases

- One element (0).
- `k = 0` (the original spread).
- `2k ≥ max − min` (0).

## Related problems

- 910 Smallest Range II, 1509, 2567.
