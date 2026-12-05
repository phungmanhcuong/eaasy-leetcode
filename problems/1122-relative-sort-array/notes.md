## The task

`arr2` has distinct values, all present in `arr1`. Sort `arr1` so that its elements follow the **relative
order of `arr2`**; elements not in `arr2` come at the end in ascending order.

## Background

**A sort with a two-level key.** Give every value a rank: its index in `arr2`, or a rank larger than all of
those if it is absent. Sort by `(rank, value)`:

- values of `arr2` have distinct ranks, so the second component never matters for them;
- absent values share the last rank and are ordered by value.

**Counting sort.** Values are bounded by 1000: count them, write out the counts in the order of `arr2`,
then sweep the remaining counts in increasing value. O(n + m + V), no comparisons.

**Custom orderings in general.** A comparator (or key) can encode any total order: an explicit rank table
(791 custom sort string, 953 alien dictionary), several criteria in priority order (937 log files, 1636
sort by increasing frequency), or a derived quantity (179 largest number). In Java, sorting primitives with
a comparator requires boxing (`Integer[]`) or sorting indices.

## Approaches

### 1. Count the values (0..1000); emit them in the order of arr2, then the rest in ascending order

**Complexity.** O(n + m + V) time, O(V) space.

**Choose it when** the value range is small.

<!-- code: counting_sort -->

### 2. Sort with the key (rank in arr2, value): elements absent from arr2 get the largest rank

**Complexity.** O(n log n) time.

**Choose it when** values are unbounded.

<!-- code: sort_with_rank_key -->

## The general form

*Sort by a rank given by another sequence:*

- 1122 Relative Sort Array.
- 791 Custom Sort String.
- 953 Verifying an Alien Dictionary.
- 1636 Sort Array by Increasing Frequency, 451 Sort Characters By Frequency.
- 937 Reorder Data in Log Files.

## Edge cases

- All values of `arr1` occur in `arr2`.
- Values outside `arr2` with duplicates.
- The values 0 and 1000 (array bounds).

## Related problems

- 791 Custom Sort String, 1636, 75 Sort Colors.
