## The task

From a point `(x, y)` one move leads to `(x + y, y)` or `(x, x + y)`. Decide whether `(tx, ty)` can be reached
from `(sx, sy)`; all coordinates are between 1 and 10⁹.

## Background

**Forwards the tree branches; backwards it does not.** From the start there are two moves at every step: 2ᵏ
points after `k` moves. But every point has **at most one predecessor**: since coordinates are positive, the
larger coordinate must be the one that was just increased:

```text
(tx, ty) with tx > ty   came from   (tx − ty, ty)
(tx, ty) with ty > tx   came from   (tx, ty − tx)
(a, a)                  has no predecessor
```

So walk **backwards from the target** along the unique path and see whether it passes through the start. This
is the standard trick whenever the reverse of a process is deterministic (problems 991, 2139, 1553).

**The path is Euclid's algorithm.** Repeated subtraction of the smaller from the larger is the subtractive
GCD algorithm; it can take 10⁹ steps (`(1, 10⁹)`). Replace a run of equal subtractions by one **modulo**:
`tx %= ty` undoes all consecutive `x`-steps at once. Now the number of iterations is logarithmic.

**Do not jump past the start.** The modulo may skip over `(sx, sy)`. So reduce only while **both** coordinates
are strictly above the start's; when one coordinate has reached its start value, the other must be reachable
by subtracting whole multiples of it:

```text
tx == sx:   need ty ≥ sy and (ty − sy) divisible by sx
ty == sy:   need tx ≥ sx and (tx − sx) divisible by sy
```

If neither coordinate matches after the loop, the start has been passed: false.

**Why the answer is unique.** Because predecessors are unique, the set of points that can reach the target is
exactly one chain; the start either is on it or is not. No search, no memo.

## Approaches

### 1. Go back from the target: the larger coordinate was produced by adding the smaller one; undo many steps at once with %

**Complexity.** O(log max(tx, ty)) time, O(1) space.

**Choose it when** asked this question.

<!-- code: backwards_with_modulo -->

### 2. The same idea undoing one step at a time

**Complexity.** Up to max(tx, ty) steps (marked slow); shows the reasoning before the optimisation.

<!-- code: backwards_by_subtraction -->

## The general form

*Run the process in reverse when the reverse step is forced:*

- 780 Reaching Points (the larger coordinate was added to).
- 991 Broken Calculator (from the target: halve if even, else add 1).
- 2139 Minimum Moves to Reach Target Score, 397 Integer Replacement.
- 1553 Minimum Number of Days to Eat N Oranges.
- 365 Water and Jug Problem, 1071 GCD of Strings (Euclid's algorithm underneath).

## Edge cases

- Start equals target.
- A coordinate equal to 1 (up to 10⁹ unit steps: modulo is required).
- The target smaller than the start in a coordinate.
- Equal target coordinates that are not the start.
- The modulo skipping past the start (handled by the final divisibility test).

## Related problems

- 991 Broken Calculator, 2139, 365 Water and Jug Problem, 1071.
