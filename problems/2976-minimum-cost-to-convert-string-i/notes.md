## The task

You may change letter `original[i]` into `changed[i]` for `cost[i]`, as often as you like. Return the cheapest way to turn `source`
into `target`, or −1.

## Background

**Letters form a small graph.** 26 nodes, and an edge for each allowed change. Turning `a` into `d` might be cheapest through other
letters (`a → c → d`).

**Floyd-Warshall** finds the cheapest path between every pair of letters (26³ steps). Then add up the cost for each position. If one
position is impossible, the answer is −1.

## Approaches

### 1. Treat the 26 letters as a graph with a cost for each allowed change; Floyd-Warshall gives the cheapest way to turn any letter into any other (through other letters); add those costs over the positions

**Complexity.** O(26³ + n + m).

<!-- code: letter_floyd -->

## The general form

*Cheapest conversions with chains: all-pairs shortest paths on the small set of symbols.*

- 2976 Minimum Cost to Convert String I.
- 2977 Minimum Cost to Convert String II.

## Edge cases

- Equal letters cost 0.
- A letter with no path (−1).

## Related problems

- 2977.
