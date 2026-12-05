## The task

You start at `(0, 0)` on an infinite grid and want to reach `target`. Ghosts start at given points. Each turn,
you and every ghost may move one step in a cardinal direction or stay; all move simultaneously. You escape if
you reach the target **before** any ghost reaches you (arriving at the same time as a ghost counts as caught).
Decide whether escape is possible whatever the ghosts do.

## Background

A pursuit game that reduces to comparing distances.

**Claim.** You can escape **iff every ghost's Manhattan distance to the target is strictly greater than
yours**.

- *If some ghost is at least as close to the target as you are*, it walks straight to the target and waits. You
  need at least your distance in turns to arrive, by which time the ghost is there: caught (or tied, which is
  the same).
- *If you are strictly closer than every ghost*, walk straight to the target along a shortest path. Suppose a
  ghost intercepted you at some point `P` on the way at time `t`. Then the ghost reached `P` within `t` steps
  and could continue from `P` to the target exactly as you would, arriving no later than you: contradicting
  that its distance to the target is greater than yours (triangle inequality:
  `d(ghost, target) ≤ d(ghost, P) + d(P, target) ≤ t + d(P, target) = d(you, target)`).

So the ghosts' best strategy is simply to defend the target, and intercepting you en route never works better.

**Manhattan distance** `|x₁ − x₂| + |y₁ − y₂|` is the number of steps between two cells when moves are
horizontal or vertical: the natural metric of grid problems (1266 uses the Chebyshev metric for diagonal
moves).

**The lesson.** A game with simultaneous moves and many agents looks like a minimax search; a
**strategy-stealing / triangle-inequality argument** collapses it to one comparison per ghost. Before
simulating a game, ask what the opponent's simplest strong strategy is and whether it already decides the
outcome (292, 877, 1025).

## Approaches

### 1. You escape exactly when you are strictly closer to the target than every ghost

**Complexity.** O(number of ghosts) time, O(1) space.

<!-- code: compare_distances_to_target -->

## The general form

*Games decided by an invariant or a dominant strategy instead of search:*

- 789 Escape The Ghosts (distance to the goal).
- 292 Nim Game, 1025 Divisor Game, 877 Stone Game (parity / symmetry arguments).
- 1266 Minimum Time Visiting All Points (Chebyshev distance).
- 1728 Cat and Mouse II, 913 Cat and Mouse (when no shortcut exists: search over game states).
- 2038 Remove Colored Pieces if Both Neighbors are the Same Color.

## Edge cases

- A ghost exactly as far from the target as you (caught: ties lose).
- A ghost already on the target.
- The target at the origin (you are already there: distance 0, and no ghost can have distance below 1 unless it
  sits on the target).
- Ghosts on the far side of you (irrelevant unless closer to the target).

## Related problems

- 1266 Minimum Time Visiting All Points, 292 Nim Game, 913 Cat and Mouse.
