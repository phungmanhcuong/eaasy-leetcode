## The task

Decide whether an array contains indices `i < j < k` with `nums[i] < nums[j] < nums[k]`. The follow-up asks for
O(n) time and O(1) extra space.

## Background

The question is "is the longest increasing subsequence at least 3?". Problem 300's `tails` array, cut off at
length 2, gives the constant-space solution.

**Two variables.**

- `first`: the smallest value seen so far (the best start of a subsequence of length 1);
- `second`: the smallest value seen so far that has **some smaller value before it** (the best end of an
  increasing pair).

For each new `x`: if `x ≤ first` it becomes the new `first`; else if `x ≤ second` it becomes the new `second`;
else `x` is larger than `second`, and a triplet exists.

**The point that looks wrong and is right.** After `first` is lowered, it may lie **after** `second` in the
array (`[1, 5, 0, …]`: first = 0, second = 5). The pair (first, second) is then not a real pair. That is fine:
`second` still certifies that *some* smaller value came before it (the old `first`). `first` is only used to
start *new, better* pairs. The variables are **independent records**, not the current subsequence, exactly like
`tails` in problem 300.

**`≤`, not `<`.** Equal values must not advance: with `x == first`, treating `x` as a new `second` would accept
`[1, 1, 1]`.

**The other O(n) solution: look from the middle.** An element `nums[j]` is the middle of a triplet when a smaller
value exists before it and a larger one after it. A running prefix minimum and a precomputed suffix maximum
answer both. This "fix the middle element" view is the one that generalises to 132-patterns (problem 456) and
to counting triplets.

## Approaches

### 1. Keep the smallest first value and the smallest second value seen so far

**Complexity.** O(n) time, O(1) space.

**Choose it when** asked this question.

<!-- code: two_smallest -->

### 2. For each middle element: a smaller value before and a larger value after

**Complexity.** O(n) time, O(n) space.

**Choose it when** you want the argument that needs no subtle invariant, or the triplets have to be counted.

<!-- code: prefix_min_suffix_max -->

## The general form

See the table in [problem 300](../0300-longest-increasing-subsequence/README.md). Fixed-length patterns in a
sequence:

- 334 Increasing Triplet Subsequence (`a < b < c`).
- 456 132 Pattern (`a < c < b`: a monotonic stack scanned from the right).
- 2874 / 2909-style triplets (fix the middle, combine a prefix extreme with a suffix extreme).
- 1534 Count Good Triplets, 2179 Count Good Triplets in an Array (counting needs a Fenwick tree).

## Edge cases

- Fewer than three elements.
- Equal values (strictly increasing is required).
- A new minimum that appears after a pair has been found.
- The largest integer as an element.

## Related problems

- 300 Longest Increasing Subsequence, 456 132 Pattern, 121 Best Time to Buy and Sell Stock, 2909.
