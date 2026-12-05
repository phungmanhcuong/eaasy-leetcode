## The task

Hire `k` workers in `k` rounds. Each round, look only at the first `candidates` and the last `candidates` workers still
waiting, and hire the cheapest (the smallest index on ties). Return the total cost.

## Background

**One heap for both ends.** Put the two candidate groups into a heap ordered by (cost, index). Hire from the top. Then
refill from the end the hired worker came from, so each side always shows `candidates` workers. When the two sides meet,
every remaining worker is already in the heap.

## Approaches

### 1. Keep the first `candidates` and last `candidates` workers in one heap ordered by (cost, index); each round hire the top, then refill from the side it came from

**Complexity.** O((k + candidates) log candidates).

<!-- code: two_end_heap -->

## The general form

*Repeatedly take the best from two shrinking ends: a heap with refills from the matching side.*

- 2462 Total Cost to Hire K Workers.
- 1423 Maximum Points You Can Obtain from Cards.

## Edge cases

- The two candidate groups overlap (each worker enters once).
- Ties in cost.

## Related problems

- 1423.
