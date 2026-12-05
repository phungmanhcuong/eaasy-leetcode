## The task

Chips lie at integer positions. Moving a chip by **2** costs 0; moving it by **1** costs 1. Return the
minimum cost to bring all chips to the same position.

## Background

**Free moves define equivalence classes.** With steps of ±2 at no cost, a chip can reach every position of
the **same parity** for free. So all chips at even positions can be stacked on one even position at cost
0, and all odd chips on one odd position at cost 0.

**Two piles remain,** on neighbouring positions (one even, one odd). Merging them costs 1 per chip moved:
move the **smaller** pile.

```text
answer = min(number of chips at odd positions, number of chips at even positions)
```

**The actual coordinates do not matter**, only their parities: a strong hint whenever some operation is
free.

**Invariant thinking** ("what cannot be changed for free?") also decides 1247 (swaps between strings), 2038
(colour removal game), 1404, 319 (bulb switcher), 1025 (divisor game).

## Approaches

### 1. Moving by 2 is free, so all chips of one parity can be gathered at no cost; pay 1 for each chip of the smaller parity class

**Complexity.** O(n) time, O(1) space.

<!-- code: count_parities -->

## The general form

*Free operations partition the items into classes; the cost is what it takes to merge the classes.*

- 1217 Minimum Cost to Move Chips to The Same Position (parity classes).
- 462 Minimum Moves to Equal Array Elements II (no free moves: the median).
- 2033 Minimum Operations to Make a Uni-Value Grid (classes modulo x).
- 1247 Minimum Swaps to Make Strings Equal.

## Edge cases

- All chips of the same parity (0).
- One chip.
- Very large positions (irrelevant: only the parity is used).

## Related problems

- 462, 2033, 1247.
