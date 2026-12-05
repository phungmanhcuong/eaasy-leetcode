## The task

You start just left of index 0 and make at most `m` moves. Each move goes one step left or right (staying inside the array after the first move)
and adds `points[i]` to the score of the index you land on. Make the smallest score as large as possible and return it.

## Background

**Binary search the answer `X`.** If every score can reach `X`, it can also reach anything smaller.

**Counting moves for a given `X`.** Index `i` needs `ceil(X / points[i])` visits. Walk from left to right:

- step onto each index once (1 move);
- if it still needs visits, bounce to the next index and back: 2 moves per bounce, and each bounce also gives the next index one visit for free;
- the last index can be skipped if bounces already gave it enough visits.

Bouncing forward is never worse than coming back later, because the walk has to pass the next index anyway.

## Approaches

### 1. Binary search the smallest score X; index i needs ceil(X / points[i]) visits; walk left to right, step onto each index once, and make up any missing visits by bouncing to the next index and back (2 moves each, which also gives the next index a visit); count the moves

**Complexity.** O(n log(m · max)).

<!-- code: search_and_bounce -->

## The general form

*"Maximise the minimum" with a counting check: binary search the answer, then a greedy pass counts the cost.*

- 3449 Maximize the Minimum Game Score.
- 1552 Magnetic Force Between Two Balls.

## Edge cases

- Fewer moves than indexes (0).

## Related problems

- 1552.
