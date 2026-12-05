## The task

Numbers arrive one at a time. Design a structure with `addNum(value)` and `getIntervals()`, which returns the
numbers seen so far summarised as a sorted list of **disjoint intervals** (consecutive numbers merged into one
interval).

## Background

The offline version is problem 228 (Summary Ranges): sort and group consecutive values. Here the summary must
stay current while numbers keep arriving, and the design question is **where to do the work**: at insertion or
at query time.

**Work at insertion: keep the intervals, merge with the neighbours.** Store the disjoint intervals ordered by
start. A new value `v` can only interact with **two** of them: the interval that starts at or before `v` (its
left neighbour) and the interval that starts at `v + 1` (its right neighbour). Four cases:

```text
left covers v                        → nothing to do
left ends at v − 1 and right starts at v + 1   → merge the two into one (v is the bridge)
only left ends at v − 1              → extend left by one
only right starts at v + 1           → extend right downwards
neither                              → a new interval [v, v]
```

Finding the neighbours needs an **ordered map** with a "floor" query: `TreeMap.floorEntry` in Java
(O(log n)); in Python a sorted list with `bisect` (O(log n) search, O(n) for the insertion shift). The query
then just returns the stored intervals: O(k) for k intervals.

**Work at query time: keep the values, group on demand.** Store the distinct values sorted (`TreeSet`) or in a
hash set; `getIntervals` walks them in order and groups runs. Insertion is trivial, the query costs O(n)
(O(n log n) if it must sort).

**Which to choose** is the follow-up: with many merges and few intervals compared with the amount of data, the
interval map is far better (queries cost O(k), not O(n)). With few queries, lazy grouping is simpler.

**The general tool.** An ordered map from interval start to interval end, with floor/ceiling lookups to find the
neighbours of a point or a new interval, is the standard structure for **dynamic interval sets**: calendars
(729, 731), range modules (715), and memory allocators.

## Approaches

### 1. Keep disjoint intervals in an ordered structure; merge with the neighbours on insert

**Complexity.** Java: `addNum` O(log n). Python list: O(log n) search plus O(n) shift. `getIntervals` O(k).

**Choose it when** asked this question.

<!-- code: sorted_intervals -->

### 2. Keep the distinct values sorted; build the intervals on demand

**Complexity.** `addNum` O(log n) (TreeSet) or O(1) (hash set); `getIntervals` O(n) or O(n log n).

**Choose it when** queries are rare.

<!-- code: sorted_values -->

## The general form

*Maintain a set of disjoint intervals under insertions:*

- 352 Data Stream as Disjoint Intervals (insert points).
- 57 Insert Interval (insert one interval into a sorted list).
- 715 Range Module (add, remove and query ranges).
- 729 / 731 / 732 My Calendar I-III (reject or count overlaps).
- 2276 Count Integers in Intervals (keep the covered length while merging).
- 128 Longest Consecutive Sequence (runs of consecutive values, offline, by hashing).

## Edge cases

- A value added twice, or already inside an interval.
- A value that bridges two intervals.
- Values arriving in descending order (extending to the left).
- The smallest value 0.

## Related problems

- 228 Summary Ranges, 57 Insert Interval, 715 Range Module, 729 My Calendar I.
