## The task

Students should stand in non-decreasing order of height. Return the number of positions at which the
current line differs from the sorted line.

## Background

**Direct comparison.** Sort a copy and count the indices where the two arrays differ: O(n log n).

**Counting sort.** Heights are between 1 and 100, so the sorted line is determined by the count of each
height. It does not even have to be materialised: keep a pointer `expected` to the smallest height with a
remaining count; at each position compare, then use up one unit of that count. O(n + H).

**What the number means (and does not mean).** It is *not* the minimum number of moves or swaps needed to
sort (those are different quantities: `n − LIS` for moves, cycle counting for swaps). It only counts
mismatched positions.

**When counting sort applies:** integer keys from a small known range (75 sort colours, 274 H-index, 1122
relative sort, 2037). It runs in O(n + range) and is stable when implemented with prefix counts.

## Approaches

### 1. Sort a copy and count the positions that differ

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: compare_with_sorted -->

### 2. Counting sort over the heights 1..100: walk the expected order without building it

**Complexity.** O(n + H) time, O(H) space.

**Choose it when** a linear-time solution is requested.

<!-- code: counting_sort -->

## The general form

*Compare an array with its sorted version:*

- 1051 Height Checker (count mismatches).
- 581 Shortest Unsorted Continuous Subarray (first and last mismatch).
- 75 Sort Colors, 1122 Relative Sort Array (counting sort).
- 2231-style in-place class sorts; 769 (chunks where prefix sets match).

## Edge cases

- Already sorted (0).
- All equal.
- Duplicates that happen to be in place.

## Related problems

- 581, 75 Sort Colors, 1122.
