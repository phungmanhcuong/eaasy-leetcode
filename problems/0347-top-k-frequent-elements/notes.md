## The task

Return the `k` most frequent values of an array, in any order. The answer is guaranteed to be unique, and the
follow-up asks for better than O(n log n).

## Background

Two steps: **count** (a hash map, O(n)), then **select the k largest counts** among the `u` distinct values.
The second step is a top-k selection, and the choices are the ones of problem 215:

| Selection method | Time for the selection |
|---|---|
| sort the distinct values by count | O(u log u) |
| min-heap of size k | O(u log k) |
| quickselect on the counts | O(u) on average |
| **bucket by frequency** | O(n), worst case |

**Why buckets work here.** A frequency is an integer between 1 and `n`: a small, known range. So the values can
be distributed into `n + 1` buckets indexed by frequency (a counting sort on the counts), and the answer is read
off from the highest bucket downwards. No comparisons, linear time. The same trick, *sort by a key that is a
small integer by using the key as an index*, appears in problems 451, 274 (H-index) and 164.

**The size-k min-heap.** Keep the k best seen so far, with the **weakest on top**; a newcomer replaces the top
only if it is better. O(log k) per distinct value, and it works on a stream where the set of values is not
known in advance. A *min*-heap for a top-k *largest* problem: the heap's job is to evict the smallest.

Python's `Counter.most_common(k)` and `heapq.nlargest` implement the heap method.

## Approaches

### 1. Count, then bucket the values by their frequency

**Complexity.** O(n) time and space.

**Choose it when** asked this question with the follow-up.

<!-- code: bucket_by_frequency -->

### 2. Count, then keep a min-heap of the k most frequent

**Complexity.** O(n + u log k) time for `u` distinct values, O(u) space.

**Choose it when** `k` is small compared with the number of distinct values, or data arrives as a stream.

<!-- code: min_heap -->

## The general form

*Top k by some score:* compute the score, then select.

- 347 Top K Frequent Elements, 692 Top K Frequent Words (ties broken alphabetically: heap with a comparator).
- 451 Sort Characters By Frequency (all of them, by bucket).
- 215 Kth Largest Element in an Array, 973 K Closest Points to Origin (score = value / distance).
- 703 Kth Largest Element in a Stream (the size-k heap kept alive).
- 274 H-Index (bucket by a bounded integer score).

## Edge cases

- `k` equal to the number of distinct values.
- A single element.
- Negative values and zero as keys.

## Related problems

- 692 Top K Frequent Words, 451 Sort Characters By Frequency, 215 Kth Largest Element in an Array, 973.
