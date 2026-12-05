## The task

Stones lie in a river at increasing positions (the first at 0). A frog starts on the first stone and its first
jump must be 1 unit. If its last jump was `k` units, the next must be `k − 1`, `k` or `k + 1` units, forwards,
landing on a stone. Decide whether the frog can reach the last stone.

## Background

**The position alone is not a state.** Whether the frog can continue from a stone depends on **how it arrived**:
the length of the last jump determines the three possible next jumps. The state is the pair

```text
(stone, length of the jump that landed on it)
```

**How many states?** The i-th jump is at most `i` units long (the length grows by at most 1 per jump, starting
from 1), so on the stone with index `i` the last jump is at most `i`. At most O(n²) states in total, each with
three transitions: O(n²) for n ≤ 2000.

**Forward DP with sets.** For each stone keep the **set of jump lengths that can land on it**. Process the stones
from left to right; for each recorded length `k`, try `k − 1`, `k`, `k + 1`: if a stone exists at that distance
(a hash lookup by position), add the jump length to that stone's set. The last stone is reachable when its set
is non-empty. Seeding the first stone with a "jump of 0" makes the rule produce exactly the mandatory first
jump of 1 (`−1` and `0` are discarded as non-positive).

**Top-down with a memo.** `reach(stone, k)`: try the three next lengths, recursing when a stone is there.
Without the memo the search is exponential (the same state is reached along many paths); with it each state is
solved once.

**Positions are sparse.** Stone positions go up to 2³¹ − 1, so nothing can be indexed by position in an array:
a hash map (position → stone) connects "current position + jump length" to a stone.

**The pattern.** *When the allowed moves depend on the previous move, put the previous move into the state.*
The same enlargement solves 1306-style jump games with constraints, 935 Knight Dialer, 1824 (lane + position),
and "no two consecutive equal choices" DPs.

## Approaches

### 1. For every stone, the set of jump lengths that can land on it

**Complexity.** O(n²) time and space in the worst case.

**Choose it when** asked this question.

<!-- code: jump_sets -->

### 2. Depth-first search over (stone, last jump) with a memo

**Complexity.** O(n²) states, three transitions each.

**Choose it when** you prefer to write the rule as a recursion; it stops as soon as a path is found.

<!-- code: memo_dfs -->

## The general form

*Reachability where the state must include the last move:*

| Problem | State |
|---|---|
| 55 Jump Game | position only (a reachable prefix suffices) |
| 403 Frog Jump | (stone, last jump length) |
| 1340 Jump Game V, 1696 Jump Game VI | position, with a best value |
| 1654 Minimum Jumps to Reach Home | (position, was the last jump backwards?) |
| 935 Knight Dialer, 688 Knight Probability | (cell, moves left) |

## Edge cases

- The second stone is not at position 1 (the first jump cannot be made).
- A gap wider than any possible jump.
- A path that needs a shorter jump first in order to hit a later stone.
- Very large positions (no arrays indexed by position).

## Related problems

- 55 Jump Game, 45 Jump Game II, 1654 Minimum Jumps to Reach Home, 1340 Jump Game V.
