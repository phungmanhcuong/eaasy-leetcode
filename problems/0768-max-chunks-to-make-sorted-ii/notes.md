## The task

Split an array (values may repeat, up to 10⁸) into the **maximum number of contiguous chunks** such that
sorting each chunk individually and concatenating the results gives the fully sorted array.

## Background

**When is a cut allowed?** A cut between positions `i` and `i + 1` is valid exactly when every element on the
left is **at most** every element on the right:

```text
max(arr[0 … i]) ≤ min(arr[i+1 … n−1])
```

Then no element needs to cross the cut during sorting. Each valid cut can be made independently of the others,
so the answer is the number of valid cuts plus one (equivalently: count the indices `i`, including the last,
at which the condition holds, with an empty right side counting as +∞).

**One pass with a suffix-minimum array.** Precompute `minRight[i]`; sweep left to right maintaining the prefix
maximum; count the positions where `maxLeft ≤ minRight[i + 1]`. The comparison is `≤`: equal values may sit
on both sides of a cut.

**The monotonic-stack view.** Maintain the chunks found so far, each represented by its **maximum**; the stack
of maxima is non-decreasing. For a new element `x`:

- `x ≥ top`: it starts a new chunk;
- `x < top`: it must be sorted into an earlier chunk. Pop every chunk whose maximum is greater than `x` (they
  all merge with `x`), and push back the **largest** maximum popped (the first one) as the maximum of the
  merged chunk.

The number of chunks is the stack's size. No second array is needed, and the stack shows the chunk structure
itself.

**A third characterisation:** compare with the sorted array: a cut after `i` is valid iff the multiset of
`arr[0 … i]` equals the multiset of `sorted[0 … i]` (for distinct values: equal prefix sums). O(n log n).

**Relation to 769.** When the array is a permutation of `0 … n − 1`, the condition simplifies to
`max(arr[0 … i]) == i`.

## Approaches

### 1. A cut after i is valid when the maximum of the left part is at most the minimum of the right part

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: prefix_max_suffix_min -->

### 2. Stack holding the maximum of each chunk; a smaller element merges the chunks it invalidates

**Complexity.** O(n) time (each element is pushed and popped at most once), O(n) space.

**Choose it when** the chunks themselves are wanted.

<!-- code: stack_of_chunk_maxima -->

## The general form

*Valid split points: everything on the left ≤ everything on the right (prefix max against suffix min).*

- 768 Max Chunks To Make Sorted II.
- 769 Max Chunks To Make Sorted (permutation: prefix max equals index).
- 915 Partition Array into Disjoint Intervals (the first valid split).
- 581 Shortest Unsorted Continuous Subarray (the complement: where the order is broken).
- 2012 Sum of Beauty in the Array (prefix max < x < suffix min).

## Edge cases

- Already sorted (n chunks), reverse sorted (1 chunk).
- Equal elements (they may be separated).
- A small element late in the array that merges many earlier chunks.

## Related problems

- 769 Max Chunks To Make Sorted, 915 Partition Array into Disjoint Intervals, 581.
