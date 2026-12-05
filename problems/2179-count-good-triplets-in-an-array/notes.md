## The task

Two arrays are both orderings of `0..n−1`. A triplet of values is *good* if it appears in the same order in both
arrays. Count the good triplets.

## Background

**Turn it into one array.** Go through `nums1` and write down where each value sits in `nums2`. A good triplet is now
just an increasing triplet in this list.

**Count by the middle element.** For the middle one, multiply how many smaller values come **before** it by how many
bigger values come **after** it.

- "Smaller before" comes from a Fenwick tree (binary indexed tree) over the positions seen so far.
- "Bigger after" follows from it: there are `n − 1 − p` bigger positions in total, and `i − before` of them were
  already used before.

## Approaches

### 1. Write each value's position in nums2, in nums1 order; good triplets are increasing triplets of that list; for each middle element, (smaller ones before it) x (bigger ones after it), counted with a Fenwick tree

**Complexity.** O(n log n).

<!-- code: middle_element_bit -->

## The general form

See [problem 315](../0315-count-of-smaller-numbers-after-self/README.md): count smaller elements before each position with
a Fenwick tree; triplets multiply the counts on both sides of the middle.

- 2179 Count Good Triplets in an Array.
- 315 Count of Smaller Numbers After Self.
- 1395 Count Number of Teams.

## Edge cases

- Same order in both arrays (every triplet).

## Related problems

- 315, 1395.
