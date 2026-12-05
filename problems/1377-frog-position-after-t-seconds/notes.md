## The task

A frog starts at vertex 1 of a tree. Every second it jumps to a random **unvisited** neighbour (each equally
likely). If there is none, it stays where it is forever. What is the probability that the frog is on
`target` after exactly `t` seconds?

## Background

**In a tree there is only one path to the target.** The frog never goes back, so it reaches the target only
along that path, and the probability is the product of `1 / (number of choices)` at each vertex on the way.

**Walk from vertex 1, sharing out the probability.** Carry `(vertex, time, probability)`. At each vertex
divide the probability evenly among the unvisited neighbours.

**The timing rule at the target.** The frog is on the target at time `t` if

- it **arrives exactly** at time `t`, or
- it arrives **earlier** and **has nowhere else to go** (it is stuck there).

If it arrives earlier but still has unvisited neighbours, it jumps away: probability 0. If it would arrive
after `t`, also 0.

**Related probability walks:** 688 (knight probability), 837, 1227.

## Approaches

### 1. Walk from vertex 1, splitting the probability evenly among unvisited neighbours; at the target the frog must be stuck or arrive exactly at time t

**Complexity.** O(n) time and space.

<!-- code: walk_with_probability -->

## The general form

*Probabilities of a random walk on a tree: multiply the chances along the unique path.*

- 1377 Frog Position After T Seconds.
- 688 Knight Probability in Chessboard.
- 837 New 21 Game.

## Edge cases

- The target is a leaf and `t` is larger than needed (stuck: keeps the probability).
- The target is an inner vertex reached early (the frog leaves: 0).
- The target is vertex 1 itself.
- Not enough time to reach the target.

## Related problems

- 688, 837.
