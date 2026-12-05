## The task

A tree is rooted at node 1. Take a deepest node `x`. Each edge on the path from 1 to `x` gets weight 1 or 2. Count the choices that make the total
odd, modulo 10⁹ + 7.

## Background

**Half of all choices are odd.** With `L` edges there are `2^L` choices. Fix every edge but the first; then exactly one of the two weights for the
first edge makes the total odd. So `2^(L − 1)` choices work.

## Approaches

### 1. Only the path to the deepest node matters; with L edges, each edge is 1 or 2, and exactly half of the 2^L choices give an odd total, so the answer is 2^(L - 1)

**Complexity.** O(n).

<!-- code: deepest_path -->

## The general form

*Parity of a sum where one free choice flips it: exactly half of all choices work.*

- 3558 Number of Ways to Assign Edge Weights I.
- 3559 Number of Ways to Assign Edge Weights II.

## Edge cases

- A single edge (1).

## Related problems

- 3559.
