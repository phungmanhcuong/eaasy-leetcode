## The task

Same as [problem 3477](../3477-fruits-into-baskets-ii/README.md), with up to 10⁵ fruits and baskets: each fruit goes into the leftmost unused
basket that can hold it. Count the fruits left over.

## Background

**Find the leftmost big-enough basket fast.** A segment tree stores the largest capacity in each range of baskets. Starting at the root, go to the
left half if it has a basket big enough, otherwise to the right half. That reaches the leftmost fitting basket in O(log n). Then set it to 0 so it
is never used again.

## Approaches

### 1. A segment tree stores the largest capacity in each range of baskets; to place a fruit, walk down from the root, going left whenever the left half has a basket big enough; then set that basket to 0

**Complexity.** O(n log n).

<!-- code: leftmost_fit_tree -->

## The general form

*"Leftmost position with value at least x", with updates: walk down a max segment tree.*

- 3479 Fruits Into Baskets III.
- 2286 Booking Concert Tickets in Groups.

## Edge cases

- No basket fits.

## Related problems

- 3477, 2286.
