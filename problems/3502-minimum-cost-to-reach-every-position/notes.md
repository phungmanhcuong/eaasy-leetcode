## The task

You stand at the back of a line of `n` people. Swapping with the person in front of you at position `i` costs `cost[i]`; swapping with someone
behind you is free. For each position `i`, return the least cost to get there.

## Background

**Pay once, then walk back for free.** Pay the cheapest person at or before position `i` to jump straight to them (you may swap with anyone in
front), then move back to `i` with free swaps. So the answer is the smallest cost among positions `0..i`.

## Approaches

### 1. To reach position i you pay one person at or before i to swap with you, then move back for free; so the answer for i is the smallest cost among positions 0..i

**Complexity.** O(n).

<!-- code: prefix_min -->

## The general form

*"Cheapest way to reach i, where reaching further is free to undo": a prefix minimum.*

- 3502 Minimum Cost to Reach Every Position.
- 121 Best Time to Buy and Sell Stock.

## Edge cases

- Costs that only go up (the first cost everywhere).

## Related problems

- 121.
