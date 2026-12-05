## The task

Start from `x = start`. In one operation, choose any `n` from `nums` and set `x` to `x + n`, `x − n` or `x XOR n`. You
may only operate while `0 ≤ x ≤ 1000`, but `x` may step outside that range (and then stop). Return the fewest
operations to reach `goal`, or −1.

## Background

**Only 1,001 values can be operated on.** BFS over them: each value is visited once. A result equal to `goal` ends the
search immediately, even if it is outside the range (it cannot be operated on further, but it does not need to be).

## Approaches

### 1. BFS from start; from x (only while 0 <= x <= 1000) try x + n, x - n and x XOR n for every n; stop as soon as a result equals goal, even outside the range

**Complexity.** O(1001 · len(nums)).

<!-- code: bfs_values -->

## The general form

*Fewest operations over a small set of values: BFS over the values.*

- 2059 Minimum Operations to Convert Number.
- 991 Broken Calculator.

## Edge cases

- A goal outside 0..1000.
- An unreachable goal.

## Related problems

- 991.
