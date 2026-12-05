## The task

A ring of letters can be rotated one position clockwise or anticlockwise per step; the letter at the top (12
o'clock, initially `ring[0]`) is selected by pressing a button, which also counts as a step. Return the minimum
number of steps to spell `key`.

## Background

**Why greedy fails.** A letter may occur several times on the ring. Rotating to the **nearest** copy is cheapest
now and may leave the ring badly placed for the letters that follow. A choice that affects later costs calls
for dynamic programming.

**State.** What matters after spelling a prefix of the key is **where the ring stands**, and it always stands on
an occurrence of the last letter spelled. So:

```text
cost[k][p] = fewest rotation steps to spell key[0 … k] ending with ring position p at the top
             (p ranges over the positions where ring[p] == key[k])
```

**Transition.** To arrive at position `p` for letter `k`, the ring was at some position `q` of letter `k − 1`
and was rotated the shorter way round:

```text
cost[k][p] = min over q of  cost[k−1][q] + dist(q, p),        dist(q, p) = min(|p − q|, n − |p − q|)
```

The start is "position 0 with cost 0" before any letter. The answer is the minimum over the last layer **plus
`len(key)`** for the button presses, which are the same in every solution and can be added at the end.

**The picture: a layered graph.** One layer per key letter, one node per occurrence of that letter on the ring,
edges between consecutive layers weighted by circular distance. The answer is the shortest path through the
layers. Because the graph is layered, a plain DP sweep is the shortest-path algorithm; only the previous layer
is needed, so memory is O(ring length).

**Circular distance** `min(d, n − d)` is the one formula to get right; it appears in every problem on a ring
(1320, 2515).

Complexity: for each key letter, (occurrences of this letter) × (occurrences of the previous letter) ≤ r²:
100 × 100 × 100 = 10⁶ at the limits.

## Approaches

### 1. DP layer by layer: cheapest way to have each occurrence of the current key letter at the top

**Complexity.** O(k · r²) time in the worst case (all letters equal), O(r) space.

**Choose it when** asked this question.

<!-- code: dp_by_key_letter -->

### 2. Recursion on (key index, ring position) with a memo

**Complexity.** O(k · r) states, O(r) transitions each.

**Choose it when** deriving the solution top-down.

<!-- code: memo_dfs -->

## The general form

*A sequence of tasks, each with several places where it can be done; moving between places costs:* a layered
shortest path, solved by DP over (task index, place).

- 514 Freedom Trail (letters on a ring).
- 1320 Minimum Distance to Type a Word Using Two Fingers (state = positions of both fingers).
- 2515 Shortest Distance to Target String in a Circular Array (a single query: just the circular distance).
- 1575 Count All Possible Routes, 1928 (states = city and remaining resource).
- 120 Triangle, 931 Minimum Falling Path Sum (the grid versions of a layered DP).

## Edge cases

- A ring of one letter (only button presses).
- The same key letter twice in a row (no rotation needed the second time).
- A letter with several copies, where the nearest is the wrong choice.
- Going anticlockwise across position 0.

## Related problems

- 1320 Minimum Distance to Type a Word Using Two Fingers, 2515, 931 Minimum Falling Path Sum, 72 Edit Distance.
