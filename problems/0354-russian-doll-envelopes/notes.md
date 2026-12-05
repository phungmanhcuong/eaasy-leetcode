## The task

An envelope `[w, h]` fits into another when **both** its width and its height are strictly smaller (no
rotation). Return the largest number of envelopes that can be nested one inside the other.

## Background

A longest chain under a **two-dimensional** order. Problem 300 (LIS) solves the one-dimensional version in
O(n log n); the technique here is to **use a sort to remove one dimension**.

**Step 1: sort by width.** After sorting by width, a valid chain reads left to right, and the heights along it
must increase. So the answer looks like "the LIS of the heights".

**Step 2: the trap, equal widths.** Envelopes with the *same* width cannot nest, yet a plain LIS on heights
would happily chain them: `[3, 1], [3, 2], [3, 3]` has increasing heights and the answer must be 1.

**The fix: for equal widths, sort the heights in descending order.** Within a group of equal width the heights
then *decrease* from left to right, so a strictly increasing subsequence can contain **at most one** of them.
The tie-break makes the forbidden combinations impossible, and the LIS can remain completely unaware of widths:

```text
sort key: (width ascending, height descending)        then: strict LIS on the heights
```

Encoding a constraint into the sort order, so that the following algorithm cannot violate it, is the idea to
remember. The same trick appears whenever pairs must be strictly dominated in both coordinates.

**The quadratic DP** (sort by width; `best[i]` = longest chain ending with envelope `i`; check both coordinates
explicitly) is easy to get right and needs no tie-break trick, but with n up to 10⁵ it is far too slow.

**Three dimensions** (problem 1691, cuboids) do not reduce to LIS this way: sort, then use the quadratic DP, or
a more advanced structure.

## Approaches

### 1. Sort by width ascending and height descending, then LIS on the heights

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: sort_then_lis -->

### 2. Sort by width, then the O(n^2) chain DP

**Complexity.** O(n²) time: correct, too slow for the full limits (marked slow); it is the reference for the
tests.

<!-- code: dp_quadratic -->

## The general form

See the table in [problem 300](../0300-longest-increasing-subsequence/README.md). *Longest chain of items that
dominate each other in two coordinates:* sort by the first, LIS on the second, with the tie-break chosen for
strictness:

- strict in both (354): ties in the first coordinate sorted **descending** in the second;
- non-strict allowed (1626 Best Team With No Conflicts, with sums instead of lengths; 2926): ties ascending and
  a non-decreasing subsequence;
- 646 Maximum Length of Pair Chain, 435 Non-overlapping Intervals: interval chains, a greedy by right end
  suffices;
- 1996 The Number of Weak Characters in the Game: the same sort (attack descending, defence ascending) with a
  running maximum.

## Edge cases

- Envelopes with equal width, or equal height, or identical.
- One envelope.
- Input in any order (sorting is part of the solution).

## Related problems

- 300 Longest Increasing Subsequence, 1691 Maximum Height by Stacking Cuboids, 646 Maximum Length of Pair Chain,
  1996.
