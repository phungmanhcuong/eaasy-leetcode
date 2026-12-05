## The task

The numbers are all different. Two numbers are joined if their lcm is at most `threshold`. Count the connected groups.

## Background

**Join through common multiples.** `lcm(a, b) ≤ threshold` exactly when `a` and `b` both divide some number `v ≤ threshold` (the lcm itself).
So join every number with each of its multiples up to the threshold in a union-find. Two numbers that share a multiple end up in one group.

**Big numbers are alone.** A number above the threshold has an lcm above it with anything.

**Cost.** For number `x` we touch `threshold / x` multiples, so the total is at most `threshold · (1 + 1/2 + 1/3 + …)`.

## Approaches

### 1. lcm(a, b) <= threshold means a and b divide a common number v <= threshold; so join every number with all its multiples up to the threshold in a union-find; numbers above the threshold stay alone

**Complexity.** O(T log T).

<!-- code: join_multiples -->

## The general form

*"Share a common multiple / divisor" links: union-find over values, joined through multiples.*

- 3378 Count Connected Components in LCM Graph.
- 2709 Greatest Common Divisor Traversal.

## Edge cases

- Every number above the threshold.

## Related problems

- 2709.
