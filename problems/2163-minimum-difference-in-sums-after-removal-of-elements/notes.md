## The task

The array has `3n` numbers. Remove any `n` of them. Of the `2n` left (in their order), the first `n` form part one and
the last `n` form part two. Minimise (sum of part one) − (sum of part two).

## Background

**Pick a cut point.** Part one comes from the numbers left of the cut, part two from the numbers right of it. To make
the difference small, part one should be the `n` **smallest** numbers on the left and part two the `n` **largest** on the
right. The cut can be anywhere from index `n` to index `2n`.

**Best-n sums for every cut with heaps.** Going left to right, keep the `n` smallest in a max-heap: when it grows past
`n`, drop its largest. That gives "sum of the `n` smallest" for every prefix. Going right to left with a min-heap gives
"sum of the `n` largest" for every suffix. Then try every cut.

## Approaches

### 1. Pick a cut point; the first part comes from the left of it and should be the n smallest there, the second from the right and should be the n largest there; a max-heap gives the smallest-n sum for every prefix, a min-heap the largest-n sum for every suffix

**Complexity.** O(n log n).

<!-- code: two_heaps -->

## The general form

*"Best k from the left of a cut, best k from the right": heaps give the best-k sum for every prefix and suffix.*

- 2163 Minimum Difference in Sums After Removal of Elements.
- 1383 Maximum Performance of a Team.

## Edge cases

- `n = 1`.
- Sums above 32 bits.

## Related problems

- 1383.
