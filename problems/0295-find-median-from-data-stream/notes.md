## The task

Design a structure for a stream of numbers with `addNum(num)` and `findMedian()`: the median of everything added
so far (the middle value, or the mean of the two middle values).

## Background

**The median needs only the border between the two halves.** Problem 4 described the median as a split of the
data into a lower half and an upper half; the median is read at the border: the largest value of the lower half
and the smallest of the upper half. Nothing else about the order inside the halves matters.

**Two heaps keep exactly that.**

- `low`: a **max-heap** of the smaller half: its top is the largest small value;
- `high`: a **min-heap** of the larger half: its top is the smallest large value.

Two invariants:

1. **order:** every value in `low` ≤ every value in `high`;
2. **balance:** the sizes are equal, or `low` has one more.

Then the median is `low.top` (odd count) or the mean of the two tops (even count): O(1).

**Insertion that cannot break the invariants.** Deciding by comparison where a new value belongs leads to case
analysis. A uniform three-step routine avoids it:

```text
push the value into low
move low's top to high             → order is restored whatever the value was
if high is larger: move high's top to low      → balance is restored
```

Each step is a heap operation: O(log n) per insertion.

**Why not simply keep the data sorted?** A sorted array gives the median in O(1), but inserting costs O(n)
(binary search finds the place, shifting makes room). For up to 5·10⁴ insertions that is still fast in practice
(the shift is a block copy), which is why the second approach is a legitimate alternative; a balanced search
tree with subtree sizes (problem 230's follow-up) gives O(log n) for both and also supports deletion.

**The follow-ups.** If all numbers lie in [0, 100], count them in 101 buckets and walk to the middle: O(1)
per insertion and a constant scan per query. If 99 % lie in that range, keep the buckets plus two counters for
"below" and "above": the median is almost always inside the buckets.

## Approaches

### 1. A max-heap for the lower half and a min-heap for the upper half

**Complexity.** `addNum` O(log n), `findMedian` O(1), O(n) memory.

**Choose it when** asked this question.

> [!NOTE]
> Python's `heapq` is a min-heap only. The lower half is stored **negated**, so that its smallest stored value
> is the largest real value.

<!-- code: two_heaps -->

### 2. Keep a sorted list, insert by binary search

**Complexity.** `addNum` O(n) because of the shift, `findMedian` O(1).

**Choose it when** the stream is short, or as the reference version.

<!-- code: sorted_insert -->

## The general form

*Maintain an order statistic of a changing collection:* split the data at that statistic into two heaps.

- 295 Find Median from Data Stream.
- 480 Sliding Window Median: the same two heaps with **lazy deletion** of elements that leave the window.
- 502 IPO, 1642 Furthest Building You Can Reach, 871 Minimum Number of Refueling Stops: one heap of "the best
  options seen so far".
- 703 Kth Largest Element in a Stream: one heap of size k.
- 4 Median of Two Sorted Arrays: the same left-half/right-half picture on static data.

## Edge cases

- One element; an even number of elements (the result can end in .5).
- Descending or ascending input (every insertion crosses to the other half).
- Duplicates; negative numbers.

## Related problems

- 480 Sliding Window Median, 4 Median of Two Sorted Arrays, 703 Kth Largest Element in a Stream, 215 Kth Largest
  Element in an Array.
