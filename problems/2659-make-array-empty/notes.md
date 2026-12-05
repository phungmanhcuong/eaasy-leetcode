## The task

The numbers are distinct. Each operation: if the first number is the smallest, remove it; otherwise move it to the end.
Return how many operations it takes to empty the array.

## Background

**Numbers leave in increasing order.** Think of a pointer going round the array; the next number to remove is the next
smallest.

**When does extra work happen?** If the next smallest number lies **after** the previous one, the pointer just moves on to
it, and everything between was already moved... until we count it right. Precisely: going round the circle once moves
every number still in the array to the back once. That full round is needed exactly when the next smallest lies **before**
the previous one in the original array.

So: `n` removals, plus, for each such wrap-around after `i` numbers were removed, `n − i` moves.

## Approaches

### 1. Numbers are removed in increasing order; the scan pointer only goes round again when the next smallest sits before the previous one; each such wrap-around costs one extra pass over the numbers still left

**Complexity.** O(n log n).

<!-- code: count_passes -->

## The general form

*Rotating queues: count full rounds instead of simulating each step.*

- 2659 Make Array Empty.
- 2073 Time Needed to Buy Tickets.

## Edge cases

- Already sorted (n operations).
- Sorted backwards.

## Related problems

- 2073.
