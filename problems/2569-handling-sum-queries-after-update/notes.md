## The task

`nums1` holds 0s and 1s. Queries:

1. flip every value of `nums1` in `[l, r]` (0 ↔ 1);
2. for every `i`, add `nums1[i] · p` to `nums2[i]`;
3. report the sum of `nums2`.

## Background

**Query 2 only needs the number of 1s.** It raises the sum of `nums2` by `p · (number of 1s in nums1)`. So keep the sum of
`nums2` as one number, and the count of 1s in `nums1` in a data structure.

**Range flips need a segment tree with lazy updates.** Flipping a segment turns its count of 1s into `length − ones`. Instead
of flipping every element, mark the segment's node as "flipped" and push the mark to its children only when a later update
needs to go inside it.

## Approaches

### 1. Only the count of 1s in nums1 matters for type-2 queries: keep it in a segment tree that can flip a range lazily (ones become length - ones); keep the sum of nums2 and add p * (number of 1s) on each type-2 query

**Complexity.** O((n + q) log n).

<!-- code: flip_tree -->

## The general form

*Range updates with range queries: a segment tree with lazy marks.*

- 2569 Handling Sum Queries After Update.
- 307 Range Sum Query - Mutable.

## Edge cases

- Flipping the same range twice (back to the start).
- Sums above 32 bits.

## Related problems

- 307.
