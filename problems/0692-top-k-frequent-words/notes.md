## The task

Return the `k` most frequent words, ordered by frequency from highest to lowest; words with the same frequency
in alphabetical order.

## Background

[Problem 347](../0347-top-k-frequent-elements/README.md) with a **tie-break** and a required output order. The
counting is the same; the ordering needs a composite key.

**Sort by a composite key.** Order the distinct words by `(count descending, word ascending)`. In Python the
key `(-count, word)` expresses it; in Java a comparator compares counts first and falls back to `compareTo`.
O(d log d) for `d` distinct words.

**The heap of size k (O(d log k)).** Keep the best `k` seen so far in a heap whose **top is the worst of
them**, so that the worst can be evicted when a better word arrives. The heap's order is therefore the
**reverse** of the output order:

```text
output order:   higher count first;  on ties the alphabetically smaller word first
heap order:     lower count on top;  on ties the alphabetically LARGER word on top
```

At the end the heap is emptied worst-first and the result reversed. Getting the tie-break direction right
inside the heap is the point of this problem: with equal counts, the word to evict is the alphabetically
*later* one.

**Python note.** `heapq` has no comparator parameter and strings cannot be negated, so a small wrapper class
with `__lt__` defines the order. (`heapq.nsmallest(k, count, key=…)` gives the answer in one call and is what
one would use in practice.)

**Bucket by count + tries** is the O(n) answer to the follow-up, with more machinery than it is worth here.

## Approaches

### 1. Count, then sort the distinct words by (count descending, word ascending)

**Complexity.** O(n + d log d) time.

**Choose it when** asked this question.

<!-- code: sort_by_count_then_word -->

### 2. Min-heap of size k whose top is the worst kept word

**Complexity.** O(n + d log k) time, O(d) space for the counts.

**Choose it when** the follow-up asks for O(n log k).

<!-- code: heap_of_size_k -->

## The general form

See the top-k table in [problem 347](../0347-top-k-frequent-elements/README.md).

*Top k under a composite order: a size-k heap ordered by the reverse of the output order.*

- 692 Top K Frequent Words (count, then word).
- 347 Top K Frequent Elements (count only; any order).
- 973 K Closest Points to Origin (max-heap of distances).
- 451 Sort Characters By Frequency (full sort by count).
- 1636 Sort Array by Increasing Frequency (count ascending, value descending).

## Edge cases

- Ties at the cut-off (the alphabetically smaller word is kept).
- A word that is a prefix of another (`a` before `aa`).
- `k` equal to the number of distinct words.

## Related problems

- 347 Top K Frequent Elements, 451 Sort Characters By Frequency, 973 K Closest Points to Origin.
