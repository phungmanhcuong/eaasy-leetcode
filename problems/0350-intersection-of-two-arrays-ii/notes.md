## The task

Return the intersection of two arrays **with multiplicities**: each value appears as many times as it occurs in
both arrays (the smaller of its two counts). Any order.

## Background

Problem 349 for **multisets**. A value with `c₁` copies in the first array and `c₂` in the second contributes
`min(c₁, c₂)` copies (the "sum of minima" of problem 299).

**Counts.** Count the first array in a hash map. Scan the second: whenever the current value still has a
positive count, output it and **decrement** the count. Decrementing pairs each copy from the second array with
one unused copy from the first; when the count reaches zero, further copies find no partner. Counting the
*smaller* array keeps the map small.

**Sort and merge.** After sorting, the two-pointer merge outputs a value whenever the heads are equal and
advances **both** pointers, which consumes one copy on each side: exactly the `min` rule, with no duplicate
handling needed (compare problem 349, where the duplicate had to be skipped).

**The follow-ups** are the reason this easy problem is asked:

- *Both arrays already sorted?* Use the merge: O(m + n) time, O(1) memory.
- *One array much smaller?* Count the small one and scan the large one; or, if the large one is sorted, binary
  search in it (advancing a lower bound to respect multiplicities).
- *The second array is on disk and does not fit in memory?* If the first fits, keep its count map in memory and
  **stream** the second array through it once. If neither fits, sort both externally and merge them in chunks.

## Approaches

### 1. Count one array; consume the counts while scanning the other

**Complexity.** O(m + n) expected time, O(min(m, n)) space.

**Choose it when** asked this question.

<!-- code: count_map -->

### 2. Sort both, merge with two pointers

**Complexity.** O(m log m + n log n) time, O(1) extra besides sorting (copies are made here to keep the inputs).

**Choose it when** the inputs are sorted, or for the external-memory follow-up.

<!-- code: sort_two_pointers -->

## The general form

See the tables in [problem 349](../0349-intersection-of-two-arrays/README.md) (set operations) and
[problem 299](../0299-bulls-and-cows/README.md) (what two multisets have in common).

## Edge cases

- No common value.
- Different numbers of copies on the two sides (in either direction).
- Identical arrays.

## Related problems

- 349 Intersection of Two Arrays, 1002 Find Common Characters, 383 Ransom Note, 2248.
