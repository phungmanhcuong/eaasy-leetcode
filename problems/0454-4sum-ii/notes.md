## The task

Given four arrays of length `n`, count the tuples `(i, j, k, l)` with
`nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0`.

## Background

**From n⁴ to n².** Checking every tuple is O(n⁴). A hash map of the last array removes one loop (O(n³)): for
each triple, look up the value that completes it, as in two-sum. The real gain comes from splitting the four
arrays **evenly**:

```text
a + b + c + d = 0     ⟺     a + b = −(c + d)
```

Compute all `n²` sums of the first two arrays and count them in a hash map; then, for each of the `n²` sums of
the last two arrays, look up its negation. O(n²) time and O(n²) memory: with n = 200, 40 000 entries instead of
1.6 billion tuples.

**Meet in the middle.** Splitting a search over `k` independent choices into two halves, tabulating one half
and looking it up from the other, replaces an exponent `k` by `k/2` at the price of memory. It is the standard
tool when the full enumeration is just out of reach: subset-sum on 40 elements (2⁴⁰ → 2·2²⁰), problem 1755,
problem 2035, bidirectional BFS.

**Counts, not sets.** The question counts **tuples of indices**, so equal values at different positions count
separately: the map stores how many pairs produce each sum, and the answer adds those counts. Nothing has to be
deduplicated, which is why this is much easier than problem 18 (4Sum), where the quadruplets must be distinct
and come from a single array.

## Approaches

### 1. Count the sums of the first two arrays; look up the negated sums of the last two

**Complexity.** O(n²) time and space.

**Choose it when** asked this question.

<!-- code: pair_sums_hash -->

### 2. Hash the last array, loop over triples

**Complexity.** O(n³): too slow in Python at the limits (marked slow); the stepping stone and the reference for
the tests.

<!-- code: three_loops_hash -->

## The general form

*k-sum problems by storing part of the sum in a hash map:*

| Problem | Split |
|---|---|
| 1 Two Sum | 1 + 1 |
| 454 4Sum II | 2 + 2 (independent arrays, count tuples) |
| 18 4Sum, 15 3Sum | one array, distinct tuples: sort + two pointers |
| 1755 Closest Subsequence Sum, 2035 | half the elements + the other half (meet in the middle on subsets) |
| 923 3Sum With Multiplicity | counts of values, then combinations |

## Edge cases

- Duplicated values (each index combination counts).
- No valid tuple.
- All zeros (n⁴ tuples).
- Values near ±2²⁸ (the sum of two still fits in 32 bits).

## Related problems

- 1 Two Sum, 18 4Sum, 15 3Sum, 1755 Closest Subsequence Sum.
