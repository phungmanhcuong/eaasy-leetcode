## The task

Fruits lie at sorted positions on a line. You start at `startPos` and can walk at most `k` steps (left or right,
turning as you like), collecting all fruit at every position you reach. Return the most fruit.

## Background

**You always collect a stretch `[L, R]`.** To cover it you walk to one end, turn, and walk to the other. Going to the
**nearer** end first is cheaper: the cost is `(R − L)` plus the shorter distance from the start to an end. (If the
start is outside the stretch, stretch it to include the start.)

**Sliding window.** As `R` moves right, the cost only grows, so `L` only needs to move right too. Keep the fruit total
of the window.

## Approaches

### 1. Slide a window over the fruit positions; covering [L, R] from start costs (R - L) plus the shorter of the two distances from start to an end (you go there first and turn back); shrink the window while that cost is above k

**Complexity.** O(n).

<!-- code: window_of_positions -->

## The general form

*Best stretch under a cost that grows with the stretch: sliding window.*

- 2106 Maximum Fruits Harvested After at Most K Steps.
- 1838 Frequency of the Most Frequent Element.

## Edge cases

- `k = 0` (only the start position).
- No fruit within reach.

## Related problems

- 1838.
