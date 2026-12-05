## The task

Same as [problem 3653](../3653-xor-after-range-multiplication-queries-i/README.md), with up to 10⁵ numbers and queries.

## Background

**Split by step size.** Pick a limit near `√n`.

- A query with a large step `k` touches at most `n / k` indexes: apply it directly.
- For each small step `k`, gather its queries. A query multiplies the positions `l, l + k, …` up to `r`. Mark "multiply by `v`" at `l` and "divide
  by `v`" (multiply by its modular inverse) at the first position past the run. Then sweep: each position's mark is multiplied by the mark `k`
  places before it, which spreads every product along its run.

Each small step costs one O(n) sweep, and there are at most `√n` of them.

## Approaches

### 1. Queries with a large step touch few indexes, so apply them directly; for each small step k, record the queries as multiply marks at the start and an inverse mark just past the end of each run, then sweep every k-th position to spread the products

**Complexity.** O((n + q) √n + q log mod).

<!-- code: small_and_large_steps -->

## The general form

*Range updates with a step: big steps directly, small steps with difference marks per step (square-root split).*

- 3655 XOR After Range Multiplication Queries II.
- 1714 Sum Of Special Evenly-Spaced Elements In Array (paid; not in this repo).

## Edge cases

- A run that reaches the end of the array (no end mark).

## Related problems

- 3653.
