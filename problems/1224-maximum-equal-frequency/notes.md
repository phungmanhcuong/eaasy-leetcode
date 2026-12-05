## The task

Return the length of the longest **prefix** from which exactly one element can be removed so that every
remaining value occurs the same number of times (an empty remainder also counts as "all equal").

## Background

**Two levels of counting, maintained online.**

```text
count[v]   = occurrences of value v so far
values[c]  = number of distinct values that occur exactly c times        ("count of counts")
maxCount   = the largest count
```

Appending an element moves one value from count `c` to count `c + 1`: two updates of `values`. O(1) per
element.

**When is a prefix of length `L` good?** After removing one element all counts must be equal. Three
shapes:

1. **Every value occurs once** (`maxCount = 1`): remove any element.
2. **All values occur `maxCount` times, except one value that occurs exactly once**: remove that single
   element. Test: `values[maxCount] · maxCount + 1 = L`.
3. **One value occurs `maxCount` times and all others `maxCount − 1` times**: remove one copy of the
   frequent value. Test: `values[maxCount] = 1` and
   `(maxCount − 1) · (values[maxCount − 1] + 1) + 1 = L`.

(The case "a single distinct value" is covered by shape 3 with no other values, and "exactly one element"
by shape 1.)

**Why the equations suffice.** The total length is `Σ c · values[c]`. Each test asserts that the counts
named in it account for the whole prefix, so no other count can be present.

**Count-of-counts structures** appear in 1207 / 1647 (frequencies must be unique), 895 (maximum frequency
stack), 460 (LFU cache: buckets by frequency), 2671 (frequency tracker).

## Approaches

### 1. Maintain count per value and the number of values per count; a prefix is good in three recognisable situations

**Complexity.** O(n) time, O(n) space.

<!-- code: count_and_count_of_counts -->

## The general form

*Maintain frequencies and the histogram of frequencies under insertions:*

- 1224 Maximum Equal Frequency.
- 2671 Frequency Tracker.
- 895 Maximum Frequency Stack, 460 LFU Cache.
- 1207 Unique Number of Occurrences.
- 2423 Remove Letter To Equalize Frequency (the same test on one string).

## Edge cases

- All elements equal (remove one: still equal).
- All elements different.
- One value with exactly one occurrence among equal counts.
- A prefix that is good while the longer prefix is not.

## Related problems

- 2423, 2671, 895.
