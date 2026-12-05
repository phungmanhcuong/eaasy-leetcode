## The task

A list of disjoint intervals is sorted by start. Insert one new interval, merging where it overlaps, and return
the list, still sorted and disjoint.

## Background

Sorting the list again and running problem 56 would work in O(n log n), but it throws away what is given: the
list is **already sorted and disjoint**. Relative to the new interval `[s, e]`, the existing intervals therefore
come in three consecutive groups:

```text
[ ends before s ] [ overlaps [s, e] ] [ starts after e ]
   copy as is        absorb: min/max      copy as is
```

Because the intervals are disjoint and sorted, both their starts and their ends are increasing. So the two group
borders are borders of **monotone predicates** ("end < s", "start ≤ e") and can be found by binary search, and
of the overlapping group only the first and last member decide the merged bounds.

The overlap test for the middle group, written without the first group: an interval that is not entirely before
overlaps as long as its start is `≤ e`.

## Approaches

### 1. One pass: before, overlapping, after

Three loops over one index, one per group.

**Complexity.** Time O(n), space O(n) for the output.

**Choose it when** asked this question.

<!-- code: three_phases -->

### 2. Binary search for the overlapped range

Find `first` (first interval with `end ≥ s`) and `after` (first interval with `start > e`) by binary search, then
splice.

**Complexity.** O(log n) to locate; building the output array is still O(n). With a balanced tree or a linked
structure the whole insertion becomes O(log n + k) for k absorbed intervals, which is how interval sets are kept
in practice (715 Range Module, 352 Data Stream as Disjoint Intervals).

**Choose it when** insertions repeat on a large set, or as the lead-in to those design problems.

> [!NOTE]
> Python's `bisect` functions take a `key` argument since 3.10; the key is applied to the list elements, not to
> the searched value.

<!-- code: binary_search -->

## The general form

See the table in [problem 56](../0056-merge-intervals/README.md). This problem is the *online* form of merging:
keep a sorted disjoint set and add one interval at a time.

- 715 Range Module, 352 Data Stream as Disjoint Intervals, 729 My Calendar I: the same insertion on a sorted map.
- 1272 Remove Interval: the inverse (cut a piece out), with the same three groups.

## Edge cases

- Empty list; the new interval before all or after all.
- The new interval in a gap (nothing absorbed), inside one interval, or covering all.
- Touching ends on either side.

## Related problems

- 56 Merge Intervals, 715 Range Module, 352 Data Stream as Disjoint Intervals, 986 Interval List Intersections.
