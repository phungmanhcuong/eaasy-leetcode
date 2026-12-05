## The task

Count the *reverse pairs* of an array: pairs of indices `i < j` with `nums[i] > 2 · nums[j]`.

## Background

A variation of counting **inversions** (`nums[i] > nums[j]`, problem 315): the condition compares an earlier
element with **twice** a later one. Both standard methods apply, with one adjustment each.

**Merge sort: count before merging.** At a merge step the left half consists of earlier elements, the right
half of later ones, and both are sorted. For the left elements in increasing order, the right elements `r`
with `left > 2·r` form a **prefix** of the right half that only grows: a two-pointer pass counts all cross
pairs in linear time.

For plain inversions the counting can be woven into the merge loop itself, because the comparison used for
merging (`left > right`) is the counting condition. Here the two conditions **differ** (`left > 2·right` versus
`left ≤ right` for the merge), so counting is a **separate pass** in front of the ordinary merge. Mixing them
is the standard way to get this problem wrong.

**Fenwick tree over ranks.** Scan left to right, keeping the earlier elements in a Fenwick tree indexed by rank
(coordinate compression, as in problem 315). For the current `x`, the number of earlier elements greater than
`2x` is

```text
(number of earlier elements)  −  (number of earlier elements ≤ 2x)
```

and the count of earlier elements `≤ 2x` is a prefix query at the rank position of `2x`, found by binary search
in the sorted array of all values (`2x` itself need not be an element).

**Overflow.** `2 · nums[j]` exceeds 32 bits for large values of either sign: compute it in 64 bits.

**Negative numbers** make the condition unintuitive: `−5 > 2·(−5) = −10` is true, so equal negative elements
form reverse pairs. Nothing in the algorithms changes; only "optimisations" that assume positivity break.

## Approaches

### 1. Merge sort; before merging, count with two pointers the pairs across the halves

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** asked this question.

<!-- code: merge_sort -->

### 2. Fenwick tree over the compressed values, counting earlier elements greater than twice the current one

**Complexity.** O(n log n) time, O(n) space.

**Choose it when** the counts are needed online, element by element.

<!-- code: fenwick_tree -->

## The general form

See the table in [problem 315](../0315-count-of-smaller-numbers-after-self/README.md): *count pairs `i < j`
whose values satisfy an inequality.* The recipe for merge-sort counting when the condition is not the sort
order:

```text
sort both halves recursively → count cross pairs with a monotone two-pointer pass → merge as usual
```

It applies to 493 (`a[i] > 2·a[j]`), 327 (`lower ≤ P[j] − P[i] ≤ upper`) and 2426 (`a[i] − a[j] ≤ diff` after a
change of variables).

## Edge cases

- Values whose double overflows 32 bits.
- Negative numbers (equal negatives are pairs).
- Zeros (`0 > 0` is false).
- Sorted input in either direction.

## Related problems

- 315 Count of Smaller Numbers After Self, 327 Count of Range Sum, 2426, 912 Sort an Array.
