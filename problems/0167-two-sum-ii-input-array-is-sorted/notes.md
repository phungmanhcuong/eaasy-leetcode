## The task

An array is sorted in non-decreasing order. Find the two numbers that add up to a target and return their
**1-based** positions. Exactly one solution exists, and only constant extra memory may be used.

## Background

Problem 1 solved Two Sum with a hash map: O(n) time, O(n) memory, any order. Here the input is **sorted**, and
that order replaces the map.

**Two pointers from both ends, as an elimination proof.** Look at the smallest and the largest remaining value.

- Their sum is too small: the smallest value cannot reach the target with *any* remaining partner (the largest
  one was its best chance). Discard it: `lo++`.
- Their sum is too large: the largest value cannot work with any remaining partner. Discard it: `hi--`.

Each step removes one value that provably is not in the answer, so after at most `n − 1` steps the pair is
found. (This is the argument announced in problem 1's second approach and used inside 3Sum, problem 15.)

**A picture.** Arrange all pairs `(i, j)` in a grid of sums. Rows and columns are sorted, and the search walks a
staircase from the top-right corner, exactly as in problem 74's second approach: one comparison removes a whole
row or column.

**Binary search for the partner** is the other use of sortedness: for each element, look for `target − x` in the
rest. O(n log n), no extra memory; it wins only when one of the two indices is known to lie in a small range.

## Approaches

### 1. Two pointers from both ends

**Complexity.** Time O(n), space O(1).

**Choose it when** asked this question.

<!-- code: two_pointers -->

### 2. For each number, binary search for its partner

**Complexity.** Time O(n log n), space O(1).

**Choose it when** you want the variant that extends to "the partner must come from a different sorted array",
or as a cross-check.

<!-- code: binary_search -->

## The general form

See [problem 1](../0001-two-sum/README.md) for the "find a pair that hits a target" family and problem 11 for
the elimination argument. Sorted input, two pointers:

- 167 Two Sum II (exact sum), 15 / 16 / 18 (k-sum on top of it).
- 653 Two Sum IV (the sorted order comes from a search tree: two iterators).
- 1099 Two Sum Less Than K, 259 3Sum Smaller, 611 Valid Triangle Number: count or optimise instead of matching.
- 881 Boats to Save People, 1679 Max Number of K-Sum Pairs: greedy pairing of smallest with largest.

## Edge cases

- Two elements.
- Equal values that form the pair.
- Negative numbers; a pair at the two ends or adjacent in the middle.
- The answer is 1-based.

## Related problems

- 1 Two Sum, 15 3Sum, 653 Two Sum IV - Input is a BST, 1099 Two Sum Less Than K.
