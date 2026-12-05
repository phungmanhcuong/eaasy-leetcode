## The task

Versions `1 … n` of a product were released in order. From some version on, every version is bad. Using the API
`isBadVersion(version)`, find the first bad version with as few API calls as possible.

## Background

**Binary search in its purest form.** There is no array, only a predicate over the numbers `1 … n`:

```text
version:   1  2  3  4  5
isBad:     F  F  F  T  T        find the first T
```

The predicate is monotone (once bad, always bad), and that is the *only* requirement for binary search. This is
`git bisect`: the fastest way to find the commit that introduced a bug is to test the middle of the suspect
range and halve it.

**The "first true" template** (problem 34):

```text
lo, hi = 1, n                    # the answer is somewhere in [lo, hi]
while lo < hi:
    mid = lo + (hi − lo) / 2
    if isBad(mid):  hi = mid     # mid might be the first bad one: keep it
    else:           lo = mid + 1 # mid is good: discard it and everything before
return lo
```

Three properties to check, each a classic source of bugs:

- **The invariant.** The first bad version is always inside `[lo, hi]`. `hi = mid` keeps a bad `mid`;
  `lo = mid + 1` drops a good one.
- **Termination.** `mid < hi` whenever `lo < hi` (the lower middle), so `hi = mid` shrinks the range, and
  `lo = mid + 1` obviously does.
- **Overflow.** With `n` up to 2³¹ − 1, `lo + hi` overflows a 32-bit integer and becomes negative. Compute the
  midpoint as `lo + (hi − lo) / 2` (or with an unsigned shift). The test cases with the largest `n` exist for
  this.

**Counting the calls.** Each call halves the range: at most ⌈log₂ n⌉ = 31 calls. When the predicate is expensive
(a build and a test run, a network request), the number of evaluations is the cost that matters, not CPU steps.
The test adapter for this problem counts the calls and fails a linear scan.

## Approaches

### 1. Binary search for the first bad version

**Complexity.** O(log n) API calls, O(1) space.

<!-- code: binary_search -->

## The general form

See [problem 34](../0034-find-first-and-last-position-of-element-in-sorted-array/README.md) and problem 69:
*find the border of a monotone predicate.* Problems where the predicate is an oracle or a simulation:

- 278 First Bad Version, 374 Guess Number Higher or Lower.
- 702 Search in a Sorted Array of Unknown Size: double the bound first, then binary search.
- 875, 1011, 410, 1482: "smallest value for which a check passes" (binary search on the answer).
- Interactive problems (1095 Find in Mountain Array, 1428 Leftmost Column with at Least a One): the number of
  queries is limited.

## Edge cases

- The first version is already bad; only the last one is bad.
- `n = 1`.
- `n` near 2³¹ − 1 (midpoint overflow).

## Related problems

- 34 Find First and Last Position of Element in Sorted Array, 35 Search Insert Position, 374 Guess Number Higher
  or Lower, 69 Sqrt(x).
