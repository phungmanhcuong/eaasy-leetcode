## The task

Build a sequence that starts at 0, has no negative numbers, changes by at most `diff[i]` between positions `i` and `i + 1`, and stays under the given
caps at some positions. Make its largest value as big as possible and return it.

## Background

**Each position has an upper limit.** It is its own cap, but also at most a neighbour's limit plus the allowed step between them. Two passes push the
limits through: left to right, then right to left.

**The limits are reachable together.** After both passes, neighbouring limits differ by at most the allowed step, so setting every position to its
limit is a valid sequence. Its largest value is the answer.

## Approaches

### 1. Each spot has an upper limit: its restriction, and also what its neighbours allow (a neighbour's limit plus the step between them); a pass left to right and a pass right to left push these limits through, and the largest limit is reachable

**Complexity.** O(n + r).

<!-- code: forward_and_backward -->

## The general form

*Caps plus "neighbours differ by at most d": tighten the caps in one pass each way.*

- 3796 Find Maximum Value in a Constrained Sequence.
- 1840 Maximum Building Height.

## Edge cases

- A cap of 0 near the end.

## Related problems

- 1840.
