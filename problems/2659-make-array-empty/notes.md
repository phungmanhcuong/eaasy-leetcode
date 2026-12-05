## The task

The numbers are distinct. Each operation: if the first number is the smallest, remove it; otherwise move it to the end.
Return how many operations it takes to empty the array.

## Background

**Numbers leave in increasing order.** Think of a pointer going round the array; the next number to remove is the next
smallest.

**When does extra work happen?** Each removal costs 1 operation. If the next smallest number lies **after**
the previous one, the pointer just keeps going forward. If it lies **before** the previous one, the pointer has to go
all the way round, and every number still in the array gets moved to the back once.

So the answer is `n` removals, plus `n − i` extra moves for each wrap-around that happens after `i` numbers are gone.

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
