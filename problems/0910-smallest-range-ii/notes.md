## The task

Every element must be changed by **exactly** `+k` or `−k`. Return the smallest possible difference between the
maximum and the minimum afterwards.

## Background

Compare with [problem 908](../0908-smallest-range-i/README.md) (any value within ±k): there the extremes could
be handled independently; here every element has just two choices and the choices interact.

**Sort, then the structure of an optimal assignment is simple.** In sorted order, an optimal solution can be
taken to **raise a prefix and lower the rest**: if a smaller element were lowered while a larger one is
raised, swapping the two decisions does not increase the maximum nor decrease the minimum (exchange
argument). So only `n − 1` split points (plus "all the same direction") need to be examined.

**Evaluating a split in O(1).** With `a[0 … i]` raised and `a[i+1 … n−1]` lowered:

```text
maximum = max(a[i] + k,  a[n−1] − k)        the largest raised value or the largest lowered value
minimum = min(a[0] + k,  a[i+1] − k)        the smallest raised value or the smallest lowered value
```

Take the best over all `i`, starting from `a[n−1] − a[0]` (everything shifted the same way, which leaves the
spread unchanged).

**Why "all the same direction" must be included.** When `k` is large compared with the spread, splitting only
makes things worse (`[1, 2, 3, 4]`, `k = 5`).

**Pattern.** *Sort, argue that the optimum is a threshold structure in sorted order, try every threshold with
O(1) evaluation from the ends*: 2567, 1509, 2971, 1877, and many "choose a split point" greedy problems.

## Approaches

### 1. Sort; add k to a prefix and subtract k from the rest, trying every split point

**Complexity.** O(n log n) time.

**Choose it when** asked this question.

<!-- code: sorted_split_point -->

### 2. Try every assignment of +k / -k

**Complexity.** O(2ⁿ · n) (marked slow); the check for the exchange argument.

<!-- code: try_all_sign_choices -->

## The general form

*After sorting, the optimum is determined by one cut position:*

- 910 Smallest Range II (prefix up, suffix down).
- 908 Smallest Range I (no cut needed).
- 1509 Minimum Difference Between Largest and Smallest Value in Three Moves (remove a few from the ends).
- 2567 Minimum Score by Changing Two Elements.
- 1877 Minimize Maximum Pair Sum in Array.

## Edge cases

- One element (0).
- `k` large relative to the spread (shift everything the same way).
- Equal values.
- A wide gap in the middle (the natural split point).

## Related problems

- 908 Smallest Range I, 1509, 2567, 632.
