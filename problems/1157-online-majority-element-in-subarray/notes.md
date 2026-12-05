## The task

Design a structure over a fixed array answering `query(left, right, threshold)`: an element occurring **at
least `threshold` times** in `arr[left..right]`, or −1. It is guaranteed that
`2 · threshold > right − left + 1`: the element sought is a **strict majority** of the range.

## Background

Two classic pieces fit together.

**1. Boyer-Moore voting gives the only possible candidate.** Scan a sequence with a candidate and a
counter; equal elements increase the counter, different ones cancel. If a strict majority exists, it is the
final candidate. The summary `(candidate, surplus)` has a key property: summaries of two adjacent blocks
can be **merged** into the summary of their concatenation:

```text
same candidate:      (c, s₁ + s₂)
different:           the one with the larger surplus survives, with the difference
```

Any element that is a strict majority of the union still survives as the candidate. Mergeability is exactly
what a **segment tree** needs: store the summary of each node's range; a query combines O(log n) node
summaries into the candidate of `[left, right]`.

**2. Verify by counting.** The candidate is only guaranteed *if* a majority exists; and the threshold may be
higher than half. Count the candidate's occurrences in the range with a **position list** per value:
`bisect_right(positions, right) − bisect_left(positions, left)`. If the count reaches the threshold, return
it; otherwise −1 (no other element can reach a threshold above half).

**Costs.** Build O(n); each query O(log n) for the tree plus O(log n) for the count.

**Alternatives.**

- *Random sampling*: pick a random index of the range ~20 times; a majority element is hit with
  probability > 1/2 each time; verify with the position lists. Simple, with a failure probability around
  10⁻⁶.
- *Square-root decomposition*: values occurring more than √n times are few; handle them with prefix counts
  and short ranges by direct voting.

## Approaches

### 1. Segment tree whose nodes hold a Boyer-Moore (candidate, surplus) pair; the candidate of a query range is verified by counting its occurrences with binary search

**Complexity.** O(n) to build, O(log n) per query, O(n) space.

<!-- code: segment_tree_candidate -->

## The general form

*Range queries with a mergeable summary: segment tree; frequency in a range: position lists + binary
search.*

- 1157 Online Majority Element In Subarray.
- 169 Majority Element, 229 Majority Element II (the voting algorithm).
- 2080 Range Frequency Queries (position lists).
- 307 Range Sum Query - Mutable, 2407-style segment trees.
- 1287 Element Appearing More Than 25% In Sorted Array.

## Edge cases

- A range of one element.
- An element that is a majority of the range but below the threshold.
- No majority at all (the candidate fails the count).
- A threshold equal to the range length (all elements equal).

## Related problems

- 169 Majority Element, 2080, 229, 307.
