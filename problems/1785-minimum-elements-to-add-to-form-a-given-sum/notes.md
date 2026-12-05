## The task

Every number in `nums` has absolute value at most `limit`. Add as few numbers as possible (each also within
`limit`) so the sum becomes `goal`.

## Background

**Each added number can close at most `limit` of the gap.** The gap is `|goal − sum|`, so we need
`gap / limit`, rounded up. Use 64-bit numbers: the sum and gap can exceed 32 bits.

## Approaches

### 1. The gap is |goal - sum|; each added number closes at most `limit` of it, so the answer is the gap divided by limit, rounded up

**Complexity.** O(n).

<!-- code: ceil_gap -->

## The general form

*How many pieces of at most L to cover a gap G: `ceil(G / L)`.*

- 1785 Minimum Elements to Add to Form a Given Sum.
- 1760 Minimum Limit of Balls in a Bag.

## Edge cases

- Already at the goal (0).
- A gap beyond 32 bits.

## Related problems

- 1760.
