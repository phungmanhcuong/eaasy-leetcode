## The task

Decide whether the numbers of occurrences of the distinct values of an array are all different.

## Background

**Two hash structures in sequence.** First a frequency map `value → count`; then a set of the counts. The
answer is yes iff the set has as many elements as the map has keys (equivalently: no count is inserted
twice).

**"Frequencies of frequencies"** is a recurring second-level view of data: 1647 (minimum deletions to make
frequencies unique), 1224 (maximum equal frequency: count of counts maintained online), 451 / 347 (sort or
bucket by frequency), 1481, 2284.

## Approaches

### 1. Count the occurrences of every value and check that all the counts are different

**Complexity.** O(n) time, O(n) space.

<!-- code: counts_must_be_distinct -->

## The general form

*Questions about the multiset of frequencies:*

- 1207 Unique Number of Occurrences.
- 1647 Minimum Deletions to Make Character Frequencies Unique.
- 1224 Maximum Equal Frequency.
- 347 Top K Frequent Elements, 451 Sort Characters By Frequency.

## Edge cases

- One element.
- All elements equal (a single count).
- Two values with the same count.

## Related problems

- 1647, 1224, 347.
