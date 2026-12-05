## The task

Handle two kinds of queries: add `val` to every number in `nums2[x..y]`, or count the pairs `(j, k)` with `nums1[j] + nums2[k] == tot`. `nums1` has at
most 5 numbers.

## Background

**Counting pairs.** For each of the (at most 5) numbers `a` in `nums1`, count how many numbers in `nums2` equal `tot − a`.

**Blocks.** Cut `nums2` into blocks of about √n numbers. Each block keeps:

- a count of the values stored in it;
- one *pending* amount that has been added to the whole block but not written into its values.

A range add changes the two partial blocks at its ends one number at a time (fixing their counts), and only raises the pending amount of each full
block in between. To count a value `v`, ask each block for its count of `v − pending`.

Both kinds of query cost about √n block steps, instead of n.

## Approaches

### 1. Cut nums2 into blocks of about sqrt(n) numbers; each block keeps a count of its values and one pending 'add' for the whole block; a range add touches the two end blocks one by one and only bumps the pending add of the blocks in between; a pair count asks every block how many of its values equal tot - nums1[j]

**Complexity.** O(√n) per update, O(|nums1| · √n) per count.

<!-- code: blocks_with_counts -->

## The general form

*Range updates plus "how many equal v" questions: square-root blocks with a count map and a lazy add per block.*

- 3943 Number of Pairs After Increment.
- 1865 Finding Pairs With a Certain Sum.

## Edge cases

- Repeated numbers in `nums1` (each index counts separately).
- Values growing past 2³¹ after many adds (use 64-bit integers).

## Related problems

- 1865.
