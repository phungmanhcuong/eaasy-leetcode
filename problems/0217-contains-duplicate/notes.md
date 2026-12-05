## The task

Decide whether any value appears at least twice in an array.

## Background

The smallest problem that shows the two standard ways to detect repeated values. Both replace the O(n²)
comparison of all pairs.

**Hashing: "have I seen this before?"** A hash set answers membership in expected O(1). Walk the array once;
the first value already in the set is a duplicate. O(n) time, O(n) memory, and the scan stops at the first
repeat.

**Sorting: bring equal values together.** After sorting, equal values are adjacent, so one pass comparing
neighbours finds any duplicate. O(n log n) time; extra memory only what the sort uses.

The two are the general options whenever elements must be *matched with equal elements*: hashing costs memory
and gives linear time; sorting costs a log factor and reorders (or copies) the data. Which is better depends on
what else the problem needs: positions (hashing keeps them, sorting loses them unless indices are sorted),
nearness in value (sorting helps, hashing does not), streaming (hashing works online).

In Python, `len(set(nums)) != len(nums)` is the one-line form of the first approach; it always scans the whole
array.

## Approaches

### 1. Hash set of the values seen

**Complexity.** O(n) expected time, O(n) space.

**Choose it when** asked this question.

<!-- code: hash_set -->

### 2. Sort, then compare neighbours

**Complexity.** O(n log n) time. The copy keeps the caller's array unchanged; sorting in place would save the
memory.

**Choose it when** memory is tight, or the data must be sorted anyway.

<!-- code: sort_neighbours -->

## The general form

*Detect or count repeated values:*

| Problem | Extra condition | Tool |
|---|---|---|
| 217 Contains Duplicate | none | set |
| 219 Contains Duplicate II | indices at most k apart | map of last positions, or a sliding set |
| 220 Contains Duplicate III | indices at most k apart, values at most t apart | sliding window with buckets or an ordered set |
| 136 / 137 / 260 Single Number | everything else repeats | XOR and bit counting |
| 287 Find the Duplicate Number, 442 Find All Duplicates | values in 1..n | index as hash, cycle detection |
| 242 Valid Anagram, 49 Group Anagrams | compare multisets | counts or sorted keys |

## Edge cases

- A single element.
- The duplicate values far apart.
- Negative numbers and zero.

## Related problems

- 219 Contains Duplicate II, 220 Contains Duplicate III, 136 Single Number, 287 Find the Duplicate Number.
