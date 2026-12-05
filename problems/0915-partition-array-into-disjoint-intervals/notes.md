## The task

Split the array into a non-empty left part and a non-empty right part so that **every element of the left is
≤ every element of the right**, with the left part **as short as possible**. Return its length (a valid split
is guaranteed).

## Background

**The condition for a cut after index `i`:**

```text
max(nums[0 … i]) ≤ min(nums[i+1 … n−1])
```

The same test as in [problem 768](../0768-max-chunks-to-make-sorted-ii/README.md) (chunks that can be sorted
independently); here only the **first** valid cut is wanted.

**Two arrays (one of them a running value).** Precompute the suffix minima; sweep from the left with a running
prefix maximum; return at the first index satisfying the condition. O(n) time, O(n) space.

**One pass, O(1) space.** Maintain a tentative left part `[0 … cut]` with its maximum `leftMax`, and the
maximum `seenMax` of everything scanned.

- If the current element is **smaller than `leftMax`**, it cannot be on the right: the left part must extend
  to here. Everything scanned so far is now on the left, so `leftMax = seenMax`.
- Otherwise the element may stay on the right for now.

At the end, every element after `cut` is `≥ leftMax`: the partition is valid, and it is the shortest because
each extension was forced.

**Why the one-pass rule is right.** An extension happens only when an element provably belongs to the left;
between extensions nothing forces the cut to move. This "commit only when forced" style of greedy also drives
763 (partition labels) and 45 (jump game II).

## Approaches

### 1. The first index where the maximum of the left part is at most the minimum of the right part

**Complexity.** O(n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: prefix_max_suffix_min -->

### 2. One pass: extend the left part whenever an element smaller than its maximum appears

**Complexity.** O(n) time, O(1) space.

**Choose it when** constant memory is requested.

<!-- code: one_pass -->

## The general form

See [problem 768](../0768-max-chunks-to-make-sorted-ii/README.md): valid split points by prefix maximum and
suffix minimum.

- 915 Partition Array into Disjoint Intervals (the first valid cut).
- 768 / 769 Max Chunks To Make Sorted (all valid cuts).
- 2012 Sum of Beauty in the Array.
- 763 Partition Labels (cuts forced by last occurrences).
- 581 Shortest Unsorted Continuous Subarray.

## Edge cases

- Sorted input (the left part is one element).
- A small element late in the array (the left part must reach it).
- Equal values on both sides of the cut (allowed: `≤`).
- Two elements.

## Related problems

- 768 Max Chunks To Make Sorted II, 769, 2012, 763 Partition Labels.
